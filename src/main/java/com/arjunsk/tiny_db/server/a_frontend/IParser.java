package com.arjunsk.tiny_db.server.a_frontend;

import com.arjunsk.tiny_db.server.a_frontend.common.domain.commands.QueryData;

/**
 * Parser interface to parsing SQL statements to QueryEngine Command Objects.
 *
 * @author Frank Mwangi
 */
public interface IParser {

    public QueryData queryCmd();

    public Object updateCmd();
}
