package session20_bai1.ptit_cntt1_it211_session20_bai1.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import session20_bai1.ptit_cntt1_it211_session20_bai1.model.entity.Token;

import java.util.List;

public interface TokenRepository
        extends JpaRepository<Token, Long> {

    List<Token> findAllByEmployeeIdAndExpiredFalseAndRevokedFalse(Long employeeId);
}