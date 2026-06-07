package session20_bai1.ptit_cntt1_it211_session20_bai1.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import session20_bai1.ptit_cntt1_it211_session20_bai1.model.entity.Role;

import java.util.Optional;

public interface RoleRepository
        extends JpaRepository<Role, Long> {

    Optional<Role> findByRoleName(String roleName);
}