package BankApplication.Mapper;

import BankApplication.Dto.AccountDto;
import BankApplication.Entity.Account;

public class AccountMapper {
    /// accountDto to account conversion
    public static Account mapToAccount(AccountDto accountDto) {
        ///  this is for Dto
//        Account account = new Account(
//                accountDto.getId(),
//                accountDto.getAccountHolderName(),
//                accountDto.getBalance()
//        );
        ///  modifying with respect to record class
        Account account = new Account(
                accountDto.id(),
                accountDto.accountHolderName(),
               accountDto.balance()
        );
        return account;
    }
    ///  account to accountDto conversion
    public static AccountDto mapToAccountDto(Account account) {
        AccountDto accountDto = new AccountDto(
                account.getId(),
                account.getAccountHolderName(),
                account.getBalance()
        );
        return accountDto;
    }
}
