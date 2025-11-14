package com.example.product.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import com.example.product.Models.Products;

import java.util.ArrayList;
import java.util.List;

@Controller
public class ProductController {
	@GetMapping("/single-product")
	public String singleproduct(Model model) {
		Products product = new Products(101, "Sugar", 55.5);
		model.addAttribute("product", product);
		return "SingleProduct";
	}
	
	@GetMapping("/product-list")
	public String productlist(Model model) {
		List<Products> products = new ArrayList<>();
		products.add(new Products(101, "Sugar", 55.5));
		products.add(new Products(102, "Salt", 20.0));
		products.add(new Products(103, "Wheat Flour", 38.75));
		model.addAttribute("products", products);
		return "ProductList";
	}
}