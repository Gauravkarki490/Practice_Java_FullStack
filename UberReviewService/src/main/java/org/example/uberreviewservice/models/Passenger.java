package org.example.uberreviewservice.models;

import jakarta.persistence.Entity;
import jakarta.persistence.OneToMany;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Passenger extends BaseModel {

    private String firstName;
    private String lastName;
    @OneToMany(mappedBy = "passenger")
    private List<Booking> bookings = new ArrayList<>();
}
