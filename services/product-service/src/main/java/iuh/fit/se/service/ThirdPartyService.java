package iuh.fit.se.service;

import org.springframework.web.multipart.MultipartFile;

public interface ThirdPartyService {
	public String uploadFile(MultipartFile file);
}
