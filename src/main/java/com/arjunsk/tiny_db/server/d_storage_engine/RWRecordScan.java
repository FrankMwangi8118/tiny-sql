package com.arjunsk.tiny_db.server.d_storage_engine;

import com.arjunsk.tiny_db.server.a_frontend.common.domain.clause.D_Constant;
import com.arjunsk.tiny_db.server.d_storage_engine.impl.data.heap.page.RecordKey;

/**
 * The interface implemented by all updatable scans.
 *
 * @author Frank Mwangi
 */
public interface RWRecordScan extends RORecordScan {
    /**
     * Modify the field value of the current record.
     *
     * @param fldname the name of the field
     * @param val     the new value, expressed as a Constant
 * @author Frank Mwangi
     */
    public void setVal(String fldname, D_Constant val);

    /**
     * Modify the field value of the current record.
     *
     * @param fldname the name of the field
     * @param val     the new integer value
 * @author Frank Mwangi
     */
    public void setInt(String fldname, int val);

    /**
     * Modify the field value of the current record.
     *
     * @param fldname the name of the field
     * @param val     the new string value
 * @author Frank Mwangi
     */
    public void setString(String fldname, String val);

    /**
     * Insert a new record somewhere in the scan.
 * @author Frank Mwangi
     */
    public void seekToInsertStart();

    /**
     * Delete the current record from the scan.
 * @author Frank Mwangi
     */
    public void delete();

    /**
     * Return the id of the current record.
     *
     * @return the id of the current record
 * @author Frank Mwangi
     */
    public RecordKey getRid();

    /**
     * Position the scan so that the current record has
     * the specified id.
     *
     * @param recordKey the id of the desired record
 * @author Frank Mwangi
     */
    public void seekTo(RecordKey recordKey);
}
