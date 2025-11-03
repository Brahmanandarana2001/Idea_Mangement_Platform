package com.example.ideaservice.controller;

import com.example.ideaservice.dto.IdeaDTO;
import com.example.ideaservice.service.IdeaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/ideas")
public class IdeaController {

    @Autowired
    private IdeaService ideaService;

    @PostMapping
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<IdeaDTO> createIdea(@RequestBody IdeaDTO ideaDTO, @RequestHeader("X-auth-user-id") String userId) {
        ideaDTO.setCreatedBy(userId);
        return ResponseEntity.ok(ideaService.createIdea(ideaDTO));
    }

    @GetMapping
    public ResponseEntity<Page<IdeaDTO>> getAllIdeas(Pageable pageable) {
        return ResponseEntity.ok(ideaService.getAllIdeas(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<IdeaDTO> getIdeaById(@PathVariable Long id) {
        return ResponseEntity.ok(ideaService.getIdeaById(id));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('USER') or hasRole('ADMIN')")
    public ResponseEntity<IdeaDTO> updateIdea(@PathVariable Long id, @RequestBody IdeaDTO ideaDTO) {
        return ResponseEntity.ok(ideaService.updateIdea(id, ideaDTO));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> deleteIdea(@PathVariable Long id) {
        ideaService.deleteIdea(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}/status/{status}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<IdeaDTO> updateIdeaStatus(@PathVariable Long id, @PathVariable String status) {
        return ResponseEntity.ok(ideaService.updateIdeaStatus(id, status));
    }
}
