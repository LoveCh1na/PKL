package com.pkl.service;

import com.pkl.dto.CreateUserRequest;
import com.pkl.vo.UserVO;

import java.util.List;

/**
 * 用户服务接口
 */
public interface UserService {

    UserVO create(CreateUserRequest request);

    UserVO getById(Long id);

    List<UserVO> listAll();

    void delete(Long id);
}
