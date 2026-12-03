package kh.edu.istad.restapi.dto;

public record UpdateUserRequest(
        String name,
        Boolean isActive
) {
}
