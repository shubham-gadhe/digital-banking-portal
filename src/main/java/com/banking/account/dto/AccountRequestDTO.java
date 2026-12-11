package com.banking.account.dto;

import com.banking.account.entity.AccountType;
import jakarta.validation.constraints.NotNull;

//////////////////////////////////////////////////////////////////
//
//  Class Name          : AccountRequestDTO
//
//  Description         : Represents the request data required
//                        to create a bank account.
//
//                        It stores the account type selected
//                        by the customer and validates that
//                        the account type is not null.
//
//  Author              : Shubham Somanath Gadhe
//
//  Date                : 17/09/2026
//
//////////////////////////////////////////////////////////////////

public class AccountRequestDTO
{
    // Stores the type of bank account requested by the customer
    @NotNull(message = "Account type is required")
    private AccountType accountType;

    //////////////////////////////////////////////////////////////////
    //
    //  Method Name         : AccountRequestDTO
    //
    //  Description         : Initializes an empty AccountRequestDTO
    //                        object.
    //
    //  Author              : Shubham Somanath Gadhe
    //
    //  Date                : 18/09/2026
    //
    //////////////////////////////////////////////////////////////////

    public AccountRequestDTO()
    {

    }

    //////////////////////////////////////////////////////////////////
    //
    //  Method Name         : getAccountType
    //
    //  Description         : Retrieves the account type requested
    //                        by the customer.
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
    //  Description         : Sets the account type requested
    //                        by the customer.
    //
    //  Author              : Shubham Somanath Gadhe
    //
    //  Date                : 19/09/2026
    //
    //////////////////////////////////////////////////////////////////

    public void setAccountType(AccountType accountType)
    {
        this.accountType = accountType;
    }
}
