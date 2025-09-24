package com.noteplan.repositories;

import com.noteplan.domain.Achievements;
import java.util.List;
import java.util.UUID;

public interface AchievementsRepository {
    
    Achievements save(Achievements achievement);
    
    Achievements findById(UUID id);
    
    List<Achievements> findByUserId(UUID userId);
    
    List<Achievements> findAll();
    
    Achievements update(Achievements achievement);
    
    void deleteById(UUID id);
    
    boolean existsById(UUID id);
    
    long countByUserId(UUID userId);
    
    List<Achievements> findByUserIdAndConquered(UUID userId, boolean conquered);
}
