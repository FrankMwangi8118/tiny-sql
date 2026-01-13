package com.arjunsk.tiny_db.server.d_storage_engine;

import com.arjunsk.tiny_db.server.a_frontend.common.domain.clause.D_Constant;

/**
 * The interface will be implemented by each query scan.
 * There is a Scan class for each relational
 * algebra operator.
 *
 * @author Frank Mwangi
 */
public interface RORecordScan {

    /**
     * Position the scan before its first record. A
     * subsequent call to next() will return the first record.
 * @author Frank Mwangi
     */
    public void seekToQueryStart();

    /**
     * Move the scan to the next record.
     *
     * @return false if there is no next record
 * @author Frank Mwangi
     */
    public boolean next();

    /**
     * Return the value of the specified integer field
     * in the current record.
     *
     * @param fldname the name of the field
     * @return the field's integer value in the current record
 * @author Frank Mwangi
     */
    public int getInt(String fldname);

    /**
     * Return the value of the specified string field
     * in the current record.
     *
     * @param fldname the name of the field
     * @return the field's string value in the current record
 * @author Frank Mwangi
     */
    public String getString(String fldname);

    /**
     * Return the value of the specified field in the current record.
     * The value is expressed as a Constant.
     *
     * @param fldname the name of the field
     * @return the value of that field, expressed as a Constant.
 * @author Frank Mwangi
     */
    public D_Constant getVal(String fldname);

    /**
     * Return true if the scan has the specified field.
     *
     * @param fldname the name of the field
     * @return true if the scan has that field
 * @author Frank Mwangi
     */
    public boolean hasField(String fldname);

    /**
     * Close the scan and its subscans, if any.
 * @author Frank Mwangi
     */
    public void close();
}
