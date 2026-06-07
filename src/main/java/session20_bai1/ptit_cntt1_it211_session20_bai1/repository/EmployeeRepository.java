package session20_bai1.ptit_cntt1_it211_session20_bai1.repository;

import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;
import session20_bai1.ptit_cntt1_it211_session20_bai1.model.entity.Employee;

import java.util.Optional;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    boolean existsByUsername(@NotBlank String username);

    Optional<Employee> findByUsername(String username);
}
