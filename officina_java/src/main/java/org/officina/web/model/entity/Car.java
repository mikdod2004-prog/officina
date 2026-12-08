package org.officina.web.model.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import java.time.LocalDateTime;
import java.sql.Timestamp;
@Getter
@Setter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "car")

public class Car {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "id_customer")
    private Customer customer;

    @Column(length = 10)
    private String plate;

    @CreationTimestamp
    @Column(name= "arrive", updatable = false)
    private LocalDateTime arrive;

    @Enumerated(EnumType.STRING)
    @Column(name = "state")
    private State state;

    @Column(name = "start_check")
    private LocalDateTime startCheck;

    @Column(name = "end_check")
    private LocalDateTime endCheck;

    @Column(name = "withdraw")
    private LocalDateTime withdraw;
}
