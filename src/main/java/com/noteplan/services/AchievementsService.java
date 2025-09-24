package com.noteplan.services;

import com.noteplan.domain.Achievements;
import com.noteplan.repositories.AchievementsRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@ApplicationScoped
public class AchievementsService {
    
    @Inject
    AchievementsRepository achievementsRepository;
    
    public Achievements createAchievement(Achievements achievement) {
        // Validação: máximo 3 achievements não conquistados por usuário
        long unconqueredCount = achievementsRepository.countByUserId(achievement.userId());
        if (!achievement.conquered() && unconqueredCount >= 3) {
            throw new IllegalArgumentException("Usuário deve ter menos de 3 achievements não conquistados");
        }
        
        // Definir ID e data de criação se não fornecidos
        Achievements achievementToSave = new Achievements(
            achievement.id() != null ? achievement.id() : UUID.randomUUID(),
            achievement.title(),
            achievement.description(),
            achievement.conquered(),
            achievement.userId(),
            achievement.created() != null ? achievement.created() : LocalDateTime.now()
        );
        
        return achievementsRepository.save(achievementToSave);
    }
    
    public Achievements getAchievementById(UUID id) {
        Achievements achievement = achievementsRepository.findById(id);
        if (achievement == null) {
            throw new IllegalArgumentException("Achievement não encontrado com ID: " + id);
        }
        return achievement;
    }
    
    public List<Achievements> getAchievementsByUserId(UUID userId) {
        return achievementsRepository.findByUserId(userId);
    }
    
    public List<Achievements> getAllAchievements() {
        return achievementsRepository.findAll();
    }
    
    public Achievements updateAchievement(UUID id, Achievements achievement) {
        Achievements existingAchievement = getAchievementById(id);
        
        Achievements updatedAchievement = new Achievements(
            id,
            achievement.title() != null ? achievement.title() : existingAchievement.title(),
            achievement.description() != null ? achievement.description() : existingAchievement.description(),
            achievement.conquered(),
            existingAchievement.userId(), // userId não pode ser alterado
            existingAchievement.created() // created não pode ser alterado
        );
        
        return achievementsRepository.update(updatedAchievement);
    }
    
    public void deleteAchievement(UUID id) {
        if (!achievementsRepository.existsById(id)) {
            throw new IllegalArgumentException("Achievement não encontrado com ID: " + id);
        }
        achievementsRepository.deleteById(id);
    }
    
    public List<Achievements> getAchievementsByUserIdAndConquered(UUID userId, boolean conquered) {
        return achievementsRepository.findByUserIdAndConquered(userId, conquered);
    }
    
    public Achievements conquerAchievement(UUID id) {
        Achievements achievement = getAchievementById(id);
        Achievements conqueredAchievement = new Achievements(
            achievement.id(),
            achievement.title(),
            achievement.description(),
            true,
            achievement.userId(),
            achievement.created()
        );
        return achievementsRepository.update(conqueredAchievement);
    }
}
