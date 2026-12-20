package com.lifelink.lifelink.controller;

import com.lifelink.lifelink.entity.*;
import com.lifelink.lifelink.repository.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import org.springframework.http.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api")
public class ApiController {
 private final UserRepository users; private final BloodInventoryRepository inventory;
 private final BloodRequestRepository requests; private final DonationCampRepository camps;
 private final PasswordEncoder encoder;
 public ApiController(UserRepository u, BloodInventoryRepository i, BloodRequestRepository r,
                      DonationCampRepository c, PasswordEncoder e) {
  users=u; inventory=i; requests=r; camps=c; encoder=e;
 }

 record AuthInput(@NotBlank String name, @Email @NotBlank String email,
                  @NotBlank @Size(min=8) String password, @NotBlank String role,
                  String phone, String bloodGroup, String city) {}
 record LoginInput(@Email @NotBlank String email,@NotBlank String password) {}
 record AuthOutput(Long id,String name,String email,String role,String message) {}
 record RequestInput(@NotBlank String hospitalName,String contactName,String phone,
                     @NotBlank String bloodGroup,@Min(1) int units,String urgency,
                     String city) {}
 record InventoryInput(@NotBlank String bloodGroup,@Min(0) int units,@Min(0) int lowStockLevel) {}
 record CampInput(@NotBlank String title,String venue,String city,String campDate,String organizer) {}

 @PostMapping("/auth/register")
 public ResponseEntity<?> register(@Valid @RequestBody AuthInput in) {
  String role=in.role().toUpperCase(Locale.ROOT);
  if (!Set.of("DONOR","HOSPITAL").contains(role)) return ResponseEntity.badRequest().body(Map.of("message","Choose Donor or Hospital portal to register."));
  if(users.existsByEmail(in.email().toLowerCase(Locale.ROOT))) return ResponseEntity.status(409).body(Map.of("message","This email is already registered. Please log in."));
  User u=new User(); u.setName(in.name().trim()); u.setEmail(in.email().toLowerCase(Locale.ROOT));
  u.setPassword(encoder.encode(in.password())); u.setRole(role); u.setPhone(in.phone());
  u.setBloodGroup(in.bloodGroup()); u.setCity(in.city()); users.save(u);
  return ResponseEntity.status(201).body(new AuthOutput(u.getId(),u.getName(),u.getEmail(),u.getRole(),"Registration successful."));
 }
 @PostMapping("/auth/login")
 public ResponseEntity<?> login(@Valid @RequestBody LoginInput in) {
  Optional<User> found=users.findByEmail(in.email().toLowerCase(Locale.ROOT));
  if(found.isEmpty() || !encoder.matches(in.password(),found.get().getPassword()))
   return ResponseEntity.status(401).body(Map.of("message","Invalid email or password."));
  User u=found.get(); return ResponseEntity.ok(new AuthOutput(u.getId(),u.getName(),u.getEmail(),u.getRole(),"Login successful."));
 }
 @GetMapping("/dashboard")
 public Map<String,Object> dashboard() {
  long donorCount=users.findByRole("DONOR").size(), hospitalCount=users.findByRole("HOSPITAL").size();
  int totalUnits=inventory.findAll().stream().mapToInt(BloodInventory::getUnits).sum();
  long pending=requests.findAll().stream().filter(r->"PENDING".equals(r.getStatus())).count();
  return Map.of("donors",donorCount,"hospitals",hospitalCount,"totalUnits",totalUnits,
                "requests",requests.count(),"pendingRequests",pending,"camps",camps.count());
 }
 @GetMapping("/donors")
 public List<Map<String,Object>> donors() {
  return users.findByRole("DONOR").stream().map(u -> {
   Map<String,Object> m=new LinkedHashMap<>(); m.put("id",u.getId());m.put("name",u.getName());
   m.put("email",u.getEmail());m.put("phone",u.getPhone());m.put("bloodGroup",u.getBloodGroup());m.put("city",u.getCity());return m;
  }).toList();
 }
 @GetMapping("/inventory") public List<BloodInventory> getInventory(){return inventory.findAll();}
 @PutMapping("/inventory/{id}")
 public ResponseEntity<?> updateInventory(@PathVariable Long id,@Valid @RequestBody InventoryInput in) {
  return inventory.findById(id).map(item->{item.setBloodGroup(in.bloodGroup());item.setUnits(in.units());item.setLowStockLevel(in.lowStockLevel());return ResponseEntity.ok(inventory.save(item));})
   .orElseGet(()->ResponseEntity.notFound().build());
 }
 @PostMapping("/requests")
 public ResponseEntity<?> createRequest(@Valid @RequestBody RequestInput in) {
  BloodRequest r=new BloodRequest();r.setHospitalName(in.hospitalName());r.setContactName(in.contactName());
  r.setPhone(in.phone());r.setBloodGroup(in.bloodGroup());r.setUnits(in.units());
  r.setUrgency(in.urgency()==null?"NORMAL":in.urgency().toUpperCase(Locale.ROOT));r.setCity(in.city());
  return ResponseEntity.status(201).body(requests.save(r));
 }
 @GetMapping("/requests") public List<BloodRequest> getRequests(){return requests.findAll();}
 @PatchMapping("/requests/{id}/status")
 public ResponseEntity<?> updateRequest(@PathVariable Long id,@RequestBody Map<String,String> body) {
  Optional<BloodRequest> found=requests.findById(id); if(found.isEmpty())return ResponseEntity.notFound().build();
  String status=body.getOrDefault("status","PENDING").toUpperCase(Locale.ROOT);
  if(!Set.of("PENDING","APPROVED","FULFILLED","REJECTED").contains(status))return ResponseEntity.badRequest().body(Map.of("message","Invalid status."));
  BloodRequest r=found.get();r.setStatus(status);return ResponseEntity.ok(requests.save(r));
 }
 @GetMapping("/camps") public List<DonationCamp> getCamps(){return camps.findAll();}
 @PostMapping("/camps") public ResponseEntity<?> addCamp(@Valid @RequestBody CampInput in) {
  DonationCamp c=new DonationCamp();c.setTitle(in.title());c.setVenue(in.venue());c.setCity(in.city());c.setCampDate(in.campDate());c.setOrganizer(in.organizer());
  return ResponseEntity.status(201).body(camps.save(c));
 }
}
