package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Certificate;
import com.example.demo.service.CertificateService;

@RestController
public class CertificateController {
	
	@Autowired
	CertificateService cser;
	
	@PostMapping("/addCertificate")
	public Certificate regCertificate(@RequestBody Certificate cft)
	{
		return cser.addCertificate(cft);
	}
	
	@GetMapping("/getcft")
	public List<Certificate> getcft()
	{
		return cser.getCertificate();
	}
	
	@DeleteMapping("/deletecft/{id}")
	public void deleteCertificate(@PathVariable long id)
	{
		cser.deleteCertificate(id);
	}
	
	@PutMapping("/updatecft")
	public Certificate updateCertificate(@RequestBody Certificate cft)
	{
		return cser.updateCertificate(cft);
	}

}
