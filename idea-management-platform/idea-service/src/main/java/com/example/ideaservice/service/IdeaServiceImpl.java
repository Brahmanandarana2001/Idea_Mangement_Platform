package com.example.ideaservice.service;

import com.example.ideaservice.dto.IdeaDTO;
import com.example.ideaservice.entity.Idea;
import com.example.ideaservice.exception.IdeaNotFoundException;
import com.example.ideaservice.repository.IdeaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class IdeaServiceImpl implements IdeaService {

    @Autowired
    private IdeaRepository ideaRepository;

    @Autowired
    private KafkaTemplate<String, IdeaDTO> kafkaTemplate;

    @Override
    public IdeaDTO createIdea(IdeaDTO ideaDTO) {
        Idea idea = new Idea();
        idea.setTitle(ideaDTO.getTitle());
        idea.setDescription(ideaDTO.getDescription());
        idea.setCreatedBy(ideaDTO.getCreatedBy());
        idea.setStatus("PENDING");
        Idea savedIdea = ideaRepository.save(idea);
        kafkaTemplate.send("idea-created", new IdeaDTO(savedIdea));
        return new IdeaDTO(savedIdea);
    }

    @Override
    public Page<IdeaDTO> getAllIdeas(Pageable pageable) {
        return ideaRepository.findAll(pageable).map(IdeaDTO::new);
    }

    @Override
    public IdeaDTO getIdeaById(Long id) {
        return ideaRepository.findById(id).map(IdeaDTO::new).orElseThrow(() -> new IdeaNotFoundException("Idea not found"));
    }

    @Override
    public IdeaDTO updateIdea(Long id, IdeaDTO ideaDTO) {
        Idea idea = ideaRepository.findById(id).orElseThrow(() -> new IdeaNotFoundException("Idea not found"));
        idea.setTitle(ideaDTO.getTitle());
        idea.setDescription(ideaDTO.getDescription());
        Idea updatedIdea = ideaRepository.save(idea);
        return new IdeaDTO(updatedIdea);
    }

    @Override
    public void deleteIdea(Long id) {
        ideaRepository.deleteById(id);
    }

    @Override
    public IdeaDTO updateIdeaStatus(Long id, String status) {
        Idea idea = ideaRepository.findById(id).orElseThrow(() -> new IdeaNotFoundException("Idea not found"));
        idea.setStatus(status);
        Idea updatedIdea = ideaRepository.save(idea);
        return new IdeaDTO(updatedIdea);
    }
}
