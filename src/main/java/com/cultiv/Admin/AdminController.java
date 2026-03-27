package com.cultiv.Admin;

import com.cultiv.*;
import com.cultiv.Agroagency.AgroEntity;
import com.cultiv.Agroagency.Product;
import com.cultiv.Agroagency.ServiceAgro;
import com.cultiv.FarmerEntity;
import com.cultiv.security.JwtAuthenticationRequest;
import com.cultiv.security.JwtAuthenticationResponse;
import com.cultiv.security.JwtTokenUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
@CrossOrigin(origins = "*", maxAge = 3600)
public class AdminController {

    @Autowired
    private FarmService fs;

    @Autowired
    private ServiceAgro sa;

    @Autowired
    private ServiceAdmin saa;

    @Autowired
    private JwtTokenUtil jwtTokenUtil;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private PasswordEncoder passwordEncoder;

    /**
     * Admin login with JWT token
     */
    @PostMapping("/login")
    public ResponseEntity<?> adminLogin(@RequestBody JwtAuthenticationRequest authRequest) {
        try {
            // Check if it's main admin
            if ("admin".equals(authRequest.getEmail()) && "admin123".equals(authRequest.getPassword())) {
                String token = jwtTokenUtil.generateToken("admin", "ADMIN", "1");

                JwtAuthenticationResponse response = new JwtAuthenticationResponse(
                        token,
                        "Admin",
                        "1",
                        "ADMIN",
                        "Login successful",
                        true
                );
                response.setEmail("admin");

                return ResponseEntity.ok(response);
            }

            // Check if it's subadmin
            SubAdminEntity subadmin = saa.checksubadmin(authRequest.getEmail(), authRequest.getPassword());

            if (subadmin != null) {
                String token = jwtTokenUtil.generateToken(subadmin.getEmail(), "ADMIN", subadmin.getEmail());

                JwtAuthenticationResponse response = new JwtAuthenticationResponse(
                        token,
                        subadmin.getName(),
                        subadmin.getEmail(),
                        "ADMIN",
                        "Login successful",
                        true
                );
                response.setEmail(subadmin.getEmail());

                return ResponseEntity.ok(response);
            }

            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new HashMap<String, String>() {{
                        put("success", "false");
                        put("message", "Invalid credentials");
                    }});
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new HashMap<String, String>() {{
                        put("success", "false");
                        put("message", "Login failed: " + e.getMessage());
                    }});
        }
    }

    /**
     * Get admin dashboard data
     */
    @GetMapping("/dashboard")
    public ResponseEntity<?> getDashboard() {
        try {
            Map<String, Object> response = new HashMap<>();

            int totalFarmers = (int) fs.countApprovedFarmer();
            int totalProducts = (int) sa.countProduct();
            int totalAgroagencies = (int) sa.countagroagency();

            response.put("success", true);
            response.put("totalFarmers", totalFarmers);
            response.put("totalProducts", totalProducts);
            response.put("totalAgroagencies", totalAgroagencies);

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new HashMap<String, String>() {{
                        put("success", "false");
                        put("message", "Error fetching dashboard: " + e.getMessage());
                    }});
        }
    }

    /**
     * Get all farmers
     */
    @GetMapping("/farmers")
    public ResponseEntity<?> getAllFarmers() {
        try {
            List<FarmerEntity> farmers = fs.showallfarmer();

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("farmers", farmers);

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new HashMap<String, String>() {{
                        put("success", "false");
                        put("message", "Error fetching farmers: " + e.getMessage());
                    }});
        }
    }

    /**
     * Get all products
     */
    @GetMapping("/products")
    public ResponseEntity<?> getAllProducts() {
        try {
            List<Product> products = sa.showallProduct();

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
     * Create or update blog
     */
    @PostMapping("/blog")
    public ResponseEntity<?> createBlog(@RequestBody Blog blog) {
        try {
            saa.addBlog(blog);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Blog created successfully");
            response.put("blogId", blog.getId());

            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new HashMap<String, String>() {{
                        put("success", "false");
                        put("message", "Blog creation failed: " + e.getMessage());
                    }});
        }
    }

    /**
     * Get all blogs
     */
    @GetMapping("/blogs")
    public ResponseEntity<?> getAllBlogs() {
        try {
            List<Blog> blogs = saa.showallBlog();

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("blogs", blogs);

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new HashMap<String, String>() {{
                        put("success", "false");
                        put("message", "Error fetching blogs: " + e.getMessage());
                    }});
        }
    }

    /**
     * Delete blog
     */
    @DeleteMapping("/blog/{id}")
    public ResponseEntity<?> deleteBlog(@PathVariable int id) {
        try {
            saa.deleteBlog(id);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Blog deleted successfully");

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new HashMap<String, String>() {{
                        put("success", "false");
                        put("message", "Blog deletion failed: " + e.getMessage());
                    }});
        }
    }

    /**
     * Get all trainings (farmer)
     */
    @GetMapping("/trainings/farmer")
    public ResponseEntity<?> getAllFarmerTrainings() {
        try {
            List<TrainingFarmer> trainings = fs.Displayfarmerreq();

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("trainings", trainings);

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new HashMap<String, String>() {{
                        put("success", "false");
                        put("message", "Error fetching trainings: " + e.getMessage());
                    }});
        }
    }

    /**
     * Get all trainings (student)
     */
    @GetMapping("/trainings/student")
    public ResponseEntity<?> getAllStudentTrainings() {
        try {
            List<TrainingStudent> trainings = fs.Displaystudentreq();

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("trainings", trainings);

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new HashMap<String, String>() {{
                        put("success", "false");
                        put("message", "Error fetching student trainings: " + e.getMessage());
                    }});
        }
    }

    /**
     * Get all enquiries
     */
    @GetMapping("/enquiries")
    public ResponseEntity<?> getAllEnquiries() {
        try {
            List<EnquiryEntity> enquiries = fs.DisplayEnqiry();

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("enquiries", enquiries);

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new HashMap<String, String>() {{
                        put("success", "false");
                        put("message", "Error fetching enquiries: " + e.getMessage());
                    }});
        }
    }

    /**
     * Get all agroagencies
     */
    @GetMapping("/agroagencies")
    public ResponseEntity<?> getAllAgroagencies() {
        try {
            List<AgroEntity> agroagencies = sa.showAgroFarmer();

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
     * Approve agroagency
     */
    @PutMapping("/agroagency/{id}/approve")
    public ResponseEntity<?> approveAgroagency(@PathVariable int id) {
        try {
            sa.approveAgro(id);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Agroagency approved successfully");

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new HashMap<String, String>() {{
                        put("success", "false");
                        put("message", "Approval failed: " + e.getMessage());
                    }});
        }
    }

    /**
     * Reject agroagency
     */
    @PutMapping("/agroagency/{id}/reject")
    public ResponseEntity<?> rejectAgroagency(@PathVariable int id) {
        try {
            sa.delete(id);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Agroagency rejected successfully");

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new HashMap<String, String>() {{
                        put("success", "false");
                        put("message", "Rejection failed: " + e.getMessage());
                    }});
        }
    }

    /**
     * Add subadmin
     */
    @PostMapping("/subadmin")
    public ResponseEntity<?> addSubadmin(@RequestBody SubAdminEntity subadmin) {
        try {
            subadmin.setPassword(passwordEncoder.encode(subadmin.getPassword()));
            saa.savaSubAdmin(subadmin);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Subadmin created successfully");
            response.put("subadminId", subadmin.getId());

            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new HashMap<String, String>() {{
                        put("success", "false");
                        put("message", "Subadmin creation failed: " + e.getMessage());
                    }});
        }
    }

    /**
     * Get all subadmins
     */
    @GetMapping("/subadmins")
    public ResponseEntity<?> getAllSubadmins() {
        try {
            List<SubAdminEntity> subadmins = saa.showAllSubAdmin();

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("subadmins", subadmins);

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new HashMap<String, String>() {{
                        put("success", "false");
                        put("message", "Error fetching subadmins: " + e.getMessage());
                    }});
        }
    }

    /**
     * Delete subadmin
     */
    @DeleteMapping("/subadmin/{id}")
    public ResponseEntity<?> deleteSubadmin(@PathVariable int id) {
        try {
            saa.deleteSubadmin(id);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Subadmin deleted successfully");

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new HashMap<String, String>() {{
                        put("success", "false");
                        put("message", "Subadmin deletion failed: " + e.getMessage());
                    }});
        }
    }

    /**
     * Get contact messages
     */
    @GetMapping("/contacts")
    public ResponseEntity<?> getContacts() {
        try {
            List<ContactEntity> contacts = fs.displayContactAdmin();

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("contacts", contacts);

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new HashMap<String, String>() {{
                        put("success", "false");
                        put("message", "Error fetching contacts: " + e.getMessage());
                    }});
        }
    }
}

