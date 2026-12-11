
package com.example.eic_appeal.controller;

import com.example.eic_appeal.entity.Award;
import com.example.eic_appeal.projection.AwardCaseProjection;
import com.example.eic_appeal.service.AwardService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class AwardController {

    private final AwardService service;

    public AwardController(AwardService service) {
        this.service = service;
    }

    @GetMapping("/award")
    public List<Award> getAward() {
        return service.getAward();
    }

    @GetMapping("/awards/{awardIndex}")
    public ResponseEntity<AwardCaseProjection> getAwardWithCase(
            @PathVariable Integer awardIndex) {

        return service.getAwardWithCase(awardIndex)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/award-number")
    public ResponseEntity<AwardCaseProjection> getAwardByNumber(
            @RequestParam String awardNumber) {

        return service.getAwardByNumber(awardNumber)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

}
