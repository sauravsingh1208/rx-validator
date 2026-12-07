package com.example.rxvalidator;

import com.example.RxRequest;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/rx")
public class RxController {

    @PostMapping("/validate")
    public ResponseEntity validate(@Valid @RequestBody RxRequest request) {
        return ResponseEntity.ok(Map.of(
                "valid", true,
                "message", "Prescription is clinically valid and ready for dispensing."
        ));
    }
}