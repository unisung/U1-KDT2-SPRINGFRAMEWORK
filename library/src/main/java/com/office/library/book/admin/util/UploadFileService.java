package com.office.library.book.admin.util;

import java.io.File;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class UploadFileService {

	public String upload(MultipartFile file) {
		boolean result = false;
		
		// File 저장
		String fileOriName = file.getOriginalFilename();
		System.out.println("[fileOriName]:"+fileOriName);
		//업로드할 파일 확장자 얻기
		String fileExtension = 
				fileOriName.substring(fileOriName.lastIndexOf("."), fileOriName.length());
		System.out.println("[fileExtension]:"+fileExtension);
		
		//upload위치
		String uploadDir = "C:\\library\\upload\\";
		//파일저장을 위한 random값 생성
		UUID uuid = UUID.randomUUID();
		System.out.println("uuid:"+uuid);
		String uniqueName = uuid.toString().replaceAll("-", "");
		//저장할 파일 정보 생성
		System.out.println("[저장할 파일 경로]:"+ uploadDir + "\\" + uniqueName + fileExtension);
		//저장할 경로
		File saveFile = new File(uploadDir + "\\" + uniqueName + fileExtension);
		//디렉토리가없으면 디렉토리 생성
		if (!saveFile.exists())
			saveFile.mkdirs();
		try {
			//파일저장
			file.transferTo(saveFile);
			result = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		if (result) {
			System.out.println("[UploadFileService] FILE UPLOAD SUCCESS!!");
			return uniqueName + fileExtension;
			
		} else {
			System.out.println("[UploadFileService] FILE UPLOAD FAIL!!");
			return null;		
		}	
	}
}
