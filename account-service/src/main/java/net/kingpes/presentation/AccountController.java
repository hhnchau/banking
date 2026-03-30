package net.kingpes.presentation;

import net.kingpes.application.CreateAccountUseCase;
import net.kingpes.application.CreditAccountUseCase;
import net.kingpes.application.DebitAccountUseCase;
import net.kingpes.domain.model.Account;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/accounts")
public class AccountController {
    private final CreateAccountUseCase createUseCase;
    private final DebitAccountUseCase debitUseCase;
    private final CreditAccountUseCase creditUseCase;

    public AccountController(CreateAccountUseCase createUseCase, DebitAccountUseCase debitUseCase, CreditAccountUseCase creditUseCase) {
        this.createUseCase = createUseCase;
        this.debitUseCase = debitUseCase;
        this.creditUseCase = creditUseCase;
    }

    @GetMapping("/test")
    public String test() {
        return "OK";
    }

    @PostMapping("/create")
    public Account create(@RequestParam ("userId") String userId){
        return createUseCase.execute(userId);
    }

    @PostMapping("/{id}/debit")
    public void debit(@PathVariable Long id,
                      @RequestParam("amount") BigDecimal amount) {
        debitUseCase.execute(id, amount);
    }

    @PostMapping("/{id}/credit")
    public void credit(@PathVariable Long id,
                       @RequestParam("amount") BigDecimal amount) {
        creditUseCase.execute(id, amount);
    }
}
