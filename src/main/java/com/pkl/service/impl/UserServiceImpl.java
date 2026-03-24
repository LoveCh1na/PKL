package com.pkl.service.impl;

import com.pkl.dto.CreateUserRequest;
import com.pkl.entity.User;
import com.pkl.exception.BusinessException;
import com.pkl.repository.UserRepository;
import com.pkl.service.UserService;
import com.pkl.vo.UserVO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public UserVO create(CreateUserRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new BusinessException("邮箱已被注册");
        }
        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setAge(request.getAge());
        return toVO(userRepository.save(user));
    }

    @Override
    @Transactional(readOnly = true)
    public UserVO getById(Long id) {
        return toVO(userRepository.findById(id)
                .orElseThrow(() -> new BusinessException("用户不存在")));
    }

    @Override
    @Transactional(readOnly = true)
    public List<UserVO> listAll() {
        return userRepository.findAll().stream()
                .map(this::toVO)
                .collect(Collectors.toList());
    }

    @Override
    public void delete(Long id) {
        userRepository.deleteById(id);
    }

    private UserVO toVO(User user) {
        return UserVO.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .age(user.getAge())
                .createdAt(user.getCreatedAt())
                .build();
    }
}
