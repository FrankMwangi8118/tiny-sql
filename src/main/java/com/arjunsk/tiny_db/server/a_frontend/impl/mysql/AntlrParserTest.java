package com.arjunsk.tiny_db.server.a_frontend.impl.mysql;

import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.apache.shardingsphere.sql.parser.autogen.MySQLStatementParser;
import org.apache.shardingsphere.sql.parser.mysql.parser.MySQLLexer;

/**
 * Test to verify ANTLR is working fine.
 *
 * @author Frank Mwangi
 */
public class AntlrParserTest {

    public static void main(String[] args) {
        outputCommand("SELECT A,B,C from T1 where A=1;");
    }

    private static void outputCommand(String sql) {
        MySQLLexer lexer = new MySQLLexer(CharStreams.fromString(sql));
        MySQLStatementParser parser = new MySQLStatementParser(new CommonTokenStream(lexer));
        MySQLStatementParser.ExecuteContext execute = parser.execute();

        MySqlStatementVisitor sqlStatementVisitor = new MySqlStatementVisitor(parser);
        System.out.println(execute.toStringTree(parser));
        sqlStatementVisitor.visit(execute);

        System.out.println(sqlStatementVisitor.getValue().toString());
    }

}
