package com.dev.crm.mapper;

import com.dev.crm.domain.user.User;
import com.dev.crm.model.request.user.CreateClientRequest;
import com.dev.crm.model.request.user.UpdateClientRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Mapper
public abstract class UserMapper {

    public static final UserMapper INSTANCE = Mappers.getMapper(UserMapper.class);

    @Autowired
    BCryptPasswordEncoder bCryptPasswordEncoder;

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "subscriptions", ignore = true)
    @Mapping(target = "role", constant = "CLIENT")
    @Mapping(target = "enabled", expression = "java(true)")
    @Mapping(target = "password", expression = "java(bCryptPasswordEncoder.encode(createClientRequest.getPassword()))")
    public abstract User createClientRequestToUser(CreateClientRequest createClientRequest);


    @Mapping(target = "id", ignore = true)
    @Mapping(target = "subscriptions", ignore = true)
    @Mapping(target = "role", ignore = true)
    @Mapping(target = "password", ignore = true)
    @Mapping(target = "enabled", ignore = true)
    @Mapping(target = "email", ignore = true)
    public abstract void updateClientRequestToUser(UpdateClientRequest updateClientRequest, @MappingTarget User user);

}
