package com.church.planning.app.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "church_member")
public class ChurchMember {

    @Id
    @Column(name = "member_id")
    @GeneratedValue
    private long member_id;

    @Column(nullable = false,length = 255, name = "first_name")
    private String first_name;

    @Column(nullable = false,length = 255,name = "last_name")
    private String last_name;

}
