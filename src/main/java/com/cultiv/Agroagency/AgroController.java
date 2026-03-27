package com.cultiv.Agroagency;

import com.cultiv.*;
import com.cultiv.Admin.Blog;
import com.cultiv.Admin.ServiceAdmin;
import com.cultiv.security.JwtAuthenticationRequest;
import com.cultiv.security.JwtAuthenticationResponse;
import com.cultiv.security.JwtTokenUtil;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/agro")
@CrossOrigin(origins = "*", maxAge = 3600)
public class AgroController {

    @Autowired
    private ServiceAgro sa;

    @Autowired
    private FarmService fs;

    @Autowired
    private ServiceAdmin saa;

    @Autowired
    private JwtTokenUtil jwtTokenUtil;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private PasswordEncoder passwordEncoder;

    /**
     * Get home page data with blogs
     */
    @GetMapping("/home")
    public ResponseEntity<?> getHome() {
        try {
            Map<String, Object> response = new HashMap<>();
            List<Blog> blogs = saa.showallBlog();

            response.put("success", true);
            response.put("blogs", blogs);

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new HashMap<String, String>() {{
                        put("success", "false");
                        put("message", "Error fetching home data: " + e.getMessage());
                    }});
        }
    }

    /**
     * Register agroagency
     */
    @PostMapping(value = "/register",consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> registerAgroagency(
            @RequestPart("agroagency") String agroagencyJson,
            @RequestPart(value = "certificate", required = false) MultipartFile certificate) {
        try {
            ObjectMapper mapper = new ObjectMapper();
            AgroEntity agroagency = mapper.readValue(agroagencyJson, AgroEntity.class);
            AgroEntity existingAgro = sa.checkemailagro(agroagency.getEmail());

            if (existingAgro != null) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body(new HashMap<String, String>() {{
                            put("success", "false");
                            put("message", "Email already registered");
                        }});
            }

            // Handle file upload
            if (certificate != null && !certificate.isEmpty()) {
                String filename = certificate.getOriginalFilename();
                String path = "D:\\2026\\Project\\Cultiv8\\src\\main\\resources\\static\\certificate";

                try {
                    File dir = new File(path);
                    if (!dir.exists()) {
                        dir.mkdirs();
                    }

                    BufferedOutputStream bos = new BufferedOutputStream(
                            new FileOutputStream(path + "/" + filename));
                    bos.write(certificate.getBytes());
                    bos.close();

                    agroagency.setDocument(filename);
                } catch (IOException e) {
                    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                            .body(new HashMap<String, String>() {{
                                put("success", "false");
                                put("message", "File upload failed: " + e.getMessage());
                            }});
                }
            }

            // Encode password
            agroagency.setPassword(passwordEncoder.encode(agroagency.getPassword()));
            agroagency.setStatus("pending");

            sa.registeragro(agroagency);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Agroagency registered successfully. Awaiting admin approval.");
            response.put("agroId", agroagency.getId());

            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new HashMap<String, String>() {{
                        put("success", "false");
                        put("message", "Registration failed: " + e.getMessage());
                    }});
        }
    }

    /**
     * Agroagency login with JWT token
     */
    @PostMapping("/login")
    public ResponseEntity<?> loginAgroagency(@RequestBody JwtAuthenticationRequest authRequest) {
        try {
            AgroEntity agroagency = sa.CheckLoginagro(authRequest.getEmail(), authRequest.getPassword());

            if (agroagency == null) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body(new HashMap<String, String>() {{
                            put("success", "false");
                            put("message", "Invalid email or password");
                        }});
            }

            if (!"approved".equals(agroagency.getStatus())) {
                return ResponseEntity.status(HttpStatus.FORBIDDEN)
                        .body(new HashMap<String, String>() {{
                            put("success", "false");
                            put("message", "Your account is not approved yet");
                        }});
            }

            // Generate JWT token
            String token = jwtTokenUtil.generateToken(agroagency.getEmail(), "AGROAGENCY", agroagency.getEmail());

            JwtAuthenticationResponse response = new JwtAuthenticationResponse(
                    token,
                    agroagency.getName(),
                    agroagency.getEmail(),
                    "AGROAGENCY",
                    "Login successful",
                    true
            );
            response.setEmail(agroagency.getEmail());

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new HashMap<String, String>() {{
                        put("success", "false");
                        put("message", "Login failed: " + e.getMessage());
                    }});
        }
    }

    /**
     * Get agroagency profile
     */
    @GetMapping("/profile/{email}")
    public ResponseEntity<?> getAgroProfile(@PathVariable String email) {
        try {
            AgroEntity agroagency = sa.checkemailagro(email);

            if (agroagency == null) {
                return ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(new HashMap<String, String>() {{
                            put("success", "false");
                            put("message", "Agroagency not found");
                        }});
            }

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("agroagency", agroagency);

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new HashMap<String, String>() {{
                        put("success", "false");
                        put("message", "Error fetching profile: " + e.getMessage());
                    }});
        }
    }

    /**
     * Update agroagency profile
     */
    @PutMapping("/profile/update")
    public ResponseEntity<?> updateAgroProfile(@RequestBody AgroEntity agroagency) {
        try {
            sa.registeragro(agroagency);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Profile updated successfully");

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new HashMap<String, String>() {{
                        put("success", "false");
                        put("message", "Profile update failed: " + e.getMessage());
                    }});
        }
    }

    /**
     * Add product
     */
    @PostMapping("/product/add")
    public ResponseEntity<?> addProduct(@RequestBody Product product) {
        try {
            sa.addnewProduct(product);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Product added successfully");
            response.put("productId", product.getId());

            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new HashMap<String, String>() {{
                        put("success", "false");
                        put("message", "Product addition failed: " + e.getMessage());
                    }});
        }
    }

    /**
     * Get all products by agroagency
     */
    @GetMapping("/products/{agroId}")
    public ResponseEntity<?> getAgroProducts(@PathVariable int agroId) {
        try {
            List<Product> products = sa.findbyId(agroId);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("products", products);

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new HashMap<String, String>() {{
                        put("success", "false");
                        put("message", "Error fetching products: " + e.getMessage());
                    }});
        }
    }

    /**
     * Update product
     */
    @PutMapping("/product/{id}")
    public ResponseEntity<?> updateProduct(@PathVariable int id, @RequestBody Product product) {
        try {
            product.setId(id);
            sa.addnewProduct(product);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Product updated successfully");

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new HashMap<String, String>() {{
                        put("success", "false");
                        put("message", "Product update failed: " + e.getMessage());
                    }});
        }
    }

    /**
     * Delete product
     */
    @DeleteMapping("/product/{id}")
    public ResponseEntity<?> deleteProduct(@PathVariable int id) {
        try {
            sa.deleteProduct(id);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Product deleted successfully");

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new HashMap<String, String>() {{
                        put("success", "false");
                        put("message", "Product deletion failed: " + e.getMessage());
                    }});
        }
    }

    /**
     * Get all products
     */
    @GetMapping("/products")
    public ResponseEntity<?> getAllProducts() {
        try {
            List<Product> products = sa.showallpage();

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("products", products);

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new HashMap<String, String>() {{
                        put("success", "false");
                        put("message", "Error fetching products: " + e.getMessage());
                    }});
        }
    }

    /**
     * Search products by name
     */
    @GetMapping("/products/search")
    public ResponseEntity<?> searchProducts(@RequestParam String name) {
        try {
            List<Product> products = sa.findbynameProduct(name);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("products", products);

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new HashMap<String, String>() {{
                        put("success", "false");
                        put("message", "Product search failed: " + e.getMessage());
                    }});
        }
    }

    /**
     * Get all agroagencies
     */
    @GetMapping("/all")
    public ResponseEntity<?> getAllAgroagencies() {
        try {
            List<AgroEntity> agroagencies = sa.getApproveAgro();

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("agroagencies", agroagencies);

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new HashMap<String, String>() {{
                        put("success", "false");
                        put("message", "Error fetching agroagencies: " + e.getMessage());
                    }});
        }
    }

    /**
     * Get statistics
     */
    @GetMapping("/stats")
    public ResponseEntity<?> getStats() {
        try {
            Map<String, Object> response = new HashMap<>();
            int totalProducts = (int) sa.countProduct();
            int totalAgroagencies = (int) sa.countagroagency();

            response.put("success", true);
            response.put("totalProducts", totalProducts);
            response.put("totalAgroagencies", totalAgroagencies);

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new HashMap<String, String>() {{
                        put("success", "false");
                        put("message", "Error fetching stats: " + e.getMessage());
                    }});
        }
    }
}

