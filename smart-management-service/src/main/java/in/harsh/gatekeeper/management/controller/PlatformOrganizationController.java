package in.harsh.gatekeeper.management.controller;

import in.harsh.gatekeeper.management.dto.requestdto.OrganizationRequest;
import in.harsh.gatekeeper.management.dto.responsedto.OrganizationResponse;
import in.harsh.gatekeeper.management.service.OrganizationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/platform/organizations")
public class PlatformOrganizationController {

    private final OrganizationService organizationService;

    public PlatformOrganizationController(OrganizationService organizationService){
        this.organizationService = organizationService;
    }

    //CRUD Operations

    @PostMapping
    public ResponseEntity<OrganizationResponse> create(@Valid @RequestBody OrganizationRequest request){
        return ResponseEntity.status(HttpStatus.CREATED).body(organizationService.create(request);
    }

    @GetMapping
    public ResponseEntity<>
}
