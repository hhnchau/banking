package net.kingpes.presentation;

import net.kingpes.application.TransferUserCase;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@RestController
@RequestMapping("/transactions")
public class TransactionController {
    private final TransferUserCase userCase;

    public TransactionController(TransferUserCase userCase) {
        this.userCase = userCase;
    }

    @GetMapping("/test")
    public String test() {
        return "OK";
    }

    @PostMapping("/transfer")
    public String transfer(
            @RequestParam("fromId") Long fromId,
            @RequestParam("toId") Long toId,
            @RequestParam("amount") BigDecimal amount
            ){
        userCase.execute(fromId, toId, amount);
        return "OK";
    }
}
