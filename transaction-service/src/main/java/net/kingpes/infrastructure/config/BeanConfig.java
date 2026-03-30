package net.kingpes.infrastructure.config;

import net.kingpes.application.TransferUserCase;
import net.kingpes.domain.repository.TransactionRepository;
import net.kingpes.infrastructure.client.AccountClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfig {
    @Bean
    public TransferUserCase transferUserCase(AccountClient accountClient, TransactionRepository transactionRepo){
        return new TransferUserCase(accountClient, transactionRepo);
    }
}
