package br.com.saude.service;

import br.com.saude.model.Habit;
import br.com.saude.repository.HabitRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class HabitService {
    private final HabitRepository repo;
    public HabitService(HabitRepository repo) { this.repo = repo; }

    public Habit create(Habit h) { return repo.save(h); }
    public Optional<Habit> find(Long id) { return repo.findById(id); }
    public List<Habit> findByOwner(Long ownerId) { return repo.findByOwnerId(ownerId); }
    public void delete(Long id) { repo.deleteById(id); }
}
