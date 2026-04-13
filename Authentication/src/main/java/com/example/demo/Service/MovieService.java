package com.example.demo.Service;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;

import com.example.demo.dto.Moviedto;
import com.example.demo.entities.Movie;

public interface MovieService {
	
	
	Moviedto  addmovie(Movie  moviedto,MultipartFile file);
	Moviedto getMovie(Integer movieId);
	List<Moviedto>getAllMovies();

}
