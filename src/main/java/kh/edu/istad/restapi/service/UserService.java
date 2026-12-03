package kh.edu.istad.restapi.service;

import kh.edu.istad.restapi.dto.CreateUserRequest;
import kh.edu.istad.restapi.dto.UpdateUserRequest;
import kh.edu.istad.restapi.dto.UserResponse;
import org.springframework.data.domain.Page;

import java.util.List;
import java.util.UUID;

public interface UserService {

    List<UserResponse> getAll();
    UserResponse getById(UUID id);
    Page<UserResponse> getAllUserWithPaging(int pageNumber, int sizeNumber);

    UserResponse create(CreateUserRequest request);
    void deleteById(UUID id);
    UserResponse updateById(UUID id, UpdateUserRequest request);

}
