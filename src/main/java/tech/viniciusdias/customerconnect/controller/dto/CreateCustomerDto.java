package tech.viniciusdias.customerconnect.controller.dto;

public record CreateCustomerDto(String name,
                                String email,
                                String cpf,
                                String phoneNumber) {
}
