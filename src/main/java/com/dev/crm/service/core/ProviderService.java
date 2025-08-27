package com.dev.crm.service.core;

import com.dev.crm.domain.provider.Provider;
import com.dev.crm.exception.NotFoundException;
import com.dev.crm.mapper.ProviderMapper;
import com.dev.crm.model.request.provider.CreateProviderRequest;
import com.dev.crm.model.request.provider.UpdateProviderRequest;
import com.dev.crm.repository.ProviderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProviderService {

    private final ProviderRepository providerRepository;
    private final ProviderMapper providerMapper;

    public Provider createProvider(CreateProviderRequest request) {
        Provider provider = providerMapper.createProviderRequestToProvider(request);
        return providerRepository.save(provider);
    }

    public Provider updateProvider(Long id, UpdateProviderRequest request) {
        Provider provider = getProviderById(id);
        providerMapper.updateProviderRequestToProvider(request, provider);
        return providerRepository.save(provider);
    }

    public void deleteProvider(Long id) {
        Provider provider = getProviderById(id);
        providerRepository.delete(provider);
    }

    public Provider getProviderById(Long id) {
        return providerRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Provider not found with id: " + id));
    }

    public List<Provider> getAllProviders() {
        return providerRepository.findAll();
    }

} 