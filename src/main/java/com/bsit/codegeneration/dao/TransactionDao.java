package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.Transaction;
import com.bsit.codegeneration.mapper.TransactionMapper;
import com.bsit.codegeneration.record.Account;
import com.bsit.codegeneration.mapper.TransactionWithAccountMapper;

@RegisterRowMapper(TransactionMapper.class)
public interface TransactionDao {

    @SqlQuery("SELECT * FROM transaction")
    public List<Transaction> findAll();

    @SqlQuery("SELECT * FROM transaction WHERE id = :id")
    public Optional<Transaction> findById(@Bind("id") String id);

    @SqlUpdate("INSERT INTO transaction (id, amount, timestamp, type, account_id) VALUES (:id, :amount, :timestamp, :type, :account_id)")
    @GetGeneratedKeys()
    public String insert(@BindBean() Transaction entity);

    @SqlUpdate("UPDATE transaction SET id = :id, amount = :amount, timestamp = :timestamp, type = :type, account_id = :account_id WHERE id = :id")
    public int update(@BindBean() Transaction entity);

    @SqlUpdate("DELETE FROM transaction WHERE id = :id")
    public int delete(@Bind("id") String id);

    @SqlQuery("SELECT t.*, a.* FROM transaction t JOIN account a ON t.account_id = a.id WHERE t.id = :id")
    @RegisterRowMapper(TransactionWithAccountMapper.class)
    public Transaction findWithAccount(@Bind("id") String id);
}
