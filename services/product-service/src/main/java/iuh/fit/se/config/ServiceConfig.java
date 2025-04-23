package iuh.fit.se.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import iuh.fit.se.model.Product;
import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbEnhancedClient;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbTable;
import software.amazon.awssdk.enhanced.dynamodb.TableSchema;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.dynamodb.DynamoDbClient;
import software.amazon.awssdk.services.s3.S3Client;

@Configuration
public class ServiceConfig {
	
	@Value("${aws.accessKeyId}")
	private String accessKeyId;

	@Value("${aws.secretKey}")
	private String secretKey;

	@Value("${aws.region}")
	private String region;
	
	@Bean
    DynamoDbTable<Product> userTable(DynamoDbEnhancedClient enhancedClient) {
        return enhancedClient.table("sanPham", TableSchema.fromBean(Product.class));
    }
	
	@Bean
	DynamoDbClient dynamoDbClient() {
		AwsBasicCredentials credentials = AwsBasicCredentials.create(accessKeyId, secretKey);
		return DynamoDbClient.builder().region(Region.AP_SOUTHEAST_1) // Thay bằng region của bạn
				.credentialsProvider(StaticCredentialsProvider.create(credentials)).build();
	}

	
	@Bean
	DynamoDbEnhancedClient dynamoDbEnchancedClient() {
//		AwsBasicCredentials credentials = AwsBasicCredentials.create(accessKeyId, secretKey);
		return DynamoDbEnhancedClient.builder().dynamoDbClient(dynamoDbClient()).extensions().build();
	}
	
	@Bean
	S3Client s3Client() {
		AwsBasicCredentials credentials = AwsBasicCredentials.create(accessKeyId, secretKey);
		return S3Client.builder().region(Region.AP_SOUTHEAST_1) // Thay bằng region của bạn
				.credentialsProvider(StaticCredentialsProvider.create(credentials)).build();
	}
}
