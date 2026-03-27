package com.cultiv;

import com.cultiv.Admin.Blog;
import com.cultiv.Admin.ServiceAdmin;
import com.cultiv.Agroagency.AgroEntity;
import com.cultiv.Agroagency.Product;
import com.cultiv.Agroagency.ServiceAgro;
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
@RequestMapping("/api/farm")
@CrossOrigin(origins = "*", maxAge = 3600)
public class FarmController {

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
     * Get home page data with products and blogs
     */
    @GetMapping("/home")
    public ResponseEntity<?> getHome() {
        try {
            Map<String, Object> response = new HashMap<>();
            List<Product> products = sa.showallpage();
            List<Blog> blogs = saa.showallBlog();

            response.put("success", true);
            response.put("products", products);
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
     * Register farmer
     */
    @PostMapping("/register")
    public ResponseEntity<?> registerFarmer(@RequestBody FarmerEntity farmer) {
        try {
            FarmerEntity existingFarmer = fs.checkemail(farmer.getEmail());

            if (existingFarmer != null) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body(new HashMap<String, String>() {{
                            put("success", "false");
                            put("message", "Email already registered");
                        }});
            }

            // Encode password
            farmer.setPassword(passwordEncoder.encode(farmer.getPassword()));
            fs.Register(farmer);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Farmer registered successfully");
            response.put("farmerId", farmer.getId());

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
     * Farmer login with JWT token
     */
    @PostMapping("/login")
    public ResponseEntity<?> loginFarmer(@RequestBody JwtAuthenticationRequest authRequest) {
        try {
            FarmerEntity farmer = fs.logindetails(authRequest.getEmail(), authRequest.getPassword());

            if (farmer == null) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body(new HashMap<String, String>() {{
                            put("success", "false");
                            put("message", "Invalid email or password");
                        }});
            }

            // Generate JWT token
            String token = jwtTokenUtil.generateToken(farmer.getEmail(), "FARMER", farmer.getEmail());

            JwtAuthenticationResponse response = new JwtAuthenticationResponse(
                    token,
                    farmer.getName(),
                    farmer.getEmail(),
                    "FARMER",
                    "Login successful",
                    true
            );
            response.setEmail(farmer.getEmail());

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
     * Get farmer profile
     */
    @GetMapping("/profile/{email}")
    public ResponseEntity<?> getFarmerProfile(@PathVariable String email) {
        try {
            List<FarmerEntity> farmers = fs.findfarmerbyemail(email);
            List<EnquiryEntity> enquiries = fs.findenqiryfarmer(email);
            List<SoilAnalysisEnitty> soilAnalysis = fs.findsoilfarmer(email);
            List<TrainingFarmer> trainings = fs.findfarmertraining(email);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("farmers", farmers);
            response.put("enquiries", enquiries);
            response.put("soilAnalysis", soilAnalysis);
            response.put("trainings", trainings);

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
     * Update farmer profile
     */
    @PutMapping("/profile/update")
    public ResponseEntity<?> updateFarmerProfile(@RequestBody FarmerEntity farmer) {
        try {
            fs.Register(farmer);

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
     * Submit farmer training
     */
    @PostMapping("/training/submit")
    public ResponseEntity<?> submitFarmerTraining(@RequestBody TrainingFarmer training) {
        try {
            fs.submittraining(training);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Training submitted successfully");
            response.put("trainingId", training.getId());

            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new HashMap<String, String>() {{
                        put("success", "false");
                        put("message", "Training submission failed: " + e.getMessage());
                    }});
        }
    }

    /**
     * Submit student training
     */
    @PostMapping("/training/student")
    public ResponseEntity<?> submitStudentTraining(@RequestBody TrainingStudent training) {
        try {
            fs.submitstudentrs(training);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Student training submitted successfully");
            response.put("trainingId", training.getId());

            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new HashMap<String, String>() {{
                        put("success", "false");
                        put("message", "Student training submission failed: " + e.getMessage());
                    }});
        }
    }

    /**
     * Search products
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
     * Submit enquiry
     */
    @PostMapping("/enquiry/submit")
    public ResponseEntity<?> submitEnquiry(@RequestBody EnquiryEntity enquiry) {
        try {
            fs.submitenquiry(enquiry);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Enquiry submitted successfully");
            response.put("enquiryId", enquiry.getId());

            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new HashMap<String, String>() {{
                        put("success", "false");
                        put("message", "Enquiry submission failed: " + e.getMessage());
                    }});
        }
    }

    /**
     * Submit contact details
     */
    @PostMapping("/contact/submit")
    public ResponseEntity<?> submitContact(@RequestBody ContactEntity contact) {
        try {
            fs.contactus(contact);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Contact details submitted successfully");

            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new HashMap<String, String>() {{
                        put("success", "false");
                        put("message", "Contact submission failed: " + e.getMessage());
                    }});
        }
    }

    /**
     * Submit soil analysis
     */
    @PostMapping("/soil/submit")
    public ResponseEntity<?> submitSoilAnalysis(@RequestBody SoilAnalysisEnitty soilAnalysis) {
        try {
            SoilAnalysisEnitty existing = fs.checksoildublicate(soilAnalysis.getSemail());

            if (existing != null) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body(new HashMap<String, String>() {{
                            put("success", "false");
                            put("message", "Soil analysis already submitted for this email");
                        }});
            }

            fs.soilsave(soilAnalysis);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Soil analysis submitted successfully");
            response.put("soilId", soilAnalysis.getId());

            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new HashMap<String, String>() {{
                        put("success", "false");
                        put("message", "Soil analysis submission failed: " + e.getMessage());
                    }});
        }
    }

    /**
     * Get all agroagencies
     */
    @GetMapping("/agroagencies")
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
     * Withdraw soil analysis request
     */
    @DeleteMapping("/soil/{id}")
    public ResponseEntity<?> withdrawSoilRequest(@PathVariable int id) {
        try {
            fs.withdrawrequest(id);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("message", "Soil analysis request withdrawn successfully");

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new HashMap<String, String>() {{
                        put("success", "false");
                        put("message", "Withdraw failed: " + e.getMessage());
                    }});
        }
    }

    /**
     * Get farmer training requests (for admin display)
     */
    @GetMapping("/trainings/farmer")
    public ResponseEntity<?> getFarmerTrainings() {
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
     * Get student training requests
     */
    @GetMapping("/trainings/student")
    public ResponseEntity<?> getStudentTrainings() {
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
     * Get soil analysis for email
     */
    @GetMapping("/soil/{email}")
    public ResponseEntity<?> getSoilAnalysis(@PathVariable String email) {
        try {
            List<SoilAnalysisEnitty> soilAnalyses = fs.findsoilfarmer(email);

            Map<String, Object> response = new HashMap<>();
            response.put("success", true);
            response.put("soilAnalyses", soilAnalyses);

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new HashMap<String, String>() {{
                        put("success", "false");
                        put("message", "Error fetching soil analysis: " + e.getMessage());
                    }});
        }
    }
}

