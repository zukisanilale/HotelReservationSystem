package za.co.shinysneakers.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import za.co.shinysneakers.domain.User;
import za.co.shinysneakers.dto.RegisterDTO;
import za.co.shinysneakers.dto.UserProfileDTO;
import za.co.shinysneakers.security.JwtUtil;
import za.co.shinysneakers.services.IUserService;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:3000")
public class UserController {

    private final IUserService userService;
    private final JwtUtil jwtUtil;

    @Autowired
    public UserController(IUserService userService, JwtUtil jwtUtil) {
        this.userService = userService;
        this.jwtUtil = jwtUtil;
    }

    // ================= CREATE USER =================
    @PostMapping("/register")
    public ResponseEntity<UserProfileDTO> create(@RequestBody RegisterDTO dto) {

        User newUser = new User.Builder()
                .setFirstName(dto.getFirstName())
                .setLastName(dto.getLastName())
                .setEmail(dto.getEmail())
                .setPassword(dto.getPassword()) // Encrypt later
                .setRole(User.Role.USER)
                .build();

        User created = userService.create(newUser);

        return ResponseEntity.ok(toDTO(created));
    }


    // ================= LOGIN =================
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> request) {

        String email = request.get("email");
        String password = request.get("password");

        Optional<User> userOpt = userService.findByEmail(email);

        if (userOpt.isEmpty()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("User not found");
        }

        User user = userOpt.get();

        // ⚠ Plain text password check (replace with BCrypt later)
        if (!user.getPassword().equals(password)) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Invalid credentials");
        }

        String token = jwtUtil.generateToken(
                user.getFirstName(),      // username in token
                user.getRole().name(), // enum -> string
                user.getUserId(),
                user.getEmail()
        );

        return ResponseEntity.ok(Map.of(
                "token", token,
                "user", toDTO(user)
        ));
    }

    // ================= READ =================
    @GetMapping("/{id}")
    public ResponseEntity<UserProfileDTO> read(@PathVariable Long id) {
        User user = userService.read(id);
        if (user == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(toDTO(user));
    }

    // ================= UPDATE =================
    @PutMapping("/update/{id}")
    public ResponseEntity<UserProfileDTO> update(
            @PathVariable Long id,
            @RequestBody UserProfileDTO dto
    ) {

        User existing = userService.read(id);
        if (existing == null) {
            return ResponseEntity.notFound().build();
        }

        User updatedUser = new User.Builder()
                .copy(existing)
                .setFirstName(dto.getFirstName())
                .setLastName(dto.getLastName())
                .setPhoneNumber(dto.getPhoneNumber())
                .setGender(dto.getGender())
                .build();

        User saved = userService.update(updatedUser);

        return ResponseEntity.ok(toDTO(saved));
    }

    // ================= DELETE =================
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (userService.delete(id)) return ResponseEntity.noContent().build();
        return ResponseEntity.notFound().build();
    }

    // ================= GET ALL =================
    @GetMapping("/all")
    public ResponseEntity<List<UserProfileDTO>> getAll() {
        List<UserProfileDTO> users = userService.getAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());

        return ResponseEntity.ok(users);
    }

    @PutMapping("/deactivate/{id}")
    public ResponseEntity<Void> deactivate(@PathVariable Long id) {
        userService.deactivate(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/reactivate/{id}")
    public ResponseEntity<Void> reactivate(@PathVariable Long id) {
        userService.reactivate(id);
        return ResponseEntity.noContent().build();
    }


    // ================= DTO MAPPER =================
    private UserProfileDTO toDTO(User user) {
        return new UserProfileDTO(
                user.getUserId(),
                user.getEmail(),
                user.getFirstName(),
                user.getLastName(),
                user.getPhoneNumber(),
                user.getGender(),
                user.getRole().name()
        );
    }
}
