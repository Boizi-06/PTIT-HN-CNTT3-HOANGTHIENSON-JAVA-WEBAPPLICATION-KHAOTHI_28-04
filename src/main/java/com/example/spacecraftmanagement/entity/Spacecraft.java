package com.example.spacecraftmanagement.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDate;

@Entity
@Table(name = "spacecraft")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Spacecraft {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Tên tàu vũ trụ không được để trống")
    @Size(min = 5, max = 150, message = "Tên phải từ 5 đến 150 ký tự")
    private String name;

    @NotBlank(message = "Hãng sản xuất không được để trống")
    private String manufacturer;

    @NotNull(message = "Ngày phóng không được để trống")
    @PastOrPresent(message = "Ngày phóng không được là ngày trong tương lai")
    private LocalDate date;
}