package org.amigoscode.product;

import org.amigoscode.exception.ResourceNotFound;
import org.springframework.boot.context.config.ConfigDataResourceNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class ProductService {
    private final ProductRepository productRepository;
    NewProductBluePrint newProductBluePrint;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }
    public List<ProductResponseDTO> getAllProducts(){
       return  productRepository.findAll().stream().map(p -> new ProductResponseDTO(p.getId(),
                p.getName(),
                p.getDescription(),
                p.getPrice(),
                p.getImageUrl(),
                p.getStockLevel(),
                p.getCreatedAt(),
                p.getUpdatedAt(),
                p.getDeletedAt())).collect(Collectors.toList());

    } public Optional<ProductResponseDTO> getProductsById(UUID id){
if(productRepository.existsById(id)){
    Optional<ProductResponseDTO>  product = productRepository.findById(id).map(p -> new ProductResponseDTO(p.getId(),
            p.getName(),
            p.getDescription(),
            p.getPrice(),
            p.getImageUrl(),
            p.getStockLevel(),
            p.getCreatedAt(),
            p.getUpdatedAt(),
            p.getDeletedAt()));
    return product;
}else{
    throw new IllegalStateException("IllegalAccsess");
}
    }

    public void deleteProductsById(UUID id) {
        if(productRepository.existsById(id)){
             productRepository.deleteById(id);
        }else{
            throw new ResourceNotFound("IllegalAccsess");
        }
    }

    public String addNewProduct(NewProductBluePrint newProductBluePrint) {
        Product product = new Product(UUID.randomUUID(),newProductBluePrint.name(),newProductBluePrint.description(),newProductBluePrint.price(),newProductBluePrint.imageUrl(),newProductBluePrint.stockLevel());
productRepository.save(product);
return "Person named: " + product.getName()+" has been saved to database successfully.";
    }

    public void modifyNewProduct(UUID id, UpdateExistingProductDTO dto) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFound("product with id [" + id + "] not found"));

        if (dto.name() != null && !dto.name().equals(product.getName())) {
            product.setName(dto.name());
        }

        if (dto.description() != null && !dto.description().equals(product.getDescription())) {
            product.setDescription(dto.description());
        }

        if (dto.price() != null && product.getPrice().compareTo(dto.price()) != 0) {
            product.setPrice(dto.price());
        }

        if (dto.imageUrl() != null && !dto.imageUrl().equals(product.getImageUrl())) {
            product.setImageUrl(dto.imageUrl());
        }

        if (dto.stockLevel() != null && !dto.stockLevel().equals(product.getStockLevel())) {
            product.setStockLevel(dto.stockLevel());
        }

        productRepository.save(product);
    }

}
