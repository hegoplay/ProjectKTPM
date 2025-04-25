package iuh.fit.se.serviceImpl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

import iuh.fit.se.mapper.ProductMapper;
import iuh.fit.se.model.Images;
import iuh.fit.se.model.Product;
import iuh.fit.se.model.dto.product.ProductCreateRequestDto;
import iuh.fit.se.model.dto.product.ProductResponseDto;
import iuh.fit.se.model.dto.product.ProductUpdateRequestDto;
import iuh.fit.se.repo.ProductRepository;
import iuh.fit.se.service.ProductService;
import iuh.fit.se.service.ThirdPartyService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@Slf4j
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

	private final ThirdPartyService thirdPartyService;
	private final ProductRepository productRepository;
	private final ProductMapper productMapper;

	@Override
	public Mono<ProductResponseDto> createProduct(ProductCreateRequestDto dto) {
		return Mono.just(dto).map(productMapper::toEntity).flatMap(sanPham -> {
			Images images = new Images();
			Mono<String> coverImageMono = dto.getCoverImage() != null
					? thirdPartyService.uploadFile(dto.getCoverImage())
					: Mono.just(null);
			Mono<String> videoMono = dto.getVideo() != null ? thirdPartyService.uploadFile(dto.getVideo())
					: Mono.just(null);
			Flux<String> imageListFlux = Flux.fromIterable(dto.getImages() != null ? dto.getImages() : List.of())
					.flatMap(file -> file != null ? thirdPartyService.uploadFile(file) : Mono.just(null));
			return Mono.zip(coverImageMono, videoMono, imageListFlux.collectList()).map(tuple -> {
				images.setCoverImage(tuple.getT1());
				images.setVideo(tuple.getT2());
				images.setImageList(tuple.getT3());
				sanPham.setImages(images);
				sanPham.setProductId(UUID.randomUUID().toString());
				sanPham.setShow(true);
				sanPham.setSoldCount(0);
				sanPham.setRatingAvg(0.0);
				return sanPham;
			});
		}).flatMap(productRepository::save).map(product -> {
			ProductResponseDto productResponseDto = productMapper.toProductResponseDto(product);
			productResponseDto.setImageList(product.getImages().getImageList());
			productResponseDto.setCoverImage(product.getImages().getCoverImage());
			productResponseDto.setVideo(product.getImages().getVideo());
			productResponseDto.setShow(product.isShow());
			log.info("Product created: {}", productResponseDto);
			return productResponseDto;
		});

	}

	@Override
	public Mono<ProductResponseDto> getProductById(String id) {
		// TODO Auto-generated method stub
		return productRepository.findById(id).map(this::mapProductToResponseDto);
	}

	@Override
	public Mono<Void> updateProduct(String id, ProductUpdateRequestDto dto) {
	    log.info("Starting updateProduct for id: {}, dto: {}", id, dto);
	    if (dto == null) {
	        log.error("DTO is null");
	        return Mono.error(new IllegalArgumentException("ProductUpdateRequestDto cannot be null"));
	    }

	    return productRepository.findById(id)
	            .switchIfEmpty(Mono.error(new RuntimeException("Product not found: " + id)))
	            .doOnNext(product -> {
	            	log.info("Found product: {}", product);
	            	log.info("request dto: {}", dto);
	            	
	            })
	            .flatMap(product -> {
	                // Kiểm tra số lượng ảnh
	                Images currentImages = product.getImages() != null ? product.getImages() : new Images();
	                List<String> currentImageList = currentImages.getImageList() != null 
	                        ? currentImages.getImageList() 
	                        : List.of();

	                log.info("Update product: {}", product);

	                int newImageCount = Optional.ofNullable(dto.getNewImages()).orElse(List.of()).size();
	                int removeImageCount = Optional.ofNullable(dto.getRemoveImages()).orElse(List.of()).size();
	                log.info("Image counts - current: {}, new: {}, remove: {}", 
	                        currentImageList.size(), newImageCount, removeImageCount);

	                if (currentImageList.size() + newImageCount - removeImageCount > 9) {
	                    log.error("Too many images: total would be {}", 
	                            currentImageList.size() + newImageCount - removeImageCount);
	                    return Mono.error(new IllegalArgumentException("Số lượng ảnh tối đa là 9"));
	                }

	                // Upload ảnh mới và xóa ảnh cũ
	                Mono<String> coverImageMono = dto.getCoverImage() != null
	                        ? thirdPartyService.uploadFile(dto.getCoverImage())
	                                .doOnNext(url -> log.info("Uploaded cover image: {}", url))
	                        : Mono.just(currentImages.getCoverImage());
	                log.info("Cover image: {}", dto.getCoverImage() != null ? dto.getCoverImage().filename() : "null");

	                Mono<String> videoMono = dto.getVideo() != null
	                        ? thirdPartyService.uploadFile(dto.getVideo())
	                                .doOnNext(url -> log.info("Uploaded video: {}", url))
	                        : Mono.just(currentImages.getVideo());

	                log.info("New images: {}", dto.getNewImages() != null ? dto.getNewImages():"");
	                
	                Flux<String> uploadNewImagesFlux = Flux
	                        .fromIterable(dto.getNewImages() != null ? dto.getNewImages() : List.of())
	                        .flatMap(file -> file != null ? thirdPartyService.uploadFile(file)
	                                : Mono.just(null)).doOnNext(url -> log.info("Uploaded new image: {}", url)) ;
//	                Flux<String> imageListFlux = Flux.fromIterable(dto.getImages() != null ? dto.getImages() : List.of())
//	    					.flatMap(file -> file != null ? thirdPartyService.uploadFile(file) : Mono.just(null));
	                
	                Flux<Void> deleteOldImagesFlux = Flux
	                        .fromIterable(dto.getRemoveImages() != null ? dto.getRemoveImages() : List.of())
	                        .flatMap(thirdPartyService::deleteFile)
	                        .doOnNext(v -> log.info("Deleted image"))
	                        .onErrorContinue((e, fileName) -> log.warn("Failed to delete file: {}", fileName, e));

	                return Mono.zip(coverImageMono, videoMono, uploadNewImagesFlux.collectList(),
	                        deleteOldImagesFlux.collectList())
	                        .doOnNext(tuple -> log.info("Mono.zip completed: coverImage={}, video={}, newImages={}", 
	                                tuple.getT1(), tuple.getT2(), tuple.getT3()))
	                        .flatMap(tuple -> {
	                            log.info("Entering Mono.zip flatMap");
	                            // Cập nhật thông tin sản phẩm
	                            product.setProductName(dto.getProductName());
	                            product.setPrice(dto.getPrice());
	                            product.setStock(dto.getStock());
	                            product.setDescription(dto.getDescription());
	                            product.setFirstCategories(dto.getFirstCategories());
	                            product.setSecondCategories(dto.getSecondCategories());
	                            log.info("Product name: {}", dto.getProductName());
	                            // Cập nhật hình ảnh
	                            Images images = new Images();
	                            images.setCoverImage(
	                                    tuple.getT1() == null ? currentImages.getCoverImage() : tuple.getT1());
	                            images.setVideo(tuple.getT2() == null ? currentImages.getVideo() : tuple.getT2());

	                            // Kết hợp ảnh cũ (đã loại bỏ ảnh bị xóa) và ảnh mới
	                            List<String> updatedImageList = new ArrayList<>(currentImageList);
	                            updatedImageList.removeAll(Optional.ofNullable(dto.getRemoveImages()).orElse(List.of()));
	                            updatedImageList.addAll(tuple.getT3());
	                            images.setImageList(updatedImageList);

	                            product.setImages(images);
	                            return Mono.just(product);
	                        });
	            })
	            .doOnNext(x -> log.info("Product updated: {}", x))
	            .flatMap(productRepository::save)
	            .doOnSuccess(v -> log.info("Product saved successfully"))
	            .then();
	}

	@Override
	public Mono<Void> deleteProduct(String id) {
		// TODO Auto-generated method stub
		return productRepository.findById(id).switchIfEmpty(Mono.error(new RuntimeException("Product not found: " + id)))
				.flatMap(product -> {
					// Xóa ảnh liên quan đến sản phẩm
					Images images = product.getImages() != null ? product.getImages() : new Images();
					
	                // Collect all image URLs to delete (coverImage, video, and imageList)
	                List<String> urlsToDelete = new ArrayList<>();
	                if (images.getCoverImage() != null) {
	                    urlsToDelete.add(images.getCoverImage());
	                }
	                if (images.getVideo() != null) {
	                    urlsToDelete.add(images.getVideo());
	                }
	                if (images.getImageList() != null) {
	                    urlsToDelete.addAll(images.getImageList());
	                }
	                
	                // Delete all URLs using Flux
	                return Flux.fromIterable(urlsToDelete)
	                        .flatMap(thirdPartyService::deleteFile)
	                        .doOnNext(v -> log.info("Deleted file: {}", v)) // Optional logging
	                        .onErrorContinue((e, url) -> log.warn("Failed to delete file: {}", url, e)) // Handle errors gracefully
	                        .then(productRepository.delete(product)) // Delete product after all files are deleted
	                        .doOnSuccess(v -> log.info("Product deleted successfully: {}", id));
				});
	}

	public Mono<Void> toggleHideProduct(String id,boolean isHide) {
		return productRepository.findById(id).switchIfEmpty(Mono.error(new RuntimeException("Product not found: " + id)))
				.flatMap(product -> {
					product.setShow(isHide);
					return productRepository.save(product);
				}).then();
	}

	@Override
	public Mono<ProductResponseDto> updateAvgRating(String id, Double avgRating) {
		// TODO Auto-generated method stub

		return productRepository.findById(id).switchIfEmpty(Mono.error(new RuntimeException("Product not found: " + id)))
				.flatMap(product -> {
					product.setRatingAvg(avgRating);
					log.info("Product updated with new rating: {}", product);
					return productRepository.save(product);
				}).map(this::mapProductToResponseDto);
	}
	
	private ProductResponseDto mapProductToResponseDto(Product product) {
		ProductResponseDto productResponseDto = productMapper.toProductResponseDto(product);
		productResponseDto.setImageList(product.getImages().getImageList());
		productResponseDto.setCoverImage(product.getImages().getCoverImage());
		productResponseDto.setVideo(product.getImages().getVideo());
		productResponseDto.setShow(product.isShow());
		return productResponseDto;
	}
}
