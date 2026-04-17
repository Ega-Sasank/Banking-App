package BankApplication.Controller;

import BankApplication.Dto.AccountDto;
import BankApplication.Dto.TransactionDto;
import BankApplication.Dto.TransferFundsDto;
import BankApplication.Service.AccountService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private AccountService accountService;

    //@Autowired
    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    ///  Add Account REST API
    @PostMapping
    //http://localhost:8080/api/accounts
    public ResponseEntity<AccountDto> addAccount(@RequestBody AccountDto accountDto){
        return new ResponseEntity<>(accountService.createAccount(accountDto), HttpStatus.CREATED);
    }

    /// get account REST API
    @GetMapping("/{id}")
    public ResponseEntity<AccountDto> getAccountById(@PathVariable Long id){
        AccountDto accountDto=accountService.getAccountById(id);
        return new ResponseEntity<>(accountDto, HttpStatus.OK);
    }

    ///  Deposit REST API
    @PutMapping("/{id}/deposit")
    // map is used beacuse to convert json to reuestBody
    public ResponseEntity<AccountDto> depositAmount(@PathVariable Long id,@RequestBody Map<String,Double> request){

        //Double amount=request.get("amount");
        AccountDto accountDto=accountService.deposit(id, request.get("amount"));// it will take amount from json
        return new ResponseEntity<>(accountDto, HttpStatus.OK);
    }

    /// Withdraw REST API
    @PutMapping("/{id}/withdraw")
    public ResponseEntity<AccountDto> withdrawAmount(@PathVariable Long id,@RequestBody Map<String,Double> request){

        //Double amount=request.get("amount");
        AccountDto accountDto=accountService.withdraw(id, request.get("amount"));// it will take amount from json
        return new ResponseEntity<>(accountDto, HttpStatus.OK);
    }

    ///  get all accounts REST API
    @GetMapping
    public ResponseEntity<List<AccountDto>> getAllAccounts(){
        //List<AccountDto> accountDtos=accountService.getAllAccounts();
        return new ResponseEntity<>(accountService.getAllAccounts(), HttpStatus.OK);
    }

    ///  delete account REST API
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteAccount(@PathVariable Long id){
        accountService.deleteAccount(id);
        return new ResponseEntity<>("Account deleted", HttpStatus.OK);
    }

    ///  build transfer Fund REST API
    @PostMapping("/transfer")
    public ResponseEntity<String> transferFund(@RequestBody TransferFundsDto transferFundsDto){
        accountService.transferFunds(transferFundsDto);
        return  ResponseEntity.ok("Transfer Successful");
    }

    ///  build Transactions REST API
    @GetMapping("/{id}/transactions")
    public ResponseEntity<List<TransactionDto>> fetchAccountTransactions(@PathVariable("id") Long accountId){
        List<TransactionDto> transactions=accountService.getAccountTransactions(accountId);
        return new ResponseEntity<>(transactions, HttpStatus.OK);
    }
}
