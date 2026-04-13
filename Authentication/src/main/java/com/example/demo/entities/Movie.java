package com.example.demo.entities;

import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

@Entity
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer movieId;

    @Column(nullable = false)
    @NotBlank(message = "Please provide movie title")
    private String title;

    @Column(nullable = false)
    @NotBlank(message = "Please provide movie director")
    private String director;

    @Column(nullable = false)
    @NotBlank(message = "Please provide movie studio")
    private String studio;

    @Column(nullable = false)
    @NotEmpty(message = "Please provide movie cast")
    private Set<String> moviecast;

    @Column(nullable = false)
    @NotNull(message = "Please provide movie release date")
    private Integer releasedata;

    @Column(nullable = false)
    @NotBlank(message = "Please provide movie poster")
    private String poster;

}