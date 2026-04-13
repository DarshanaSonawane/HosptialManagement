package com.example.demo.Service;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;


public interface FileService {
	
	
	String uploadFile(String path,MultipartFile file)throws IOException;
	
	
	InputStream getResource(String path,String name)throws FileNotFoundException;
	

}
