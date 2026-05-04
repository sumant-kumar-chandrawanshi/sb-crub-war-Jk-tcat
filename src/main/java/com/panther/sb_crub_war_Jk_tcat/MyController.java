package com.panther.sb_crub_war_Jk_tcat;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

@RestController
public class MyController {
	@Autowired
	HospitalRepository hpRepo;
	
	@GetMapping("/")
	public String test() {
		return "test";
	}
	@GetMapping("/all")
	public List<Hospital> getAll() {
		return hpRepo.findAll();
	}
	@PostMapping("/add")
	public String addInfo(@Valid @RequestBody Hospital hp) {
		hpRepo.save(hp);
		return "add";
	}
	@PutMapping("/edit/{id}")
	public String editInfo(@Valid @RequestBody Hospital hp, @PathVariable Long id) {
		Hospital hos=hpRepo.findById(id).orElse(null);
		hos.setName(hp.getName());
		hos.setEmail(hp.getEmail());
		hpRepo.save(hos);
		return "edit";
	}
	@DeleteMapping("/delete{id}")
	public String deleteInfo(@PathVariable Long id) {
		hpRepo.deleteById(id);
		return "delete";
	}
	@GetMapping("/by/{name}")
	public Hospital getByname(@PathVariable String name) {
		
		return hpRepo.findByName(name);
	}
}
