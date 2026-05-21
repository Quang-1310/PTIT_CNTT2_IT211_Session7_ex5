package ra.edu.ptit_cntt2_it211_session7_ex5.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ra.edu.ptit_cntt2_it211_session7_ex5.service.TransactionService;

@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;

    @PostMapping
    public ResponseEntity<String> performTransaction(@RequestParam String walletAddress,
                                                     @RequestParam double amount) {
        return new ResponseEntity<>(
                transactionService.performTransaction(walletAddress, amount),
                HttpStatus.OK
        );
    }
}
