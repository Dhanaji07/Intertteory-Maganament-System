package com.Inertteory.Controller;

import java.sql.Savepoint;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Inertteory.model.Product;
import com.Inertteory.service.ProductService;

@RestController
@RequestMapping("/productapi")
public class ProductController {

    @Autowired
    private ProductService productService;

    @GetMapping("/allProduct")
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }
    @PutMapping("/updateProduct/{id}")
    public Product updateProductById(@PathVariable int id,@RequestBody Product productdata)
    {
    	Product product=productService.getProductById(id).orElseThrow();
    	
    	product.setName(productdata.getName());
    	product.setTagline(productdata.getTagline());
    	product.setPrice(productdata.getPrice());
    	return productService.saveProduct(product);
    }
    @GetMapping("/{id}")
    public Optional<Product>findProductById(@PathVariable int id)
    {
    	return Optional.ofNullable(productService.getProductById(id).orElseThrow());
    }
    @PostMapping("/addProduct")
    public Product savingProduct(@RequestBody Product product)
    {
    	return productService.saveProduct(product);
    }
    @DeleteMapping("/deleteProduct/{id}")
    public void deletedProductById(@PathVariable int id) {
        productService.deletedProductById(id);
    }

    
	   
	}
