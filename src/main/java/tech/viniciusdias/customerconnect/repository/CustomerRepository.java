package tech.viniciusdias.customerconnect.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import tech.viniciusdias.customerconnect.entity.CustomerEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<CustomerEntity, Long> {
    Page<CustomerEntity> findByEmail(String cpf, PageRequest pageRequest);
    Page<CustomerEntity> findByCpf(String cpf, PageRequest pageRequest);
    Page<CustomerEntity> findByEmailAndCpf(String email, String cpf, PageRequest pageRequest);
}
