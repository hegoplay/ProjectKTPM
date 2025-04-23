package iuh.fit.se.serviceImpl;

import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

import iuh.fit.se.mapper.ProductMapper;
import iuh.fit.se.model.Images;
import iuh.fit.se.model.Product;
import iuh.fit.se.model.dto.CreateProductRequestDto;
import iuh.fit.se.repo.ProductRepository;
import iuh.fit.se.service.ProductService;
import iuh.fit.se.service.ThirdPartyService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Service
@Slf4j
 @RequiredArgsConstructor
public class ProductServiceImpl implements ProductService{

	private final ThirdPartyService thirdPartyService;
	private final ProductRepository productRepository;
	private final ProductMapper productMapper;
	
	@Override
	public void createProduct(CreateProductRequestDto dto) {
		Product sanPham = productMapper.toEntity(dto);
		Images images = new Images();
//		images.setCoverImage(dto.getImage() != null ? thirdPartyService.uploadFile(dto.getImage()) : null);
//		images.setVideo(dto.getVideo() != null ? thirdPartyService.uploadFile(dto.getVideo()) : null);
//		List<String> imageList = Arrays.asList(dto.getImages()).stream().map(file -> file != null ? thirdPartyService.uploadFile(file) : null).toList();
//		images.setImageList(imageList);
		sanPham.setImages(images);
		String uuid = java.util.UUID.randomUUID().toString();
		sanPham.setId(uuid);
		productRepository.saveProdcut(sanPham);
	}

}
