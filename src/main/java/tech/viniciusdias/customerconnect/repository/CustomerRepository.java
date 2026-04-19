package tech.viniciusdias.customerconnect.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Repository;
import tech.viniciusdias.customerconnect.entity.CustomerEntity;
import org.springframework.data.jpa.repository.JpaRepository;

@Repository
public interface CustomerRepository extends JpaRepository<CustomerEntity, Long> {
    Page<CustomerEntity> findByEmail(String cpf, PageRequest pageRequest);
    Page<CustomerEntity> findByCpf(String cpf, PageRequest pageRequest);
    Page<CustomerEntity> findByEmailAndCpf(String email, String cpf, PageRequest pageRequest);
}
