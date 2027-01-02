package com.erp.finance;

import com.erp.shared.BaseEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

/**
 * House bank account (M-FIN-005). Reconciled against imported statements and used to build the
 * multi-bank cash position report.
 */
@Entity(name = "FinBankAccount")
@Table(name = "fin_bank_account")
public class FinBankAccount extends BaseEntity {

    @Column(name = "code", length = 30, nullable = false)
    public String code;

    @Column(name = "name", length = 120, nullable = false)
    public String name;

    @Column(name = "bank_name", length = 120)
    public String bankName;

    @Column(name = "account_number", length = 60)
    public String accountNumber;

    @Column(name = "iban", length = 40)
    public String iban;

    @Column(name = "swift", length = 20)
    public String swift;

    @Column(name = "currency", length = 3)
    public String currency;

    /**
     * Control account in the chart of accounts.
     */
    @Column(name = "gl_account_id")
    public Long glAccountId;

    @Column(name = "default_account")
    public Boolean defaultAccount;

    @Column(name = "enabled")
    public Boolean enabled;

    @Override
    public String displayLabel() {
        return code + " - " + name;
    }

}
