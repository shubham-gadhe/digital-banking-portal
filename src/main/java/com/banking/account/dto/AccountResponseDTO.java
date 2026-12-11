package com.banking.account.dto;

import com.banking.account.entity.AccountStatus;
import com.banking.account.entity.AccountType;

import java.math.BigDecimal;

//////////////////////////////////////////////////////////////////
//
//  Class Name          : AccountResponseDTO
//
//  Description         : Represents the response data of a bank
//                        account.
//
//                        It contains account details such as
//                        account ID, account number, account type,
//                        balance, status, and customer ID.
//
//  Author              : Shubham Somanath Gadhe
//
//  Date                : 17/09/2026
//
//////////////////////////////////////////////////////////////////

public class AccountResponseDTO
{
    // Stores the unique ID of the account
    private Long id;

    // Stores the account number
    private String accountNumber;

    // Stores the type of bank account
    private AccountType accountType;

    // Stores the current account balance
    private BigDecimal balance;

    // Stores the current status of the account
    private AccountStatus status;

    // Stores the ID of the customer who owns the account
    private Long customerId;

    //////////////////////////////////////////////////////////////////
    //
    //  Method Name         : AccountResponseDTO
    //
    //  Description         : Initializes the AccountResponseDTO
    //                        with the provided account details.
    //
    //  Author              : Shubham Somanath Gadhe
    //
    //  Date                : 17/09/2026
    //
    //////////////////////////////////////////////////////////////////

    public AccountResponseDTO(
                                  Long id,
                                  String accountNumber,
                                  AccountType accountType,
                                  BigDecimal balance,
                                  AccountStatus status,
                                  Long aLong
                             )
    {
        this.id = id;
        this.accountNumber = accountNumber;
        this.accountType = accountType;
        this.balance = balance;
        this.status = status;
        this.customerId = aLong;
    }

    //////////////////////////////////////////////////////////////////
    //
    //  Method Name         : getId
    //
    //  Description         : Retrieves the unique ID of the account.
    //
    //  Author              : Shubham Somanath Gadhe
    //
    //  Date                : 18/09/2026
    //
    //////////////////////////////////////////////////////////////////

    public Long getId()
    {
        return id;
    }

    //////////////////////////////////////////////////////////////////
    //
    //  Method Name         : setId
    //
    //  Description         : Sets the unique ID of the account.
    //
    //  Author              : Shubham Somanath Gadhe
    //
    //  Date                : 18/09/2026
    //
    //////////////////////////////////////////////////////////////////

    public void setId(Long id)
    {
        this.id = id;
    }

    //////////////////////////////////////////////////////////////////
    //
    //  Method Name         : getAccountNumber
    //
    //  Description         : Retrieves the account number.
    //
    //  Author              : Shubham Somanath Gadhe
    //
    //  Date                : 18/09/2026
    //
    //////////////////////////////////////////////////////////////////

    public String getAccountNumber()
    {
        return accountNumber;
    }

    //////////////////////////////////////////////////////////////////
    //
    //  Method Name         : setAccountNumber
    //
    //  Description         : Sets the account number.
    //
    //  Author              : Shubham Somanath Gadhe
    //
    //  Date                : 18/09/2026
    //
    //////////////////////////////////////////////////////////////////

    public void setAccountNumber(String accountNumber)
    {
        this.accountNumber = accountNumber;
    }

    //////////////////////////////////////////////////////////////////
    //
    //  Method Name         : getAccountType
    //
    //  Description         : Retrieves the type of bank account.
    //
    //  Author              : Shubham Somanath Gadhe
    //
    //  Date                : 18/09/2026
    //
    //////////////////////////////////////////////////////////////////

    public AccountType getAccountType()
    {
        return accountType;
    }

    //////////////////////////////////////////////////////////////////
    //
    //  Method Name         : setAccountType
    //
    //  Description         : Sets the type of bank account.
    //
    //  Author              : Shubham Somanath Gadhe
    //
    //  Date                : 18/09/2026
    //
    //////////////////////////////////////////////////////////////////

    public void setAccountType(AccountType accountType)
    {
        this.accountType = accountType;
    }

    //////////////////////////////////////////////////////////////////
    //
    //  Method Name         : getBalance
    //
    //  Description         : Retrieves the current account balance.
    //
    //  Author              : Shubham Somanath Gadhe
    //
    //  Date                : 18/09/2026
    //
    //////////////////////////////////////////////////////////////////

    public BigDecimal getBalance()
    {
        return balance;
    }

    //////////////////////////////////////////////////////////////////
    //
    //  Method Name         : setBalance
    //
    //  Description         : Sets the current account balance.
    //
    //  Author              : Shubham Somanath Gadhe
    //
    //  Date                : 18/09/2026
    //
    //////////////////////////////////////////////////////////////////

    public void setBalance(BigDecimal balance)
    {
        this.balance = balance;
    }

    //////////////////////////////////////////////////////////////////
    //
    //  Method Name         : getStatus
    //
    //  Description         : Retrieves the current status of
    //                        the account.
    //
    //  Author              : Shubham Somanath Gadhe
    //
    //  Date                : 19/09/2026
    //
    //////////////////////////////////////////////////////////////////

    public AccountStatus getStatus()
    {
        return status;
    }

    //////////////////////////////////////////////////////////////////
    //
    //  Method Name         : setStatus
    //
    //  Description         : Sets the current status of the account.
    //
    //  Author              : Shubham Somanath Gadhe
    //
    //  Date                : 19/09/2026
    //
    //////////////////////////////////////////////////////////////////

    public void setStatus(AccountStatus status)
    {
        this.status = status;
    }

    //////////////////////////////////////////////////////////////////
    //
    //  Method Name         : getCustomerId
    //
    //  Description         : Retrieves the ID of the customer
    //                        who owns the account.
    //
    //  Author              : Shubham Somanath Gadhe
    //
    //  Date                : 19/09/2026
    //
    //////////////////////////////////////////////////////////////////

    public Long getCustomerId()
    {
        return customerId;
    }

    //////////////////////////////////////////////////////////////////
    //
    //  Method Name         : setCustomerId
    //
    //  Description         : Sets the ID of the customer who
    //                        owns the account.
    //
    //  Author              : Shubham Somanath Gadhe
    //
    //  Date                : 19/09/2026
    //
    //////////////////////////////////////////////////////////////////

    public void setCustomerId(Long customerId)
    {
        this.customerId = customerId;
    }
}
