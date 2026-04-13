package com.example.demo.Service;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;


@Service
public class FileServiceImpl implements FileService {

	@Override
	public String uploadFile(String path, MultipartFile file) throws IOException {
		// TODO Auto-generated method stub
		String fileName=file.getOriginalFilename();
		
		//get the file path 
		String filepath=path+File.separator+fileName;
		
		//file object
		File f = new File(path);
		if(!f.exists()) {
			f.mkdir();
		}
		
		//copy the file file or upload file to the path
		Files.copy(file.getInputStream(),Paths.get(filepath),StandardCopyOption.REPLACE_EXISTING);
		return fileName;
		
		//return null;
	}

	@Override
	public InputStream getResource(String path, String filename) throws FileNotFoundException {
		// TODO Auto-generated method stub
		
		String filePath=path+File.separator+filename;
		return  new FileInputStream(filePath);
	//	return null;
	}

}
