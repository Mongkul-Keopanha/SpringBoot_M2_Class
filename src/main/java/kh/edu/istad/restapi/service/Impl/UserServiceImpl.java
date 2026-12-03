package kh.edu.istad.restapi.service.Impl;

import kh.edu.istad.restapi.dto.CreateUserRequest;
import kh.edu.istad.restapi.dto.UpdateUserRequest;
import kh.edu.istad.restapi.dto.UserResponse;
import kh.edu.istad.restapi.mapper.UserMapper;
import kh.edu.istad.restapi.model.User;
import kh.edu.istad.restapi.repository.UserRepository;
import kh.edu.istad.restapi.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public Page<UserResponse> getAllUserWithPaging(int pageNumber, int sizeNumber) {
        Pageable pageable = PageRequest.of(pageNumber, sizeNumber);
        return userRepository.findAll(pageable)
                .map(userMapper::mapUserToUserResponse);
    }

    @Override
    public List<UserResponse> getAll() {
        return userRepository.findAll()
                .stream()
                .map(userMapper::mapUserToUserResponse)
                .toList();
    }

    @Override
    public UserResponse getById(UUID id) {
        return userRepository.findById(id)
                .map(userMapper::mapUserToUserResponse)
                .orElseThrow(()-> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "User Not Found."
                ));
    }

    @Override
    public UserResponse create(CreateUserRequest request) {
        User user = new User();
        user.setName(request.name());
        user.setUsername(request.username());
        user.setPassword(request.password());
        return null;
    }

    public UserResponse updateById(UUID id, UpdateUserRequest request) {
        User updateUser = userRepository.findById(id).orElseThrow( () -> new ResponseStatusException(HttpStatus.NOT_FOUND,"User not Found"));

        updateUser.setName(request.name());
        updateUser.setIsActive(request.isActive());

        userRepository.save(updateUser);

        return userMapper.mapUserToUserResponse(updateUser);
    }

    @Override
    public void deleteById(UUID id) {
        userRepository.deleteById(id);
    }


}
