package com.example.demo.dto;

import java.util.Set;

import org.antlr.v4.runtime.misc.NotNull;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Moviedto {
	
	
	

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Integer movieId;

	    //@Column(nullable = false)
	    //@NotBlank(message = "Please provide movie title")
	    private String title;

	    //@Column(nullable = false)
	    //@NotBlank(message = "Please provide movie director")
	    private String director;

	    //@Column(nullable = false)
	    //@NotBlank(message = "Please provide movie studio")
	    private String studio;

//	    @Column(nullable = false)
	//    @NotEmpty(message = "Please provide movie cast")
	    private Set<String> moviecast;

	    //@Column(nullable = false)
	   // @NotNull(message = "Please provide movie release date")
	    private Integer releasedata;

	    //@Column(nullable = false)
	    //@NotBlank(message = "Please provide movie poster")
	    private String poster;
	    
	    private String posterUrl;

		

		public Integer getMovieId() {
			return movieId;
		}

		public void setMovieId(Integer movieId) {
			this.movieId = movieId;
		}

		public String getTitle() {
			return title;
		}

		public void setTitle(String title) {
			this.title = title;
		}

		public String getDirector() {
			return director;
		}

		public void setDirector(String director) {
			this.director = director;
		}

		public String getStudio() {
			return studio;
		}

		public void setStudio(String studio) {
			this.studio = studio;
		}

		public Set<String> getMoviecast() {
			return moviecast;
		}

		public void setMoviecast(Set<String> moviecast) {
			this.moviecast = moviecast;
		}

		public Integer getReleasedata() {
			return releasedata;
		}

		public void setReleasedata(Integer releasedata) {
			this.releasedata = releasedata;
		}

		public String getPosterUrl() {
			return posterUrl;
		}

		public void setPosterUrl(String posterUrl) {
			this.posterUrl = posterUrl;
		}

		public String getPoster() {
			return poster;
		}

	
}
