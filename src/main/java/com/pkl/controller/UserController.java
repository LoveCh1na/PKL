package com.pkl.controller;

import com.pkl.common.ApiResult;
import com.pkl.dto.CreateUserRequest;
import com.pkl.service.UserService;
import com.pkl.vo.UserVO;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 用户控制器
 */
@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping
    public ApiResult<UserVO> create(@Valid @RequestBody CreateUserRequest request) {
        return ApiResult.ok(userService.create(request));
    }

    @GetMapping("/{id}")
    public ApiResult<UserVO> getById(@PathVariable Long id) {
        return ApiResult.ok(userService.getById(id));
    }

    @GetMapping
    public ApiResult<List<UserVO>> list() {
        return ApiResult.ok(userService.listAll());
    }

    @DeleteMapping("/{id}")
    public ApiResult<Void> delete(@PathVariable Long id) {
        userService.delete(id);
        return ApiResult.ok();
    }
}
