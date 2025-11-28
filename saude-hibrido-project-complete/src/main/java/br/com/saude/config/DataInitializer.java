package br.com.saude.config;

import br.com.saude.model.Habit;
import br.com.saude.model.User;
import br.com.saude.repository.HabitRepository;
import br.com.saude.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner loadSample(UserRepository userRepo, HabitRepository habitRepo) {
        return args -> {
            if (userRepo.count() == 0) {
                User u1 = userRepo.save(new User("Alice Silva", "alice@example.com"));
                User u2 = userRepo.save(new User("Bruno Costa", "bruno@example.com"));

                habitRepo.save(createHabit("Meditar 10 minutos", "Antes de começar o trabalho", u1));
                habitRepo.save(createHabit("Pausas ativas", "Pausar 5 minutos a cada 50 minutos", u1));
                habitRepo.save(createHabit("Caminhar 20 minutos", "Ao final do expediente", u2));
            }
        };
    }

    private Habit createHabit(String title, String desc, User owner) {
        Habit h = new Habit();
        h.setTitle(title);
        h.setDescription(desc);
        h.setOwner(owner);
        h.setActive(true);
        return h;
    }
}
