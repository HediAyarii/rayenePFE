package com.dev.crm.mapper;

import com.dev.crm.domain.provider.Provider;
import com.dev.crm.model.request.provider.CreateProviderRequest;
import com.dev.crm.model.request.provider.UpdateProviderRequest;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.factory.Mappers;

@Mapper
public interface ProviderMapper {

    ProviderMapper INSTANCE = Mappers.getMapper(ProviderMapper.class);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "products", ignore = true)
    @Mapping(target = "subscriptions", ignore = true)
    Provider createProviderRequestToProvider(CreateProviderRequest request);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "products", ignore = true)
    @Mapping(target = "subscriptions", ignore = true)
    void updateProviderRequestToProvider(UpdateProviderRequest request, @MappingTarget Provider provider);

}