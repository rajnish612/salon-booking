package com.server.service.offering.service;

import com.server.service.offering.payload.ApiResponse;
import com.server.service.offering.payload.ServiceDTO;
import com.server.service.offering.payload.request.ServiceCreateRequestDTO;
import com.server.service.offering.payload.request.UpdateServiceRequestDTO;

import java.util.List;
import java.util.Set;

public interface ServiceOfferingService {
    ApiResponse<ServiceDTO> createService(Long saloonId,Long categoryId, ServiceCreateRequestDTO dto);
    ApiResponse<ServiceDTO> updateService( UpdateServiceRequestDTO dto,Long serviceId);
    ApiResponse<ServiceDTO> getServiceById(Long id);
    ApiResponse<List<ServiceDTO>> getAllServicesBySalonIdAndCategoryId(Long saloonId,Long categoryId);
    ApiResponse<List<ServiceDTO>> getServiceByIds(Set<Long> ids);
}
