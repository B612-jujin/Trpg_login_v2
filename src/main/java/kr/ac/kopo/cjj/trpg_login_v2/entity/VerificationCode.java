package kr.ac.kopo.cjj.trpg_login_v2.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;


@Entity
@Table(name = "verification_codes")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class VerificationCode {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;


    @Column(nullable = false, length = 100)
    private String email;


    @Column(nullable = false, length = 10)
    private String code;


    @Column(name = "expires_at", nullable = false)
    private LocalDateTime expiresAt;


    @Column(nullable = false)
    private boolean used = false;
}