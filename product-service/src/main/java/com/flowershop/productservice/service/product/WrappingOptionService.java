package com.flowershop.productservice.service.product;

import com.flowershop.productservice.constants.APIErrorMessage;
import com.flowershop.productservice.entity.WrappingOption;
import com.flowershop.productservice.exceptions.NotFoundException;
import com.flowershop.productservice.repository.WrappingOptionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class WrappingOptionService {
    private final WrappingOptionRepository wrappingOptionRepository;

    public WrappingOption getWrappingById(long id) {
        return wrappingOptionRepository.findById(id).orElseThrow(()
            -> new NotFoundException(APIErrorMessage.WRAPPING_NOT_FOUND_BY_ID.getMessage(id)));
    }
}
