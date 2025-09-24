-- ================================
-- Users
-- ================================
CREATE TABLE Users (
                         id UUID PRIMARY KEY,
                         name VARCHAR(100) NOT NULL,
                         email VARCHAR(150) UNIQUE NOT NULL,
                         password TEXT NOT NULL,
                         created TIMESTAMP DEFAULT NOW()
);

-- ================================
-- Achievements
-- ================================
CREATE TABLE Achievements (
                       id UUID PRIMARY KEY,
                       title VARCHAR(150) NOT NULL,
                       description TEXT,
                       conquered boolean,
                       user_id UUID NOT NULL REFERENCES User(id) ON DELETE CASCADE,
                       created TIMESTAMP DEFAULT NOW()
);

-- Unique achievements per user
CREATE UNIQUE INDEX achievements_per_user_index
    ON Achievements(usuario_id, titulo);

-- Trigger to limit achievements per user
CREATE FUNCTION limit_achievements() RETURNS TRIGGER AS $$
BEGIN
  IF (SELECT COUNT(*) FROM Achievements WHERE user_id = NEW.user_id and conquered = false) >= 3 THEN
    RAISE EXCEPTION 'User must have less than 3 achievements to be conquered';
  END IF;
  RETURN NEW;
END;
$$ LANGUAGE plpgsql;
CREATE TRIGGER trg_limit_achievments
BEFORE INSERT ON Achievements
FOR EACH ROW EXECUTE FUNCTION limit_achievements();


-- ================================
-- Actions
-- ================================
CREATE TABLE Actions (
                      id UUID PRIMARY KEY,
                      name VARCHAR(100) NOT NULL,
                      importance TEXT,
                      completed BOOLEAN DEFAULT FALSE,
                      start_date TIMESTAMP DEFAULT NOW(),
                      completion_date TIMESTAMP,
                      achievement_id UUID NOT NULL REFERENCES Achievements(id) ON DELETE CASCADE,
);

ALTER TABLE Actions
    ADD CONSTRAINT chk_completed_date
        CHECK (
            (completed = TRUE AND completion_date IS NOT NULL)
                OR (completed = FALSE AND completion_date IS NULL)
            );

-- ================================
-- Steps
-- ================================
CREATE TABLE Steps (
                               id SERIAL PRIMARY KEY,
                               actions_id UUID REFERENCES Actions(id) ON DELETE SET NULL,
                               task VARCHAR(100) NOT NULL,
                               description TEXT,
                               maximum_date DATE NOT NULL DEFAULT CURRENT_DATE,
                               completed BOOLEAN DEFAULT FALSE,
                               created_at TIMESTAMP DEFAULT NOW()
);
