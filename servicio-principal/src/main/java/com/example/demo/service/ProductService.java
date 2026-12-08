package com.example.demo.service;

import com.example.demo.dto.DiscountResponse;
import com.example.demo.dto.ProductRequest;
import com.example.demo.dto.ProductResponse;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.Category;
import com.example.demo.model.Product;
import com.example.demo.repository.CategoryRepository;
import com.example.demo.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Map;

@Service
public class ProductService {
    private final ProductRepository repo;
    private final CategoryRepository repoCate;
    private final RestClient client;

    @Value("${AUX_URL:http://localhost:3000}")
    private String auxUrl;

    public ProductService(ProductRepository repo, CategoryRepository repoCate, RestClient client) {
        this.repo = repo;
        this.repoCate = repoCate;
        this.client = client;
    }

    public ProductResponse toResponse(Product product) {
        Double finalPrice = null;
        try {
            String categoryName = product.getCategory() != null ? product.getCategory().getCategory() : "";
            String url = auxUrl + "/api/discount?price=" + product.getPrice() + "&category=" + categoryName;

            DiscountResponse respuesta = client.get()
                    .uri(url)
                    .retrieve()
                    .body(DiscountResponse.class);

            if (respuesta != null) {
                finalPrice = respuesta.finalPrice();
            }
        } catch (Exception e) {
            System.out.println("Servicio auxiliar de descuentos no disponible: " + e.getMessage());
        }

        return new ProductResponse(
                product.getId(),
                product.getPrice(),
                product.getCategory().getId(),
                product.getCategory().getCategory(),
                product.getName(),
                finalPrice
        );
    }

    public Product toEntity(ProductRequest  req){
        Product product= new Product();
        product.setName(req.name());
        product.setPrice(req.price());
        return product;
    }

    public List<Product> findAll(){
        return repo.findAll();
    }

    public Product findById(Long id){
        Product exist=repo.findById(id).orElseThrow(
                ()-> new ResourceNotFoundException("No se encontro :c, con el id:"+id)
        );
        return exist;
    }

    public Product save(Product product, Long idCategory){
        Category category = repoCate.findById(idCategory).orElseThrow(
                () -> new ResourceNotFoundException("No exite categoria con id:" + idCategory)
        );
        product.setCategory(category);
        return repo.save(product);
    }

    public Product update(Long id,Product product,Long idCategory){
        Product productDb = repo.findById(id).orElseThrow(
                ()->new ResourceNotFoundException("No se encontro :c ,con el id:"+id)
        );
        Category category = repoCate.findById(idCategory).orElseThrow(
                () -> new ResourceNotFoundException("No exite categoria con id:" + idCategory)
        );

        productDb.setName(product.getName());
        productDb.setPrice(product.getPrice());
        productDb.setCategory(category);
        return repo.save(productDb);
    }

    public boolean delete(Long id){
        if (!repo.existsById(id)) {
            return false;
        }
        repo.deleteById(id);
        return true;
    }

}
