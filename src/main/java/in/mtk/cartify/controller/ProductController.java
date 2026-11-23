package in.mtk.cartify.controller;

import in.mtk.cartify.dto.ProductRequest;
import in.mtk.cartify.dto.ProductResponse;
import in.mtk.cartify.entity.Product;
import in.mtk.cartify.mapper.ProductMapper;
import in.mtk.cartify.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping
    public ResponseEntity<String> createProduct(@RequestBody ProductRequest productRequest){

        productService.createProduct(productRequest);

        return ResponseEntity.ok("Product Created");
    }

    @GetMapping
    public ResponseEntity<List<ProductResponse>> getAllProducts(){
        return ResponseEntity.ok(productService.getAllProducts());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponse> getProductById(@PathVariable Long id){
        return ResponseEntity.ok(productService.getProductById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateProductById(@PathVariable Long id, @RequestBody ProductRequest productRequest){
        if (productRequest!=null) {
            productService.updateProductById(id, productRequest);
            return ResponseEntity.ok("Product Updated");
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST.value()).body("Product Cannot be Null");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProductById(@PathVariable Long id){
        productService.deleteProductById(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @GetMapping("/search")
    public ResponseEntity<List<ProductResponse>> searchProducts(
        @RequestParam String q,
        @RequestParam(defaultValue = "1",required = false) int page,
        @RequestParam(defaultValue = "id",required = false) String sortBy,
        @RequestParam(defaultValue = "ASC",required = false) String sortDir
    ){
        Sort sort =
                (sortDir.equalsIgnoreCase("ASC"))?Sort.by(sortBy).ascending():Sort.by(sortBy).descending();
        Pageable pageable =
                PageRequest.of(page-1,10,sort);

        return ResponseEntity.ok(productService.searchProduct(q,pageable));
    }
}
