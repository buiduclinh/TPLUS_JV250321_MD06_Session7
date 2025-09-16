package ra.edu.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import ra.edu.model.dto.response.ApiDataResponse;
import ra.edu.model.entity.Product;
import ra.edu.service.ProductService;

import java.io.IOException;
import java.net.URI;

@RestController
@RequestMapping("/products")
@PreAuthorize("hasRole('ADMIN')")
public class ProductController {
    @Autowired
    private ProductService  productService;

    @GetMapping
    private ResponseEntity<ApiDataResponse<Page<Product>>> getAllProducts(@RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "5") int size){
        ApiDataResponse<Page<Product>> apiDataResponse = productService.findAll(page, size);
        return ResponseEntity.ok(apiDataResponse);
    }

    @PostMapping
    private ResponseEntity<ApiDataResponse<Product>> create(@RequestParam String img, @RequestParam MultipartFile file, @RequestBody Product product) throws IOException {
        ApiDataResponse<Product> apiDataResponse = productService.save(img, file, product);
        return ResponseEntity.created(URI.create("/products/"+product.getId())).body(apiDataResponse);
    }

    @PutMapping("/{id}")
    private ResponseEntity<ApiDataResponse<Product>> update(@PathVariable Long id, @RequestParam String img, @RequestParam MultipartFile file, @RequestBody Product product) throws IOException {
        ApiDataResponse<Product> apiDataResponse = productService.update(img, file, product);
        return ResponseEntity.ok(apiDataResponse);
    }

    @DeleteMapping("/{id}")
    private ResponseEntity<ApiDataResponse<Void>> delete(@PathVariable Long id){
        ApiDataResponse<Void> apiDataResponse = productService.delete(id);
        return ResponseEntity.ok(apiDataResponse);
    }
}
