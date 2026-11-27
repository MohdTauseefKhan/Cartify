package in.mtk.cartify.service;

import in.mtk.cartify.dto.ProductRequest;
import in.mtk.cartify.dto.ProductResponse;
import in.mtk.cartify.entity.Category;
import in.mtk.cartify.entity.Product;
import in.mtk.cartify.mapper.ProductMapper;
import in.mtk.cartify.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;
    private final CategoryService categoryService;

    @Transactional
    public void createProduct(ProductRequest productRequest) {
        Product product = productMapper.toProduct(productRequest);
        Category category = categoryService.getCategoryById(productRequest.getCategoryId());
        product.setCategory(category);

        productRepository.save(product);
    }

    public List<ProductResponse> getAllProducts() {
        List<Product> products = productRepository.findByActiveTrue();
        return productMapper.toProductResponses(products);
    }


    public ProductResponse getProductById(Long id) {
        Product product = productRepository.findById(id).orElseThrow();
        return productMapper.toProductResponse(product);
    }


    @Transactional
    public void updateProductById(Long id, ProductRequest productRequest) {
        Product product = productRepository.findById(id).orElseThrow();
        productMapper.updateProductFromProductRequest(productRequest,product);
        productRepository.save(product);
    }

    @Transactional
    public void deleteProductById(Long id) {
        Product product = productRepository.findById(id).orElseThrow();
        product.setActive(false);
        productRepository.save(product);
    }


    public List<ProductResponse> searchProduct(String q, Pageable pageable) {
        Page<Product> productPage = productRepository.findByNameContainingIgnoreCaseAndActiveTrue(q, pageable);

        return productPage
                .stream()
                .map(productMapper::toProductResponse)
                .toList();
    }
}
