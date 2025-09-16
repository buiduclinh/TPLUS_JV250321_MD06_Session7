package ra.edu.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import ra.edu.image.service.CloudinaryService;
import ra.edu.model.dto.response.ApiDataResponse;
import ra.edu.model.entity.Product;
import ra.edu.repo.ProductRepository;
import ra.edu.service.ProductService;

import java.io.IOException;

@Service
public class ProductServiceImpl implements ProductService {
    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CloudinaryService cloudinaryService;

    public Product findById(Long id) {
        return productRepository.findById(id).orElseThrow(() -> new RuntimeException("<UNK>"));
    }

    public ApiDataResponse<Page<Product>> findAll(int page, int size) {
        Page<Product> productPage = productRepository.findAll(PageRequest.of(page, size));
        ApiDataResponse<Page<Product>> apiDataResponse = new ApiDataResponse<>();
        apiDataResponse.setData(productPage);
        apiDataResponse.setErrors(null);
        apiDataResponse.setMessage("Products found");
        apiDataResponse.setSuccess(true);
        apiDataResponse.setStatus(HttpStatus.OK);
        return apiDataResponse;
    }

    public ApiDataResponse<Product> save(String image, MultipartFile multipartFile, Product product) throws IOException {
        product.setImage(cloudinaryService.uploadImage(image, multipartFile));
        Product savedProduct = productRepository.save(product);
        ApiDataResponse<Product> apiDataResponse = new ApiDataResponse<>();
        apiDataResponse.setData(savedProduct);
        apiDataResponse.setErrors(null);
        apiDataResponse.setMessage("Product saved");
        apiDataResponse.setSuccess(true);
        apiDataResponse.setStatus(HttpStatus.CREATED);
        return apiDataResponse;
    }

    public ApiDataResponse<Product> update(String image, MultipartFile multipartFile, Product product) throws IOException {
        Product foundProduct = findById(product.getId());
        if (foundProduct.getImage() != null && !foundProduct.getImage().isEmpty()) {
            foundProduct.setImage(cloudinaryService.uploadImage(image,multipartFile));
        }
        foundProduct.setProductName(product.getProductName());
        foundProduct.setPrice(product.getPrice());
        foundProduct.setStock(product.getStock());
        foundProduct.setDescription(product.getDescription());
        Product updatedProduct = productRepository.save(foundProduct);
        ApiDataResponse<Product> apiDataResponse = new ApiDataResponse<>();
        apiDataResponse.setData(updatedProduct);
        apiDataResponse.setErrors(null);
        apiDataResponse.setMessage("Product updated");
        apiDataResponse.setSuccess(true);
        apiDataResponse.setStatus(HttpStatus.OK);
        return apiDataResponse;
    }

    public ApiDataResponse<Void> delete(Long id) {
        if(productRepository.existsById(id)){
            productRepository.deleteById(id);
            ApiDataResponse<Void> apiDataResponse = new ApiDataResponse<>();
            apiDataResponse.setSuccess(true);
            apiDataResponse.setMessage("Product deleted");
            apiDataResponse.setErrors(null);
            apiDataResponse.setSuccess(true);
            apiDataResponse.setStatus(HttpStatus.OK);
            return apiDataResponse;
        }
        else{
            ApiDataResponse<Void> apiDataResponse = new ApiDataResponse<>();
            apiDataResponse.setSuccess(false);
            apiDataResponse.setMessage("Product not found");
            apiDataResponse.setErrors(null);
            apiDataResponse.setSuccess(false);
            apiDataResponse.setStatus(HttpStatus.NOT_FOUND);
            return apiDataResponse;
        }
    }
}
