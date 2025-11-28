package br.com.saude.repository;

import br.com.saude.model.Habit;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface HabitRepository extends JpaRepository<Habit, Long> {
    List<Habit> findByOwnerId(Long ownerId);
}
