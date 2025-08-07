package com.bsit.codegeneration.dao;

import org.jdbi.v3.sqlobject.statement.SqlQuery;
import org.jdbi.v3.sqlobject.statement.SqlUpdate;
import org.jdbi.v3.sqlobject.statement.GetGeneratedKeys;
import org.jdbi.v3.sqlobject.customizer.Bind;
import org.jdbi.v3.sqlobject.customizer.BindBean;
import org.jdbi.v3.sqlobject.config.RegisterRowMapper;
import java.util.*;
import com.bsit.codegeneration.record.Accounts;
import com.bsit.codegeneration.mapper.AccountsMapper;

@RegisterRowMapper(AccountsMapper.class)
public interface AccountsDao {

    @SqlQuery("SELECT * FROM accounts")
    public List<Accounts> findAll();

    @SqlQuery("SELECT * FROM accounts WHERE id = :id")
    public Optional<Accounts> findById(@Bind("id") String id);

    @SqlUpdate("INSERT INTO accounts (id, account_holder_name, balance, USER, HOST, CURRENT_CONNECTIONS, TOTAL_CONNECTIONS, MAX_SESSION_CONTROLLED_MEMORY, MAX_SESSION_TOTAL_MEMORY) VALUES (:id, :account_holder_name, :balance, :USER, :HOST, :CURRENT_CONNECTIONS, :TOTAL_CONNECTIONS, :MAX_SESSION_CONTROLLED_MEMORY, :MAX_SESSION_TOTAL_MEMORY)")
    @GetGeneratedKeys()
    public String insert(@BindBean() Accounts entity);

    @SqlUpdate("UPDATE accounts SET id = :id, account_holder_name = :account_holder_name, balance = :balance, USER = :USER, HOST = :HOST, CURRENT_CONNECTIONS = :CURRENT_CONNECTIONS, TOTAL_CONNECTIONS = :TOTAL_CONNECTIONS, MAX_SESSION_CONTROLLED_MEMORY = :MAX_SESSION_CONTROLLED_MEMORY, MAX_SESSION_TOTAL_MEMORY = :MAX_SESSION_TOTAL_MEMORY WHERE id = :id")
    public int update(@BindBean() Accounts entity);

    @SqlUpdate("DELETE FROM accounts WHERE id = :id")
    public int delete(@Bind("id") String id);
}
