package com.super_admin_erp.service;

import java.io.IOException;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.super_admin_erp.model.PrintingPic;
import com.super_admin_erp.repository.PrintingPicRepository;

@Service
public class PrintingPicService {

    private final PrintingPicRepository repository;

    public PrintingPicService(PrintingPicRepository repository) {
        this.repository = repository;
    }

    public PrintingPic save(MultipartFile file) throws IOException {
        PrintingPic pic = new PrintingPic();
        pic.setPic(file.getBytes()); // ✅ convert uploaded file to byte[]
        return repository.save(pic);
    }

    public List<PrintingPic> getAll() {
        return repository.findAll();
    }

    public PrintingPic getById(Long id) {
        return repository.findById(id).orElseThrow(() -> new RuntimeException("Not found"));
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}