package tech.viniciusdias.customerconnect.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.util.StringUtils;
import tech.viniciusdias.customerconnect.controller.dto.UpdateCustomerDto;
import tech.viniciusdias.customerconnect.entity.CustomerEntity;
import tech.viniciusdias.customerconnect.controller.dto.CreateCustomerDto;
import tech.viniciusdias.customerconnect.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class CustomerService {
    CustomerRepository customerRepository;
    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }
    public CustomerEntity createCustomer(CreateCustomerDto dto) {
        CustomerEntity customer = new CustomerEntity();
        customer.setName(dto.name());
        customer.setEmail(dto.email());
        customer.setCpf(dto.cpf());
        customer.setPhoneNumber(dto.phoneNumber());
        customer.setRegisterDate(LocalDateTime.now());
        customer.setUpdateDate(LocalDateTime.now());
        return customerRepository.save(customer);
    }

    public Page<CustomerEntity> findAll(Integer page,
                                        Integer pageSize,
                                        String direction,
                                        String email,
                                        String cpf) {
        Sort.Direction sortDirection = direction.equalsIgnoreCase("asc") ?
                Sort.Direction.ASC :
                Sort.Direction.DESC;
        Sort sort = Sort.by(sortDirection, "registerDate");
        PageRequest pageRequest= PageRequest.of(page, pageSize, sort);

        if (StringUtils.hasText(email) && StringUtils.hasText(cpf)) {
            return customerRepository.findByEmailAndCpf(email, cpf, pageRequest);
        }

        if (StringUtils.hasText(email)) {
            return customerRepository.findByEmail(email, pageRequest);
        }

        if (StringUtils.hasText(cpf)) {
            return customerRepository.findByCpf(cpf, pageRequest);
        }
        // PageRequest pageRequest= PageRequest.of(page, pageSize, sortDirection, "registerDate");
        return customerRepository.findAll(pageRequest);
    }

    public Optional<CustomerEntity> updateCustomer(Long customerId, UpdateCustomerDto dto) {
        Optional<CustomerEntity> customer = customerRepository.findById(customerId);
        if (customer.isPresent()) {
            updateCustomerData(dto, customer);
        }
        return customer;

    }

    private static void updateCustomerData(UpdateCustomerDto dto, Optional<CustomerEntity> customer) {
        boolean updated = false;
        if (StringUtils.hasText(dto.name())) {
            customer.get().setName(dto.name());
            updated = true;
        }
        if (StringUtils.hasText(dto.email())) {
            customer.get().setEmail(dto.email());
            updated = true;
        }
        if (StringUtils.hasText(dto.cpf())) {
            customer.get().setCpf(dto.cpf());
            updated = true;
        }
        if (StringUtils.hasText(dto.phoneNumber())) {
            customer.get().setPhoneNumber(dto.phoneNumber());
            updated = true;
        }
        if (updated) {
            customer.get().setUpdateDate(LocalDateTime.now());
        }
    }

    public boolean deleteCustomer(Long customerId) {
        boolean userExists = customerRepository.existsById(customerId);
        if (userExists) {
            customerRepository.deleteById(customerId);
            return true;
        }
        return false;
    }

    public Optional<CustomerEntity> findCustomerById(Long customerId) {
        return customerRepository.findById(customerId);
    }
}
