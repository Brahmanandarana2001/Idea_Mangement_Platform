package com.example.ideaservice.service;

import com.example.ideaservice.dto.IdeaDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface IdeaService {

    IdeaDTO createIdea(IdeaDTO ideaDTO);

    Page<IdeaDTO> getAllIdeas(Pageable pageable);

    IdeaDTO getIdeaById(Long id);

    IdeaDTO updateIdea(Long id, IdeaDTO ideaDTO);

    void deleteIdea(Long id);

    IdeaDTO updateIdeaStatus(Long id, String status);
}
