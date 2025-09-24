package com.noteplan.services;

import com.noteplan.domain.Actions;
import com.noteplan.repositories.ActionsRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@ApplicationScoped
public class ActionsService {
    
    @Inject
    ActionsRepository actionsRepository;
    
    public Actions createAction(Actions action) {

        //TODO: Mover validações para o proprio domínio (a classe de domínio deve saber se validar)
        if (action.completed() && action.completionDate() == null) {
            throw new IllegalArgumentException("Data de conclusão é obrigatória quando a ação está completa");
        }
        
    
        if (!action.completed() && action.completionDate() != null) {
            throw new IllegalArgumentException("Data de conclusão deve ser null quando a ação não está completa");
        }
        
        //TODO: Criar classe orm para criar a ação e mapear os dados para o repositorio
        Actions actionToSave = new Actions(
            action.id() != null ? action.id() : UUID.randomUUID(),
            action.name(),
            action.importance(),
            action.completed(),
            action.startDate() != null ? action.startDate() : LocalDateTime.now(),
            action.completionDate(),
            action.achievementId()
        );
        
        return actionsRepository.save(actionToSave);
    }
    
    public Actions getActionById(UUID id) {
        Actions action = actionsRepository.findById(id);
        if (action == null) {
            throw new IllegalArgumentException("Ação não encontrada com ID: " + id);
        }
        return action;
    }
    
    public List<Actions> getActionsByAchievementId(UUID achievementId) {
        return actionsRepository.findByAchievementId(achievementId);
    }
    
    public List<Actions> getAllActions() {
        return actionsRepository.findAll();
    }
    
    public Actions updateAction(UUID id, Actions action) {
        // TODO: Criar diferentes DTOs para opções de requisicões 
        Actions existingAction = getActionById(id);
        
        Actions updatedAction = new Actions(
            id,
            action.name() != null ? action.name() : existingAction.name(),
            action.importance() != null ? action.importance() : existingAction.importance(),
            action.completed(),
            existingAction.startDate(), // startDate não pode ser alterado
            action.completionDate(),
            existingAction.achievementId() // achievementId não pode ser alterado
        );
        
        return actionsRepository.update(updatedAction);
    }
    
    public void deleteAction(UUID id) {
        if (!actionsRepository.existsById(id)) {
            throw new IllegalArgumentException("Ação não encontrada com ID: " + id);
        }
        actionsRepository.deleteById(id);
    }
    
    public List<Actions> getActionsByCompleted(boolean completed) {
        return actionsRepository.findByCompleted(completed);
    }
    
    public List<Actions> getActionsByAchievementIdAndCompleted(UUID achievementId, boolean completed) {
        return actionsRepository.findByAchievementIdAndCompleted(achievementId, completed);
    }
    
    public Actions completeAction(UUID id) {
        Actions action = getActionById(id);
        //TODO: Criar método dentro da classe de domínio para completar a ação
        Actions completedAction = new Actions(
            action.id(),
            action.name(),
            action.importance(),
            true,
            action.startDate(),
            LocalDateTime.now(),
            action.achievementId()
        );
        return actionsRepository.update(completedAction);
    }
}
