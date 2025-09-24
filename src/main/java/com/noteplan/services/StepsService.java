package com.noteplan.services;

import com.noteplan.domain.Steps;
import com.noteplan.repositories.StepsRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@ApplicationScoped
public class StepsService {
    
    @Inject
    StepsRepository stepsRepository;
    
    public Steps createStep(Steps step) {
        // Validação: maximumDate não pode ser no passado
        if (step.maximumDate() != null && step.maximumDate().isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Data máxima não pode ser no passado");
        }
        
        Steps stepToSave = new Steps(
            step.id() != null ? step.id() : UUID.randomUUID(),
            step.task(),
            step.description(),
            step.maximumDate() != null ? step.maximumDate() : LocalDate.now(),
            step.completed(),
            step.createdAt() != null ? step.createdAt() : LocalDateTime.now(),
            step.actionsId()
        );
        
        return stepsRepository.save(stepToSave);
    }
    
    public Steps getStepById(UUID id) {
        Steps step = stepsRepository.findById(id);
        if (step == null) {
            throw new IllegalArgumentException("Passo não encontrado com ID: " + id);
        }
        return step;
    }
    
    public List<Steps> getStepsByActionsId(UUID actionsId) {
        return stepsRepository.findByActionsId(actionsId);
    }
    
    public List<Steps> getAllSteps() {
        return stepsRepository.findAll();
    }
    
    public Steps updateStep(UUID id, Steps step) {
        Steps existingStep = getStepById(id);
        
        Steps updatedStep = new Steps(
            id,
            step.task() != null ? step.task() : existingStep.task(),
            step.description() != null ? step.description() : existingStep.description(),
            step.maximumDate() != null ? step.maximumDate() : existingStep.maximumDate(),
            step.completed(),
            existingStep.createdAt(), // createdAt não pode ser alterado
            existingStep.actionsId() // actionsId não pode ser alterado
        );
        
        return stepsRepository.update(updatedStep);
    }
    
    public void deleteStep(UUID id) {
        if (!stepsRepository.existsById(id)) {
            throw new IllegalArgumentException("Passo não encontrado com ID: " + id);
        }
        stepsRepository.deleteById(id);
    }
    
    public List<Steps> getStepsByCompleted(boolean completed) {
        return stepsRepository.findByCompleted(completed);
    }
    
    public List<Steps> getStepsByActionsIdAndCompleted(UUID actionsId, boolean completed) {
        return stepsRepository.findByActionsIdAndCompleted(actionsId, completed);
    }
    
    public Steps completeStep(UUID id) {
        Steps step = getStepById(id);
        Steps completedStep = new Steps(
            step.id(),
            step.task(),
            step.description(),
            step.maximumDate(),
            true,
            step.createdAt(),
            step.actionsId()
        );
        return stepsRepository.update(completedStep);
    }
    
    public List<Steps> getOverdueSteps() {
        return stepsRepository.findAll().stream()
            .filter(step -> !step.completed() && step.maximumDate().isBefore(LocalDate.now()))
            .toList();
    }
}
