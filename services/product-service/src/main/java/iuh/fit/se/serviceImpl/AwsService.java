package iuh.fit.se.serviceImpl;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import software.amazon.awssdk.services.s3.model.PutObjectRequest;

@Slf4j
@Service
@RequiredArgsConstructor
public class AwsService implements iuh.fit.se.service.ThirdPartyService {
	
	@Value("${cloudfront.url}")
	private String cloudFrontUrl = "";	
	@Value("${s3.name}")
	private String bucketName = "";
	
	private final software.amazon.awssdk.services.s3.S3Client s3Client;
	
	
	
	public String uploadFile(MultipartFile file) {
		log.info("Upload file: {}", file.getOriginalFilename());
		String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();

		File convFile = new File(System.getProperty("java.io.tmpdir") + "/" + fileName);
		try (FileOutputStream fos = new FileOutputStream(convFile)) {
			fos.write(file.getBytes());
		}
		catch (IOException e) {
			log.error("Error converting file", e);
			throw new RuntimeException("Error converting file", e);
		}

		PutObjectRequest putObjectRequest = PutObjectRequest.builder().bucket(bucketName).key(fileName).build();

		s3Client.putObject(putObjectRequest, convFile.toPath());
		convFile.delete();

		return cloudFrontUrl + fileName;
	}
}
