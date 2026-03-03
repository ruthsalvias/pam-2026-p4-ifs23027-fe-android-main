# Backend Entity Classes dan API untuk Spring Boot (File Upload)

**Catatan:** Sistem ini menggunakan **MULTIPART FILE UPLOAD** - bukan URL string!

Gunakan entity classes di bawah ini untuk project backend Anda. Copy-paste ke project backend.

---

## 1. Dinosaurus Entity
```java
package org.delcom.pam_p4_ifs23027.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "dinosaurus")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Dinosaurus {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    @Column(nullable = false, length = 100)
    private String nama;
    
    @Column(nullable = false, length = 100)
    private String namaLatin;
    
    @Column(nullable = false, length = 50)
    private String era;
    
    @Column(length = 500)
    private String deskripsi;
    
    @Column(columnDefinition = "TEXT")
    private String tentang;
    
    @Column(columnDefinition = "JSON")
    private String ciriCiri;  // Format: ["ciri1", "ciri2", "ciri3"]
    
    @Column(length = 500)
    private String gambar;  // Path atau nama file yang disimpan di server
    
    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();
}
```

---

## 2. TumbuhanPurba Entity
```java
package org.delcom.pam_p4_ifs23027.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "tumbuhan_purba")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TumbuhanPurba {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    @Column(nullable = false, length = 100)
    private String nama;
    
    @Column(nullable = false, length = 100)
    private String namaLatin;
    
    @Column(nullable = false, length = 50)
    private String era;
    
    @Column(length = 500)
    private String deskripsi;
    
    @Column(columnDefinition = "TEXT")
    private String tentang;
    
    @Column(columnDefinition = "JSON")
    private String ciriCiri;  // Format: ["ciri1", "ciri2", "ciri3"]
    
    @Column(length = 500)
    private String gambar;  // Path atau nama file yang disimpan di server
    
    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();
}
```

---

## 3. BuahPurba Entity
```java
package org.delcom.pam_p4_ifs23027.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Entity
@Table(name = "buah_purba")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BuahPurba {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    @Column(nullable = false, length = 100)
    private String nama;
    
    @Column(nullable = false, length = 100)
    private String namaLatin;
    
    @Column(nullable = false, length = 50)
    private String era;
    
    @Column(length = 500)
    private String deskripsi;
    
    @Column(columnDefinition = "TEXT")
    private String tentang;
    
    @Column(columnDefinition = "JSON")
    private String ciriCiri;  // Format: ["ciri1", "ciri2", "ciri3"]
    
    @Column(length = 500)
    private String gambar;  // Path atau nama file yang disimpan di server
    
    @Column(name = "created_at")
    private LocalDateTime createdAt = LocalDateTime.now();
}
```

---

## 4. REST Controller Contoh (dengan File Upload)

```java
package org.delcom.pam_p4_ifs23027.controller;

import org.delcom.pam_p4_ifs23027.dto.ResponseMessage;
import org.delcom.pam_p4_ifs23027.entity.Dinosaurus;
import org.delcom.pam_p4_ifs23027.service.DinosaurusService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/dinosaurus")
public class DinosaurusController {
    
    @Autowired
    private DinosaurusService service;
    
    // POST dengan single file upload
    @PostMapping
    public ResponseEntity<ResponseMessage<Dinosaurus>> create(
            @RequestParam("nama") String nama,
            @RequestParam("namaLatin") String namaLatin,
            @RequestParam("era") String era,
            @RequestParam("deskripsi") String deskripsi,
            @RequestParam("tentang") String tentang,
            @RequestParam("ciriCiri") String ciriCiri,  // JSON: ["ciri1", "ciri2"]
            @RequestParam("gambar") MultipartFile gambar) {  // File yang di-upload
        
        try {
            Dinosaurus dinosaurus = new Dinosaurus();
            dinosaurus.setNama(nama);
            dinosaurus.setNamaLatin(namaLatin);
            dinosaurus.setEra(era);
            dinosaurus.setDeskripsi(deskripsi);
            dinosaurus.setTentang(tentang);
            dinosaurus.setCiriCiri(ciriCiri);
            
            // Simpan file ke disk/storage
            String filePath = service.saveFile(gambar);  // Implement ini di Service
            dinosaurus.setGambar(filePath);
            
            Dinosaurus saved = service.save(dinosaurus);
            
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(new ResponseMessage<>(
                            "201",
                            "Dinosaurus berhasil ditambahkan",
                            saved
                    ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ResponseMessage<>(
                            "400",
                            "Error: " + e.getMessage(),
                            null
                    ));
        }
    }
}
```

