package BankApplication.Service.Impl;

import BankApplication.Dto.AccountDto;
import BankApplication.Dto.TransactionDto;
import BankApplication.Dto.TransferFundsDto;
import BankApplication.Entity.Account;
import BankApplication.Entity.Transaction;
import BankApplication.Exception.AccountException;
import BankApplication.Mapper.AccountMapper;
import BankApplication.Repository.AccountRepository;
import BankApplication.Repository.TransactionRepository;
import BankApplication.Service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AccountServiceImpl implements AccountService {

    private AccountRepository accountRepository;
    private TransactionRepository transactionRepository;

    private static final String TRANSACTION_TYPE_DEPOSIT="DEPOSIT";

    //@Autowired
    public AccountServiceImpl(AccountRepository accountRepository,TransactionRepository transactionRepository) {
        this.accountRepository = accountRepository;
        this.transactionRepository = transactionRepository;
    }

    @Override
    /// create account method
    public AccountDto createAccount(AccountDto accountDto) {
        Account account = AccountMapper.mapToAccount(accountDto);
        Account savedAccount=accountRepository.save(account);
        return AccountMapper.mapToAccountDto(savedAccount);
    }

    @Override
    ///  to get account by id
    public AccountDto getAccountById(Long id) {
        Account account=accountRepository
                .findById(id)
                .orElseThrow(()->new AccountException("Account does not exist"));//custom exception created in Exception class
                //.orElseThrow(()->new RuntimeException("Account not found"));

        return AccountMapper.mapToAccountDto(account);
    }

    @Override
    ///  to deposit amount with the help of user
    public AccountDto deposit(Long id, double amount) {
        /// first find account by id
        Account account=accountRepository
                .findById(id)
                .orElseThrow(()->new AccountException("Account not found"));
        /// perform addition
        double total=account.getBalance()+amount;
        account.setBalance(total);
        /// save and return
        Account savedAccount=accountRepository.save(account);

        /// for transaction log
        Transaction transaction=new Transaction();
        transaction.setAccountId(account.getId());
        transaction.setAmount(amount);
        transaction.setTransactionType(TRANSACTION_TYPE_DEPOSIT);
        transaction.setTimestamp(LocalDateTime.now());

        transactionRepository.save(transaction);

        return AccountMapper.mapToAccountDto(savedAccount);
    }

    @Override
    ///  to withdraw amount from account
    public AccountDto withdraw(Long id, double amount) {
        /// first find account by id
        Account account=accountRepository
                .findById(id)
                .orElseThrow(()->new AccountException("Account not found"));
        /// perform withdraw
        if(account.getBalance()<amount){
            throw new RuntimeException("Insufficient balance");
        }
        double total=account.getBalance()-amount;
        account.setBalance(total);

        Account savedAccount=accountRepository.save(account);
        /// for transaction log
        Transaction transaction=new Transaction();
        transaction.setAccountId(account.getId());
        transaction.setAmount(amount);
        transaction.setTransactionType("WITHDRAW");
        transaction.setTimestamp(LocalDateTime.now());

        transactionRepository.save(transaction);

        return AccountMapper.mapToAccountDto(savedAccount);
    }

    @Override
    ///  to get all accounts details
    public List<AccountDto> getAllAccounts() {
        List<Account> accounts=accountRepository.findAll();
        return accounts.stream().map((account)-> AccountMapper.mapToAccountDto(account))
                .collect(Collectors.toList());

    }

    @Override
    ///  to delete account using id
    public void deleteAccount(Long id) {
        /// first find account by id
        Account account=accountRepository
                .findById(id)
                .orElseThrow(()->new AccountException("Account not found"));

        accountRepository.delete(account);

    }

    @Override
    ///  to transfer funds from one account to another account
    public void transferFunds(TransferFundsDto transferFundsDto) {

        // Retrieve the account from which we send the amount
        Account fromAccount=accountRepository
                .findById(transferFundsDto.fromAccountId())
                .orElseThrow(()->new AccountException("Account not found"));

        if(fromAccount.getBalance()<transferFundsDto.amount()){
            throw new RuntimeException("Insufficient balance");
        }

        //Retrieve the account to which we send the amount
        Account toAccount=accountRepository
                .findById(transferFundsDto.toAccountId())
                .orElseThrow(()->new AccountException("Account not found"));

        // Debit the from  fromAccount object
        fromAccount.setBalance(fromAccount.getBalance() - transferFundsDto.amount());

        // Credit the amount to toAccount object
        toAccount.setBalance(toAccount.getBalance()+transferFundsDto.amount());

        accountRepository.save(fromAccount);

        accountRepository.save(toAccount);

        /// for transaction log
        Transaction transaction=new Transaction();
        transaction.setAccountId(transferFundsDto.fromAccountId());
        transaction.setAmount(transferFundsDto.amount());
        transaction.setTransactionType("TRANSFER");
        transaction.setTimestamp(LocalDateTime.now());

        transactionRepository.save(transaction);

    }

    @Override
    ///  to retrieve all transactions done by particular id
    public List<TransactionDto> getAccountTransactions(Long accountId) {
        List<Transaction> transactions=transactionRepository.
                findByAccountIdOrderByTimestampDesc(accountId);

        return transactions.stream()
                .map((transaction )->convertEntityToDto(transaction))
                .collect(Collectors.toList());
    }
    /// converting entity to dto
    private TransactionDto convertEntityToDto(Transaction transaction){
        return new TransactionDto(
                transaction.getId(),
                transaction.getAccountId(),
                transaction.getAmount(),
                transaction.getTransactionType(),
                transaction.getTimestamp()
        );

    }


}
