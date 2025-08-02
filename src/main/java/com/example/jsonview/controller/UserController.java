package com.example.jsonview.controller;

import com.example.jsonview.model.dto.Views;
import com.example.jsonview.model.dto.UserDetailDto;
import com.example.jsonview.model.dto.UserDto;
import com.example.jsonview.service.UserService;
import com.fasterxml.jackson.annotation.JsonView;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * @author Anatoliy Shikin
 */
@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
@Validated
public class UserController {
    private final UserService userService;

    @JsonView(Views.UserSummary.class)
    @GetMapping("/all")
    public ResponseEntity<List<UserDto>> findAll() {
        List<UserDto> list = userService.findAll();
        return ResponseEntity.ok(list);
    }

    @JsonView(Views.UserDetails.class)
    @GetMapping("/{email}")
    public ResponseEntity<UserDetailDto> findByEmail(@PathVariable String email) {
        UserDetailDto userDetailDto = userService.findByEmail(email);
        return ResponseEntity.ok(userDetailDto);
    }

    @PostMapping
    public ResponseEntity<UserDto> create(@Valid @RequestBody UserDto userDto) {
        UserDto newUserDto = userService.create(userDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(newUserDto);
    }

    @PutMapping("/update/{email}")
    public ResponseEntity<UserDto> update(
            @PathVariable String email,
            @Valid @RequestBody UserDto userDto
    ) {
        UserDto update = userService.update(email, userDto);
        return ResponseEntity.ok(update);
    }

    @DeleteMapping("/delete/{email}")
    public ResponseEntity<Void> delete(@Valid @PathVariable String email) {
        userService.delete(email);
        return ResponseEntity.noContent().build();
    }
}
