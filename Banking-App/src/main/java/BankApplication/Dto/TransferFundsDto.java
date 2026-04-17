package BankApplication.Dto;

///  to transfer amount  from one account to another account

public record TransferFundsDto(Long fromAccountId,
                               Long toAccountId,
                               double amount) {
}
