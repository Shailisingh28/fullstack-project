package com.example.ecom_Backend.Model;

import java.sql.Date;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    @JsonProperty("desc")
    private String Description;
    private String brand;
    private double price;
    private String category;
    @JsonFormat(pattern = "yyyy-MM-dd")
    private Date releaseDate;
    private boolean available;
    @JsonProperty("stockQuantity")
    private int quantity;

    private String imageName;
    private String imageType;

    @Lob
    private byte[] imageData;
}
