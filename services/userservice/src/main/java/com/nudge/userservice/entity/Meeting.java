package com.nudge.userservice.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Entity
@Getter
@Setter
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Meeting extends BaseEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID meetingId;
    private LocalDateTime startTime;
    private LocalDateTime endTime;

    @ElementCollection
    private List<String> tasksAssigned;
    @ManyToOne
    @JoinColumn(name = "user_user_id")
    private Users user;

}
