package BankApplication.Service;

import BankApplication.Dto.AccountDto;
import BankApplication.Dto.TransactionDto;
import BankApplication.Dto.TransferFundsDto;
import BankApplication.Entity.Account;

import java.util.List;

public interface AccountService {

    AccountDto createAccount(AccountDto accountDto);
    AccountDto getAccountById(Long id);
    AccountDto deposit(Long id,double amount);
    AccountDto withdraw(Long id,double amount);

    List<AccountDto> getAllAccounts();
    void deleteAccount(Long id);

    void transferFunds(TransferFundsDto transferFundsDto);

    ///  for transactions log info
    List<TransactionDto> getAccountTransactions(Long accountId);
}
