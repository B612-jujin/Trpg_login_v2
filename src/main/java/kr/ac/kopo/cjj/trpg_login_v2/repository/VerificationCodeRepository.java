package kr.ac.kopo.cjj.trpg_login_v2.repository;

import kr.ac.kopo.cjj.trpg_login_v2.entity.VerificationCode;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;


public interface VerificationCodeRepository extends JpaRepository<VerificationCode, Long> {
    Optional<VerificationCode> findTopByEmailAndUsedIsFalseOrderByIdDesc(String email);
}