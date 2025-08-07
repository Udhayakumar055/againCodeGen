package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.Account;
import com.bsit.codegeneration.mapper.AccountMapper;
import com.bsit.codegeneration.record.Transaction;
import com.bsit.codegeneration.mapper.AccountWithTransactionsMapper;

@RegisterRowMapper(AccountMapper.class)
public interface AccountDao {

    @SqlQuery("SELECT * FROM account")
    public List<Account> findAll();

    @SqlQuery("SELECT * FROM account WHERE id = :id")
    public Optional<Account> findById(@Bind("id") String id);

    @SqlUpdate("INSERT INTO account (id, authorities, balance, password, username, id, account_holder_name, balance) VALUES (:id, :authorities, :balance, :password, :username, :id, :account_holder_name, :balance)")
    @GetGeneratedKeys()
    public String insert(@BindBean() Account entity);

    @SqlUpdate("UPDATE account SET id = :id, authorities = :authorities, balance = :balance, password = :password, username = :username, id = :id, account_holder_name = :account_holder_name, balance = :balance WHERE id = :id")
    public int update(@BindBean() Account entity);

    @SqlUpdate("DELETE FROM account WHERE id = :id")
    public int delete(@Bind("id") String id);

    @SqlQuery("SELECT t.* FROM transaction t LEFT JOIN account a ON t.account_id = a.id WHERE t.id = :id")
    @RegisterRowMapper(AccountWithTransactionsMapper.class)
    public List<Transaction> findTransactions(@Bind("id") String id);
}
