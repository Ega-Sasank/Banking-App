package BankApplication.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;

//@Data
//@AllArgsConstructor
//public class AccountDto {
//
//    private Long id;
//    private String accountHolderName;
//    private double balance;
//}
/// Using RECORD Class as Dto class
// better compared to dtp
public record AccountDto(Long id,
                         String accountHolderName,
                         double balance) {
}