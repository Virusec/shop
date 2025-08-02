package com.example.jsonview;

import com.example.jsonview.controller.UserController;
import com.example.jsonview.exception.EmailAlreadyExistsException;
import com.example.jsonview.exception.ResourceNotFoundException;
import com.example.jsonview.model.dto.OrderDto;
import com.example.jsonview.model.dto.UserDetailDto;
import com.example.jsonview.model.dto.UserDto;
import com.example.jsonview.service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.util.List;

import static org.hamcrest.Matchers.*;
import static org.mockito.BDDMockito.given;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.reset;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;


/**
 * @author Anatoliy Shikin
 */
@WebMvcTest(UserController.class)
public class UserControllerTest {
    @TestConfiguration
    static class Config {
        @Bean
        public UserService userService() {
            return Mockito.mock(UserService.class);
        }
    }

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private UserService userService;

    private UserDto userDto;
    private UserDetailDto userDetailDto;

    @BeforeEach
    void setup() {
        reset(userService);
        userDto = new UserDto("Anna", "Kolman", "anna@ya.ru");
        OrderDto order1 = new OrderDto(1L, "NEW", new BigDecimal("100.00"));
        userDetailDto = new UserDetailDto(42L, "Anna", "Kolman", "anna@ya.ru", List.of(order1));
    }

    @Test
    void whenGetAllUsers_thenReturnSummaryView() throws Exception {
        given(userService.findAll()).willReturn(List.of(userDto));

        mockMvc.perform(get("/users/all").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("[0].firstName", is("Anna")))
                .andExpect(jsonPath("[0].lastName", is("Kolman")))
                .andExpect(jsonPath("[0].email", is("anna@ya.ru")))
                .andExpect(jsonPath("[0].id").doesNotExist())
                .andExpect(jsonPath("[0].orders").doesNotExist());
    }

    @Test
    void whenGetUserByEmail_thenReturnDetailView() throws Exception {
        given(userService.findByEmail("anna@ya.ru")).willReturn(userDetailDto);

        mockMvc.perform(get("/users/anna@ya.ru").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id", is(42)))
                .andExpect(jsonPath("$.firstName", is("Anna")))
                .andExpect(jsonPath("$.lastName", is("Kolman")))
                .andExpect(jsonPath("$.email", is("anna@ya.ru")))
                .andExpect(jsonPath("$.orders", hasSize(1)))
                .andExpect(jsonPath("$.orders[0].id", is(1)))
                .andExpect(jsonPath("$.orders[0].status", is("NEW")))
                .andExpect(jsonPath("$.orders[0].totalAmount", is(100.00)));
    }

    @Test
    void whenGetUserByEmail_notFound_thenReturn404() throws Exception {
        given(userService.findByEmail("bbb@ya.ru"))
                .willThrow(new com.example.jsonview.exception.ResourceNotFoundException(
                        "User not found with email: bbb@ya.ru"));

        mockMvc.perform(get("/users/bbb@ya.ru"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.status", is(404)))
                .andExpect(jsonPath("$.message", containsString("bbb@ya.ru")));
    }

    @Test
    void whenCreateUser_success_returns201() throws Exception {
        given(userService.create(Mockito.any(UserDto.class)))
                .willAnswer(inv -> inv.getArgument(0));

        mockMvc.perform(post("/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{ \"firstName\": \"Anna\", \"lastName\": \"Kolman\", \"email\": \"miv@ya.ru\" }"))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.firstName", is("Anna")))
                .andExpect(jsonPath("$.lastName", is("Kolman")))
                .andExpect(jsonPath("$.email", is("miv@ya.ru")));
    }

    @Test
    void whenCreateUser_validationError_returns400() throws Exception {
        mockMvc.perform(post("/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{ \"firstName\": \"\", \"lastName\": \"\", \"email\": \"invalid\" }"))
                .andExpect(status().isBadRequest());
    }

    @Test
    void whenCreateUser_duplicateEmail_returns409() throws Exception {
        given(userService.create(userDto))
                .willThrow(new EmailAlreadyExistsException("anna@ya.ru"));

        mockMvc.perform(post("/users")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{ \"firstName\": \"Anna\", \"lastName\": \"Kolman\", \"email\": \"anna@ya.ru\" }"))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.status", is(409)))
                .andExpect(jsonPath("$.message", containsString("anna@ya.ru")));
    }

    @Test
    void whenUpdateUser_success_returns200() throws Exception {
        UserDto updatedDto = new UserDto("AnnaUpdated", "KolmanUpdated", "anna@ya.ru");
        given(userService.update(Mockito.eq("anna@ya.ru"), Mockito.any(UserDto.class))).willReturn(updatedDto);

        mockMvc.perform(put("/users/update/anna@ya.ru")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{ \"firstName\": \"AnnaUpdated\", \"lastName\": \"KolmanUpdated\", \"email\": \"anna@ya.ru\" }"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.firstName", is("AnnaUpdated")))
                .andExpect(jsonPath("$.lastName", is("KolmanUpdated")));
    }

    @Test
    void whenUpdateUser_notFound_returns404() throws Exception {
        given(userService.update(Mockito.eq("bbb@yandex.ru"), Mockito.any()))
                .willThrow(new ResourceNotFoundException("User not found with email: bbb@yandex.ru"));

        mockMvc.perform(put("/users/update/bbb@yandex.ru")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{ \"firstName\": \"Alex\", \"lastName\": \"Levin\", \"email\": \"bbb@yandex.ru\" }"))
                .andExpect(status().isNotFound());
    }

    @Test
    void whenDeleteUser_success_returns204() throws Exception {
        mockMvc.perform(delete("/users/delete/anna@ya.ru"))
                .andExpect(status().isNoContent());
    }

    @Test
    void whenDeleteUser_notFound_returns404() throws Exception {
        doThrow(new ResourceNotFoundException("User not found with email: bbb@yandex.ru"))
                .when(userService).delete("bbb@yandex.ru");

        mockMvc.perform(delete("/users/delete/bbb@yandex.ru"))
                .andExpect(status().isNotFound());
    }
}
