package com.slide1.Entity;


import jakarta.persistence.Entity;
import jakarta.persistence.GenerationType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;



import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Date;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Data 
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter


@Entity
@Table(name = "favorites")
public class Favorite {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "VideoId")
    private Video video;
    @ManyToOne
    @JoinColumn(name = "UserId", referencedColumnName = "Id") // Sửa từ Email thành Id
    private User user;
    @Temporal(TemporalType.DATE)
    private Date likedDate;
}
    

