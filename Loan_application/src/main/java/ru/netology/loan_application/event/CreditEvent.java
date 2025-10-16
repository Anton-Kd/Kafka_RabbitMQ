package ru.netology.loan_application.event;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.netology.loan_application.entity.Credit;
import ru.netology.loan_application.model.CreditStatus;

import java.math.BigDecimal;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class CreditEvent {

    private Long id;
    private Long applicationId;
    private BigDecimal loanAmount;
    private Integer loanTerm;
    private BigDecimal userIncome;
    private BigDecimal creditLoan;
    private Integer rating;
    private CreditStatus status;

    public CreditEvent(Long id, BigDecimal loanAmount, Integer loanTerm, BigDecimal userIncome, BigDecimal creditLoan, Integer rating) {
    this.applicationId = id;
    this.loanAmount = loanAmount;
    this.loanTerm = loanTerm;
    this.userIncome = userIncome;
    this.creditLoan = creditLoan;
    this.rating = rating;
    }


}
