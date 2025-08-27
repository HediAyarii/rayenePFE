package com.dev.crm.service.core;

import com.dev.crm.domain.provider.Product;
import com.dev.crm.domain.provider.Provider;
import com.dev.crm.domain.subscription.Billing;
import com.dev.crm.domain.subscription.Subscription;
import com.dev.crm.domain.user.User;
import com.dev.crm.exception.NotFoundException;
import com.dev.crm.mapper.SubscriptionMapper;
import com.dev.crm.model.request.subscription.CreateSubscriptionRequest;
import com.dev.crm.repository.ProductRepository;
import com.dev.crm.repository.ProviderRepository;
import com.dev.crm.repository.SubscriptionRepository;
import com.dev.crm.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SubscriptionService {

    private final SubscriptionRepository subscriptionRepository;
    private final UserRepository userRepository;
    private final ProviderRepository providerRepository;
    private final ProductRepository productRepository;
    private final SubscriptionMapper subscriptionMapper;

    public Subscription createSubscription(CreateSubscriptionRequest request, Long clientId) {

        User user = userRepository.findById(clientId)
                .orElseThrow(() -> new NotFoundException("User not found with id: " + clientId));

        Provider provider = providerRepository.findById(request.getProviderId())
                .orElseThrow(() -> new NotFoundException("Provider not found with id: " + request.getProviderId()));

        List<Product> products = productRepository.findAllById(request.getProductIds());
        if (products.isEmpty() || products.size() != request.getProductIds().size()) {
            throw new NotFoundException("One or more products not found");
        }

        boolean allSameProvider = products.stream().allMatch(p -> p.getProvider().getId().equals(provider.getId()));
        if (!allSameProvider) {
            throw new IllegalArgumentException("All products must belong to the specified provider");
        }

        Billing billing = subscriptionMapper.billingDtoToBilling(request.getBilling());
        Subscription subscription = subscriptionMapper.subscriptionCreateRequestToSubscription(request, user, provider, products);
        subscription.setBilling(billing);
        billing.setSubscription(subscription);
        return subscriptionRepository.save(subscription);
    }

    public Subscription getSubscriptionById(Long id) {
        return subscriptionRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Subscription not found with id: " + id));
    }

    public List<Subscription> getAllSubscriptions() {
        return subscriptionRepository.findAll();
    }

    public List<Subscription> getSubscriptionsByUserId(Long userId) {
        return subscriptionRepository.findAllByUserId(userId);
    }

} 