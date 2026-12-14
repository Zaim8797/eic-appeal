
package com.example.eic_appeal.controller;

import com.example.eic_appeal.entity.HighCourtAppeal;
import com.example.eic_appeal.entity.TempHighCourtAppeal;
import com.example.eic_appeal.service.TempHighCourtAppealService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/temp-appeals")
public class TempHighCourtAppealController {

    private final TempHighCourtAppealService service;

    public TempHighCourtAppealController(
            TempHighCourtAppealService service) {
        this.service = service;
    }

    @PostMapping
    public TempHighCourtAppeal receiveAppeal(
            @RequestBody TempHighCourtAppeal appeal) {
        return service.receiveAppeal(appeal);
    }

    @GetMapping
    public List<TempHighCourtAppeal> getAllAppeals() {
        return service.getAllAppeals();
    }

    @PostMapping("/{id}/approve")
    public ResponseEntity<HighCourtAppeal> approveAppeal(
            @PathVariable Integer id) {

        HighCourtAppeal approved =
                service.approveAppeal(id);

        return ResponseEntity.ok(approved);
    }

    @PutMapping("/{id}/reject")
    public ResponseEntity<TempHighCourtAppeal> rejectAppeal(
            @PathVariable Integer id) {

        TempHighCourtAppeal rejected =
                service.rejectAppeal(id);

        return ResponseEntity.ok(rejected);
    }

}
