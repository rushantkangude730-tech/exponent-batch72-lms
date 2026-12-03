package com.exponent.lms.mapper;

import org.mapstruct.Mapper;

import com.exponent.lms.dto.response.AddressResponse;
import com.exponent.lms.entity.Address;

@Mapper(componentModel = "spring")
public interface AddressMapper {

    AddressResponse toResponse(Address address);

}
