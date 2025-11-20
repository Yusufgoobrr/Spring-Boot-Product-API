package org.amigoscode.product;

import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {
    NewProductBluePrint newProductBluePrint;
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public List<ProductResponseDTO> getAllProducts() {
        return productService.getAllProducts();
    }

    @GetMapping("/{id}")
    public Optional<ProductResponseDTO> getProductsById(@PathVariable UUID id) {
        return productService.getProductsById(id);
    }

    @DeleteMapping("/{id}")
    public void deleteProductsById(@PathVariable UUID id) {
        productService.deleteProductsById(id);
    }

    @PostMapping()
    public String addNewProduct(@RequestBody @Valid NewProductBluePrint newProductBluePrint) {
        return productService.addNewProduct(newProductBluePrint);
    }

    @PutMapping("/{id}")
    public String modifyNewProduct(@PathVariable UUID id, @RequestBody @Valid UpdateExistingProductDTO updateExistingProductDTO) {
         productService.modifyNewProduct(id, updateExistingProductDTO);
        return "Succsessfully Modified";
    }
}
