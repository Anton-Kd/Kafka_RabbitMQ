package ru.netology.loan_application.event;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import ru.netology.loan_application.model.CreditStatus;

import java.math.BigDecimal;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class CreditDecisionEvent {
    private Long applicationId;
    private Long id;
    private BigDecimal loanAmount;
    private Integer loanTerm;
    private BigDecimal userIncome;
    private BigDecimal creditLoan;
    private Integer rating;
    private CreditStatus status;

    public CreditDecisionEvent(Long applicationId) {
    }


    public boolean isApproved() {
        return true;
    }
}
