package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Certificate;
import com.example.demo.repository.CertificateRepository;
import java.util.List;

//service class - CRUD operation
@Service
public class CertificateService {
	
	@Autowired
	public CertificateRepository crepo;
	
	//post data(insert the data into table)
	public Certificate addCertificate(Certificate cft)
	{
		return crepo.save(cft);
	}
	
	//display
	public List<Certificate> getCertificate()
	{
		return crepo.findAll();
	}
	
	//delete data
	public void deleteCertificate(long id)
	{
		crepo.deleteById(id);
	}
	
	//update
	public Certificate updateCertificate(Certificate cft)
	{
		// update table certificate year = 2026 where id = 934766 - sql
		long id =cft.getId();//user input in postman
		Certificate certificate1=crepo.findById(id).get();//find by id(table data in db)
		certificate1.setYear(cft.getYear());
		return crepo.save(cft);
	}

}
