package tech.viniciusdias.customerconnect.controller.dto;

import java.util.List;

public record ApiResponse<T>(List<T> data, PageResponse pagination) {
}
