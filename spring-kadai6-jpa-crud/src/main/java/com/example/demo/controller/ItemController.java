package com.example.demo.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.demo.entity.Category;
import com.example.demo.entity.Item;
import com.example.demo.repository.CategoryRepository;
import com.example.demo.repository.ItemRepository;

import lombok.AllArgsConstructor;

@Controller
@AllArgsConstructor
public class ItemController {

	private final ItemRepository itemRepository;
	private final CategoryRepository categoryRepository;

	@GetMapping({ "/", "/items" })
	public String index(Model model) {
		List<Item> item = itemRepository.findAll();
		List<Category> categoryList = categoryRepository.findAll();
		model.addAttribute("categories", categoryList);
		model.addAttribute("items", item);
		return "items";
	}

	@GetMapping("/items/add")
	public String create() {
		return "addItem";
	}

	@PostMapping("/items/add")
	public String store(
			@RequestParam(defaultValue = "") Integer categoryId,
			@RequestParam(defaultValue = "") String name,
			@RequestParam(defaultValue = "") Integer price) {
		Item item = new Item(categoryId, name, price);
		itemRepository.save(item);
		return "redirect:/items";
	}

	@GetMapping("/items/{id}/edit")
	public String edit(@PathVariable Integer id, Model model) {
		Item item = itemRepository.findById(id).get();
		model.addAttribute("item", item);
		return "editItem";
	}

	@PostMapping("/items/{id}/edit")
	public String update(
			@PathVariable Integer id,
			@RequestParam(defaultValue = "") Integer categoryId,
			@RequestParam(defaultValue = "") String name,
			@RequestParam(defaultValue = "") Integer price,
			Model model) {
		Item item = itemRepository.findById(id).get();
		item.setCategoryId(categoryId);
		item.setName(name);
		item.setPrice(price);

		itemRepository.save(item);

		model.addAttribute("item", item);

		return "redirect:/items";
	}

	@PostMapping("/items/{id}/delete")
	public String delete(
			@PathVariable Integer id) {
		itemRepository.deleteById(id);
		return "redirect:/items";
	}

	@GetMapping("/category/add")
	public String createCategory() {
		return "addCategory";
	}

	@PostMapping("/category/add")
	public String storeCategory(
			@RequestParam(defaultValue = "") String name) {
		Category category = new Category(name);
		categoryRepository.save(category);
		return "redirect:/items";
	}

	@GetMapping("/category/{id}/edit")
	public String editCategory(
			@PathVariable Integer id,
			Model model) {
		Category category = categoryRepository.findById(id).get();
		model.addAttribute("category", category);
		return "editCategory";
	}

	@PostMapping("/category/{id}/edit")
	public String updateCategory(
			@PathVariable Integer id,
			@RequestParam(defaultValue = "") String name) {
		Category category = categoryRepository.findById(id).get();
		category.setName(name);
		categoryRepository.save(category);

		return "redirect:/items";

	}

	@PostMapping("/category/{id}/delete")
	public String deleteCategory(@PathVariable Integer id) {
		categoryRepository.deleteById(id);
		return "redirect:/items";
	}

}
