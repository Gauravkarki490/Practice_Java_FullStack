package org.example.uberreviewservice.models;

import jakarta.persistence.*;
import lombok.*;
import org.apache.catalina.User;

import java.util.ArrayList;
import java.util.List;

@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Driver  extends BaseModel {

    private String firstName;
    private String lastName;
    @Column(unique = true, nullable = false)
    private String licenseNumber;
    //1-m driver has many bookings or review
    @OneToMany(mappedBy = "driver")
    private List<Booking> bookings = new ArrayList<>();
}
