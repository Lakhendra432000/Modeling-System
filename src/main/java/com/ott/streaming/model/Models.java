package com.ott.streaming.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.internal.build.AllowNonPortable;


import java.time.LocalDateTime;

@Getter
@Setter
@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name="model")
public class Models {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id ;

    private String name;
    private int age;
    private String color;
    private String city;
    private String state;
    private String imageUrl;
    private String mobileNumber;


}
