package com.example.demo.Service;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.example.demo.Repository.MovieRepository;
import com.example.demo.dto.Moviedto;
;

@Service
public class MovieServiceImpl implements MovieService {

	
	private final MovieRepository movierepo;
	
	private final FileService fileservice;
	
	public MovieServiceImpl(MovieRepository movierepo, FileService fileservice) {
		this.movierepo=movierepo;
		this.fileservice = fileservice;
	}
	
	
	@Value("${projects.poster}")
	private String path;
	
	@Override
	public Moviedto addmovie(Movie moviedto, MultipartFile file) throws IOException {
		// TODO Auto-generated method stub
		
		//upload the file 
		String uploadedFileName=fileservice.uploadFile(path, file);
		
		//set the value of filed 'poster' as filename
		moviedto.setPoster(uploadedFileName)
		//3. map dto to Movie object 
		//4. save the Movie object
		//5. Generate the poster URl
		//6. map movie object to dto object and return it
		
		return null;
	}

	@Override
	public Moviedto getMovie(Integer movieId) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Moviedto> getAllMovies() {
		// TODO Auto-generated method stub
		return null;
	}

}
