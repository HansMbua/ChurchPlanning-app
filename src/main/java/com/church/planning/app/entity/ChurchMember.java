package com.church.planning.app.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "church_member")
@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ChurchMember {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "member_id")
    private long member_id;

    @Column(nullable = false,length = 255, name = "first_name")
    private String firstName;

    @Column(nullable = false,length = 255,name = "last_name")
    private String lastName;

}
