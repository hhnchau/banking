import net.kingpes.application.CreateAccountUseCase;
import net.kingpes.domain.model.Account;
import net.kingpes.domain.repository.AccountRepository;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class CreateAccountUseCaseTest {
    static class FakeRepository implements AccountRepository {

        private Account stored;

        @Override
        public Account save(Account account) {
            stored = new Account(1L, account.getUserId(), account.getBalance());
            return stored;
        }

        @Override
        public Account findById(Long id) {
            return stored;
        }

        @Override
        public Account findByUserId(String userId) {
            return null;
        }
    }

    @Test
    void should_create_account_successfully() {
        AccountRepository repo = new FakeRepository();
        CreateAccountUseCase useCase = new CreateAccountUseCase(repo);

        Account account = useCase.execute("user1");

        assertNotNull(account);
        assertEquals("user1", account.getUserId());
        assertEquals(0, account.getBalance().intValue());
    }

    @Test
    void should_fail_when_userId_null() {
        AccountRepository repo = new FakeRepository();
        CreateAccountUseCase useCase = new CreateAccountUseCase(repo);

        assertThrows(IllegalAccessException.class, () -> {
            useCase.execute(null);
        });
    }

    @Test
    void should_create_account_with_zero_balance() {
        AccountRepository repo = new FakeRepository();
        CreateAccountUseCase useCase = new CreateAccountUseCase(repo);

        Account account = useCase.execute("user1");

        assertEquals(0, account.getBalance().intValue());
    }
}
