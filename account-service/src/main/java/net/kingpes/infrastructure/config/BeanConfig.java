package net.kingpes.infrastructure.config;

import net.kingpes.application.CreateAccountUseCase;
import net.kingpes.domain.repository.AccountRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfig {

    @Bean
    public CreateAccountUseCase createAccountUseCase(AccountRepository repo){
        return new CreateAccountUseCase(repo);
    }
}
