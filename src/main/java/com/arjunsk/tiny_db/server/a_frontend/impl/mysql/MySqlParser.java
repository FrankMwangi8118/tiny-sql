package com.arjunsk.tiny_db.server.a_frontend.impl.mysql;

import com.arjunsk.tiny_db.server.a_frontend.common.domain.commands.QueryData;
import com.arjunsk.tiny_db.server.a_frontend.IParser;
import com.arjunsk.tiny_db.server.a_frontend.common.exception.BadSyntaxException;
import org.antlr.v4.runtime.*;
import org.apache.shardingsphere.sql.parser.autogen.MySQLStatementParser;
import org.apache.shardingsphere.sql.parser.mysql.parser.MySQLLexer;

/**
 * The ANTLR parser for SQLite Dialect.
 *
 * @author Frank Mwangi
 */
public class MySqlParser implements IParser {

    MySqlStatementVisitor sqlStatementVisitor;

    public MySqlParser(String sql) {
        MySQLLexer lexer = new MySQLLexer(CharStreams.fromString(sql));
        MySQLStatementParser parser = new MySQLStatementParser(new CommonTokenStream(lexer));

        // Create Custom Error Listener
        BaseErrorListener throwingErrorListener = new BaseErrorListener() {
            @Override
            public void syntaxError(Recognizer<?, ?> recognizer, Object offendingSymbol, int line,
                                    int charPositionInLine, String msg, RecognitionException e) {
                throw new BadSyntaxException();
            }
        };

        // Remove Default Console Listeners (Silence stderr)
        lexer.removeErrorListeners();
        parser.removeErrorListeners();

        // Add Custom Listener
        lexer.addErrorListener(throwingErrorListener);
        parser.addErrorListener(throwingErrorListener);

        sqlStatementVisitor = new MySqlStatementVisitor(parser);
        sqlStatementVisitor.visit(parser.execute());
    }

    @Override
    public QueryData queryCmd() {
        return (QueryData) sqlStatementVisitor.getValue();
    }

    @Override
    public Object updateCmd() {
        return sqlStatementVisitor.getValue();
    }

}