---

## 5. Service dengan File Upload Handler

```java
package org.delcom.pam_p4_ifs23027.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import org.delcom.pam_p4_ifs23027.entity.Dinosaurus;
import org.delcom.pam_p4_ifs23027.repository.DinosaurusRepository;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Service
public class DinosaurusService {
    
    @Autowired
    private DinosaurusRepository repository;
    
    @Value("${file.upload-dir:uploads/dinosaurus}")  // Config di application.yml
    private String uploadDir;
    
    public String saveFile(MultipartFile file) throws Exception {
        // Generate unique filename
        String originalFilename = file.getOriginalFilename();
        String fileExtension = originalFilename.substring(originalFilename.lastIndexOf("."));
        String uniqueFilename = UUID.randomUUID().toString() + fileExtension;
        
        // Create directory if not exists
        File uploadDirectory = new File(uploadDir);
        if (!uploadDirectory.exists()) {
            uploadDirectory.mkdirs();
        }
        
        // Save file
        Path filePath = Paths.get(uploadDir, uniqueFilename);
        Files.write(filePath, file.getBytes());
        
        // Return relative path untuk disimpan di database
        return "uploads/dinosaurus/" + uniqueFilename;
    }
    
    public Dinosaurus save(Dinosaurus dinosaurus) {
        return repository.save(dinosaurus);
    }
}
```

---

## 6. Application.yml Configuration

```yaml
server:
  port: 8080
  servlet:
    multipart:
      max-file-size: 10MB      # Max upload size
      max-request-size: 10MB

spring:
  datasource:
    url: jdbc:mysql://localhost:3306/zaman_purba
    username: root
    password: your_password
  jpa:
    hibernate:
      ddl-auto: update

file:
  upload-dir: uploads/dinosaurus
  serve-dir: /uploads/**     # Serve uploaded files
```

---

## 7. Static Resource Configuration (untuk serve uploaded files)

```java
package org.delcom.pam_p4_ifs23027.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {
    
    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        registry
            .addResourceHandler("/uploads/**")
            .addResourceLocations("file:uploads/");  // Serve from file system
    }
}
```

---

## 8. Response DTO

```java
package org.delcom.pam_p4_ifs23027.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ResponseMessage<T> {
    private String status;
    private String message;
    private T data;
}
```

---

## Cara Kerja Flow:

### Android → Backend:
1. User pilih gambar dari galeri → `gambarUri: Uri`
2. Form disubmit dengan file
3. APP kirim MULTIPART request ke backend:
   ```
   POST /api/dinosaurus
   Content-Type: multipart/form-data
   
   nama=Tyrannosaurus Rex
   namaLatin=T. rex
   era=Cretaceous
   deskripsi=Raja dinosaurus
   tentang=Predator terbesar...
   ciriCiri=["Gigi tajam", "Ukuran besar"]
   gambar=<binary file data>
   ```

### Backend → Database:
1. Terima file dari request
2. Simpan file ke disk (`/uploads/dinosaurus/uuid.jpg`)
3. Simpan path file ke database
4. Return response dengan data yang sudah disimpan
5. Android bisa download gambar nanti dengan URL: `https://api.com/uploads/dinosaurus/uuid.jpg`

---

## Setup Completion Checklist:

- [ ] Copy 3 Entity classes (Dinosaurus, TumbuhanPurba, BuahPurba)
- [ ] Setup Database schema (run migrations/ddl-auto)
- [ ] Create REST Controller dengan multipart upload
- [ ] Implement Service dengan file saving logic
- [ ] Configure application.yml dengan upload-dir
- [ ] Setup WebConfig untuk serve static files
- [ ] Test dengan Postman/Insomnia:
  ```
  POST http://localhost:8080/api/dinosaurus
  body: form-data
  - nama: "Triceratops"
  - namaLatin: "Triceratops horridus"
  - era: "Cretaceous"
  - deskripsi: "Dinosaurus bersudut"
  - tentang: "Herbivora dengan tiga tanduk..."
  - ciriCiri: ["Tiga tanduk", "Perisai kepala"]
  - gambar: <select file>
  ```


