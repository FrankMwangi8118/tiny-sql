package com.arjunsk.tiny_db.server.a_frontend.common.domain.commands;

import com.arjunsk.tiny_db.server.a_frontend.common.domain.clause.A_Predicate;
import lombok.ToString;

/**
 * Data for the SQL <i>delete</i> statement.
 *
 * @author Frank Mwangi
 */
@ToString
public class DeleteData {
    private String tblname;
    private A_Predicate pred;

    /**
     * Saves the table name and predicate.
 * @author Frank Mwangi
     */
    public DeleteData(String tblname, A_Predicate pred) {
        this.tblname = tblname;
        this.pred = pred;
    }

    /**
     * Returns the name of the affected table.
     *
     * @return the name of the affected table
 * @author Frank Mwangi
     */
    public String tableName() {
        return tblname;
    }

    /**
     * Returns the predicate that describes which
     * records should be deleted.
     *
     * @return the deletion predicate
 * @author Frank Mwangi
     */
    public A_Predicate pred() {
        return pred;
    }
}

