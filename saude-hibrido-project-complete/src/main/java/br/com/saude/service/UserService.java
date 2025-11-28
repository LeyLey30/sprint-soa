package br.com.saude.service;

import br.com.saude.model.User;
import br.com.saude.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@Transactional
public class UserService {
    private final UserRepository repo;
    public UserService(UserRepository repo) { this.repo = repo; }

    public User create(User u) { return repo.save(u); }
    public Optional<User> findById(Long id) { return repo.findById(id); }
    public Optional<User> findByEmail(String email) { return repo.findByEmail(email); }
    public Page<User> list(Pageable pageable) { return repo.findAll(pageable); }
    public Optional<User> update(Long id, User u) {
        return repo.findById(id).map(ex -> {
            ex.setName(u.getName());
            ex.setEmail(u.getEmail());
            return repo.save(ex);
        });
    }
    public void delete(Long id) { repo.deleteById(id); }
}
