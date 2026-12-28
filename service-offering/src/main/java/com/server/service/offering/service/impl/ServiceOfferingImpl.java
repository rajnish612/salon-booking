package com.server.service.offering.service.impl;

import com.server.service.offering.client.CategoryClient;
import com.server.service.offering.client.SalonClient;
import com.server.service.offering.entity.ServiceOffering;
import com.server.service.offering.exception.ApiException;
import com.server.service.offering.repository.ServiceOfferingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import com.server.service.offering.payload.ApiResponse;
import com.server.service.offering.payload.ServiceDTO;
import com.server.service.offering.payload.request.ServiceCreateRequestDTO;
import com.server.service.offering.payload.request.UpdateServiceRequestDTO;
import com.server.service.offering.service.ServiceOfferingService;

import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class ServiceOfferingImpl implements ServiceOfferingService {
    private final ServiceOfferingRepository serviceOfferingRepository;
    private final SalonClient salonClient;
    private final CategoryClient categoryClient;

    @Override
    public ApiResponse<ServiceDTO> createService(Long saloonId, Long categoryId, ServiceCreateRequestDTO dto) {
        if (saloonId == null) {
            throw new ApiException("Saloon ID is required", HttpStatus.BAD_REQUEST);
        }
        if (categoryId == null) {
            throw new ApiException("Category ID is required", HttpStatus.BAD_REQUEST);
        }
        salonClient.getSalonById(saloonId);
        categoryClient.getCategoryById(categoryId);
        ServiceOffering serviceOffering = ServiceOffering.builder()
                .name(dto.getName())
                .description(dto.getDescription())
                .duration(dto.getDuration())
                .price(dto.getPrice())
                .saloonId(saloonId)
                .categoryId(categoryId)
                .image(dto.getImage())
                .build();
        return ApiResponse.<ServiceDTO>builder()
                .data(mapToDTO(serviceOfferingRepository.save(serviceOffering)))
                .message("Service created successfully")
                .status(HttpStatus.CREATED.value())
                .build();
    }

    @Override
    public ApiResponse<ServiceDTO> getServiceById(Long id) {
        return ApiResponse.<ServiceDTO>builder()
                .data(mapToDTO(serviceOfferingRepository.findById(id)
                        .orElseThrow(() -> new ApiException("Service not found", HttpStatus.NOT_FOUND))))
                .message("Service fetched successfully")
                .status(HttpStatus.OK.value())
                .build();

    }

    @Override
    public ApiResponse<ServiceDTO> updateService(UpdateServiceRequestDTO dto, Long serviceId) {
        ServiceOffering serviceOffering = serviceOfferingRepository.findById(serviceId)
                .orElseThrow(() -> new ApiException("Service not found", HttpStatus.NOT_FOUND));

        serviceOffering.setName(dto.getName());
        serviceOffering.setDescription(dto.getDescription());
        serviceOffering.setDuration(dto.getDuration());
        serviceOffering.setPrice(dto.getPrice());

        serviceOffering.setImage(dto.getImage());

        return ApiResponse.<ServiceDTO>builder()
                .data(mapToDTO(serviceOfferingRepository.save(serviceOffering)))
                .message("Service updated successfully")
                .status(HttpStatus.OK.value())
                .build();
    }


    @Override
    public ApiResponse<List<ServiceDTO>> getAllServicesBySalonIdAndCategoryId(Long saloonId, Long categoryId) {
        if (saloonId == null) {
            throw new ApiException("Saloon ID is required", HttpStatus.BAD_REQUEST);
        }

        salonClient.getSalonById(saloonId);
        List<ServiceOffering> serviceOfferings = serviceOfferingRepository.findBySaloonId(saloonId);
        if (categoryId != null) {
            categoryClient.getCategoryById(categoryId);
            serviceOfferings = serviceOfferings.stream()
                    .filter(serviceOffering -> serviceOffering.getCategoryId()
                            .equals(categoryId))
                    .toList();
        }

        return ApiResponse.<List<ServiceDTO>>builder()
                .data(serviceOfferings.stream()
                        .map(this::mapToDTO)
                        .toList())
                .message("Services fetched successfully")
                .status(HttpStatus.OK.value())
                .build();
    }

    @Override
    public ApiResponse<List<ServiceDTO>> getServiceByIds(Set<Long> ids) {
        List<ServiceDTO> services = serviceOfferingRepository.findAllById(ids)
                .stream()
                .map(this::mapToDTO)
                .toList();
        if(services.size() != ids.size()) {
            throw new ApiException("Some services not found", HttpStatus.NOT_FOUND);
        }
        return ApiResponse.<List<ServiceDTO>>builder()
                .data(services)
                .message("Services fetched successfully")
                .status(HttpStatus.OK.value())
                .build();
    }

    private ServiceDTO mapToDTO(ServiceOffering serviceOffering) {
        return ServiceDTO.builder()
                .id(serviceOffering.getId())
                .name(serviceOffering.getName())
                .description(serviceOffering.getDescription())
                .duration(serviceOffering.getDuration())
                .price(serviceOffering.getPrice())
                .saloonId(serviceOffering.getSaloonId())
                .categoryId(serviceOffering.getCategoryId())
                .image(serviceOffering.getImage())
                .build();
    }
}
