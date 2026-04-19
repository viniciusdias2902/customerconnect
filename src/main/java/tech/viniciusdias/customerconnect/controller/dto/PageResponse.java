package tech.viniciusdias.customerconnect.controller.dto;

public record PageResponse(Integer page,
                           Integer pageSize,
                           Long totalElements,
                           Integer totalPages) {
}
