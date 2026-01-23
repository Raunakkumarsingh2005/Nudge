package com.nudge.userservice.entity;


import com.nudge.userservice.constants.AuthServer;
import com.nudge.userservice.constants.TaskPlatforms;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.ColumnDefault;

import java.util.List;
import java.util.UUID;

@Entity
@Getter
@Setter
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_users_email", columnNames = "email")
        }
)
public class Users extends BaseEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID UserId;
    private String zoomUserId; // users zoom id
    private String zoomAccountId; // account to which the user belongs to
    private String fullName;
    private String email;
    private String zoomPfpUrl;
    private AuthServer meetingPlatform;
    private TaskPlatforms taskPlatform;

    @Version
    @Column(columnDefinition = "integer default 0")
    private long version;

    @OneToMany(mappedBy = "user")
    private List<Meeting> meetingList;

//    public Users(UUID uuid, String id, String accountId, String displayName, String email, String picUrl) {
//        this.UserId = uuid;
//        this.zoomUserId = id;
//        this.zoomAccountId = accountId;
//        this.fullName = displayName;
//        this.email = email;
//        this.zoomPfpUrl = picUrl;
//    }
}
