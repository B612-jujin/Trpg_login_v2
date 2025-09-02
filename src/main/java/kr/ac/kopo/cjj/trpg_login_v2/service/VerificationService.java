package kr.ac.kopo.cjj.trpg_login_v2.service;


import kr.ac.kopo.cjj.trpg_login_v2.entity.VerificationCode;
import kr.ac.kopo.cjj.trpg_login_v2.repository.VerificationCodeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.time.LocalDateTime;


@Service
@RequiredArgsConstructor
public class VerificationService {
    private final VerificationCodeRepository repo;
    private static final SecureRandom rnd = new SecureRandom();


    public VerificationCode issueCode(String email, int ttlMinutes) {
        String code = String.format("%06d", rnd.nextInt(1_000_000));
        VerificationCode vc = VerificationCode.builder()
                .email(email)
                .code(code)
                .expiresAt(LocalDateTime.now().plusMinutes(ttlMinutes))
                .used(false)
                .build();
        return repo.save(vc);
    }


    public boolean verifyAndConsume(String email, String code) {
        return repo.findTopByEmailAndUsedIsFalseOrderByIdDesc(email)
                .filter(v -> !v.isUsed())
                .filter(v -> v.getExpiresAt().isAfter(LocalDateTime.now()))
                .filter(v -> v.getCode().equals(code))
                .map(v -> {
                    v.setUsed(true);
                    repo.save(v);
                    return true;
                })
                .orElse(false);
    }
}