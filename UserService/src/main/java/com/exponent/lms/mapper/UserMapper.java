package com.exponent.lms.mapper;

import java.util.List;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.exponent.lms.dto.request.UpdateUserRequest;
import com.exponent.lms.dto.request.UserRegistrationRequest;
import com.exponent.lms.dto.response.UserResponse;
import com.exponent.lms.dto.response.UserSummaryResponse;
import com.exponent.lms.entity.User;

@Mapper(componentModel = "spring",
        uses = {
                RoleMapper.class,
                BranchMapper.class,
                AddressMapper.class
        })
public interface UserMapper {  

    User toEntity(UserRegistrationRequest request);

    User toEntity(UpdateUserRequest request);

    @Mapping(target = "fullName",
            expression = "java(user.getFirstName() + \" \" + user.getLastName())")
    UserResponse toResponse(User user);

    @Mapping(target = "fullName",
            expression = "java(user.getFirstName() + \" \" + user.getLastName())")
    UserSummaryResponse toSummary(User user);

    List<UserResponse> toResponseList(List<User> users);

}
