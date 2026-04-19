package tech.viniciusdias.customerconnect.controller.dto;

public record UpdateCustomerDto(String name,
                                String email,
                                String cpf,
                                String phoneNumber) {
}
