package tech.viniciusdias.customerconnect.controller;

import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;
import tech.viniciusdias.customerconnect.controller.dto.ApiResponse;
import tech.viniciusdias.customerconnect.controller.dto.PageResponse;
import tech.viniciusdias.customerconnect.controller.dto.UpdateCustomerDto;
import tech.viniciusdias.customerconnect.entity.CustomerEntity;
import tech.viniciusdias.customerconnect.controller.dto.CreateCustomerDto;
import tech.viniciusdias.customerconnect.service.CustomerService;
import org.springframework.http.ResponseEntity;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/customers")
public class CustomerController {
    CustomerService customerService;
    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    @PostMapping
    public ResponseEntity<CustomerEntity> createCustomer(@RequestBody CreateCustomerDto dto) {
        CustomerEntity customer = customerService.createCustomer(dto);
        return ResponseEntity.created(URI.create("/customers/" + customer.getId())).build();
    }

    @GetMapping
    public ResponseEntity<ApiResponse<CustomerEntity>> findAll(@RequestParam(name = "page", defaultValue = "0") Integer page,
                                                               @RequestParam(name = "pageSize", defaultValue = "10") Integer pageSize,
                                                               @RequestParam(name = "direction", defaultValue = "asc") String direction,
                                                               @RequestParam(name = "cpf", required = false) String cpf,
                                                               @RequestParam(name = "email", required = false) String email) {
        Page<CustomerEntity> customerEntityPage = customerService.findAll(page, pageSize, direction, email, cpf);
        List<CustomerEntity> data = customerEntityPage.getContent();
        PageResponse pagination = new PageResponse(customerEntityPage.getNumber(),
                                                   customerEntityPage.getSize(),
                                                   customerEntityPage.getTotalElements(),
                                                   customerEntityPage.getTotalPages());
        ApiResponse apiResponse = new ApiResponse(data, pagination);
        return ResponseEntity.ok(apiResponse);
    }

    @GetMapping("/{customerId}")
    public ResponseEntity<CustomerEntity> findCustomerById(@PathVariable Long customerId) {
        Optional<CustomerEntity> customer = customerService.findCustomerById(customerId);
        return customer.isPresent() ? ResponseEntity.ok(customer.get()) : ResponseEntity.notFound().build();
    }

    @PutMapping("/{customerId}")
    public ResponseEntity<Void> updateCustomer(@RequestBody UpdateCustomerDto dto, @PathVariable Long customerId) {
        Optional<CustomerEntity> customer = customerService.updateCustomer(customerId, dto);
        return customer.isPresent() ?
                ResponseEntity.noContent().build() :
                ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{customerId}")
    public ResponseEntity<Void> deleteCustomer(@PathVariable Long customerId) {
        boolean userExists = customerService.deleteCustomer(customerId);
        return userExists ?
                ResponseEntity.noContent().build() :
                ResponseEntity.notFound().build();
    }
}
