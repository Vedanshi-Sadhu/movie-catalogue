package com.example.movie_catalogue.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.movie_catalogue.model.FavoriteMovie;

public interface FavoriteMovieRepository extends JpaRepository<FavoriteMovie, Long> {
}
