package com.super_admin_erp.controller;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.super_admin_erp.config.DataSourceConfig;
import com.super_admin_erp.model.PrintingPic;
import com.super_admin_erp.service.PrintingPicService;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.http.MediaType;
import java.util.Base64;




@RestController
@RequestMapping("/api/printing-pic")
public class PrintingPicController extends BaseController{
	@Autowired
    private DataSourceConfig dataSourceConfig;

    private final PrintingPicService service;

    public PrintingPicController(PrintingPicService service) {
        this.service = service;
    }

    @PostMapping("/upload")
    public ResponseEntity<PrintingPic> upload(@RequestParam("file") MultipartFile file,
                                              HttpServletRequest request) throws IOException {
        setDatabaseContextFromHeader(request);
       
            return ResponseEntity.ok(service.save(file));
       
    }

//    @PutMapping("/update/{id}")
//    public ResponseEntity<PrintingPic> update(@PathVariable Long id,
//                                              @RequestParam("file") MultipartFile file,
//                                              HttpServletRequest request) throws IOException {
//        setDatabaseContextFromHeader(request);
//       
//            return ResponseEntity.ok(service.update(id, file));
//      
//    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id,
                                       HttpServletRequest request) {
        setDatabaseContextFromHeader(request);
       
            service.delete(id);
            return ResponseEntity.noContent().build();
       
    }

    @GetMapping("/all")
    public ResponseEntity<List<PrintingPic>> getAll(HttpServletRequest request) {
        setDatabaseContextFromHeader(request);
        try {
            return ResponseEntity.ok(service.getAll());
        } finally {
            clearDatabaseContext();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<PrintingPic> getById(@PathVariable Long id,
                                               HttpServletRequest request) {
        setDatabaseContextFromHeader(request);
        try {
            return ResponseEntity.ok(service.getById(id));
        } finally {
            clearDatabaseContext();
        }
    }

    // Extra endpoint to directly view image as Base64 string
    @GetMapping("/{id}/view")
    public ResponseEntity<String> viewImage(@PathVariable Long id,
                                            HttpServletRequest request) {
        setDatabaseContextFromHeader(request);
        try {
            PrintingPic pic = service.getById(id);
            String base64 = Base64.getEncoder().encodeToString(pic.getPic());
            return ResponseEntity.ok("data:image/png;base64," + base64);
        } finally {
            clearDatabaseContext();
        }
    }

    // Extra endpoint to return raw image bytes
    @GetMapping(value = "/{id}/raw", produces = MediaType.IMAGE_PNG_VALUE)
    public ResponseEntity<byte[]> getRawImage(@PathVariable Long id,
                                              HttpServletRequest request) {
        setDatabaseContextFromHeader(request);
        try {
            PrintingPic pic = service.getById(id);
            return ResponseEntity.ok(pic.getPic());
        } finally {
            clearDatabaseContext();
        }
    }
}