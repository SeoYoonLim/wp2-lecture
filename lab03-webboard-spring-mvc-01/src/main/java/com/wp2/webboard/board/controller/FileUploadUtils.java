package com.wp2.webboard.board.controller;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.Part;

public class FileUploadUtils {

	// HTTP 헤더에서 파일 이름 추출
    public static String extractFileName(Part part) {
    	String fileName = null;
        String contentDisp = part.getHeader("content-disposition");
        for (String token : contentDisp.split(";")) {
            if (token.trim().startsWith("filename")) {
                fileName = token.substring(token.indexOf('=') + 1).trim().replace("\"", "");
                if (fileName.isBlank()) fileName = null;
                break;
            }
        }
        return fileName;
    }
    
    public static String upload_file(HttpServletRequest request, String partName) throws IOException, ServletException
    {
    	File imageRepoDirPath = new File((String)request.getAttribute("articleImageRepo"));
    	if (!imageRepoDirPath.exists()) {
    		imageRepoDirPath.mkdir();
    	}
    	
        // 업로드된 파일 가져오기
        Part filePart = request.getPart(partName);
        String fileName = extractFileName(filePart);
        
        // 파일 저장
        if (fileName != null) {
	        try (InputStream inputStream = filePart.getInputStream()) {
	            File tempFile = new File(imageRepoDirPath + File.separator + "temp"+ File.separator + fileName);
	            try (FileOutputStream outputStream = new FileOutputStream(tempFile)) {
	                byte[] buffer = new byte[1024];
	                int bytesRead;
	                while ((bytesRead = inputStream.read(buffer)) != -1) {
	                    outputStream.write(buffer, 0, bytesRead);
	                }
	            }
	        }
        }
        
    	return fileName;
    }

}
