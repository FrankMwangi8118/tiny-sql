package com.arjunsk.tiny_db.controller.examples;

import com.arjunsk.tiny_db.controller.SqlScriptController;
import com.arjunsk.tiny_db.server.b_query_engine.common.dto.TableDto;

import java.util.List;

/**
 * Example demonstrating how to use SqlScriptController to execute SQL
 * operations
 * programmatically without using the CLI.
 * 
 * This example shows:
 * - Creating tables
 * - Inserting data
 * - Querying data
 * - Batch execution
 *
 * @author Frank Mwangi
 */
public class SqlScriptControllerExample {

    public static void main(String[] args) {
        // Initialize controller with a separate database directory
        // This won't interfere with the CLI's "tinydb" directory
        SqlScriptController controller = new SqlScriptController("tinydb-controller-example");

        try {
            System.out.println("=== SQL Script Controller Example ===\n");

            // Example 1: Create a table
            System.out.println("1. Creating table 'users'...");
            TableDto createResult = controller.executeUpdate(
                    "CREATE TABLE users (id int, name varchar(50), email varchar(100))");
            System.out.println("   " + createResult.message);

            // Example 2: Insert single record
            System.out.println("\n2. Inserting a single user...");
            TableDto insertResult = controller.executeUpdate(
                    "INSERT INTO users (id, name, email) VALUES (1, 'Alice', 'alice@example.com')");
            System.out.println("   " + insertResult.message);

            // Example 3: Batch insert multiple records
            System.out.println("\n3. Batch inserting multiple users...");
            List<TableDto> batchResults = controller.executeBatch(
                    "INSERT INTO users (id, name, email) VALUES (2, 'Bob', 'bob@example.com')",
                    "INSERT INTO users (id, name, email) VALUES (3, 'Charlie', 'charlie@example.com')",
                    "INSERT INTO users (id, name, email) VALUES (4, 'Diana', 'diana@example.com')");
            for (int i = 0; i < batchResults.size(); i++) {
                System.out.println("   Statement " + (i + 1) + ": " + batchResults.get(i).message);
            }

            // Example 4: Query all users
            System.out.println("\n4. Querying all users...");
            TableDto queryResult = controller.executeQuery("SELECT id, name, email FROM users");
            printTable(queryResult);

            // Example 5: Query with WHERE clause
            System.out.println("\n5. Querying specific user (id=2)...");
            TableDto specificQuery = controller.executeQuery("SELECT id, name, email FROM users WHERE id=2");
            printTable(specificQuery);

            // Example 6: Create index and query
            System.out.println("\n6. Creating index on id and querying...");
            controller.executeUpdate("CREATE INDEX id_idx ON users(id)");
            TableDto indexQuery = controller.executeQuery("SELECT id, name FROM users WHERE id=3");
            printTable(indexQuery);

            // Example 7: Batch execution with mixed operations
            System.out.println("\n7. Batch execution with mixed operations...");
            List<TableDto> mixedBatch = controller.executeBatch(
                    "INSERT INTO users (id, name, email) VALUES (5, 'Eve', 'eve@example.com')",
                    "SELECT id, name FROM users WHERE id=5",
                    "INSERT INTO users (id, name, email) VALUES (6, 'Frank', 'frank@example.com')");
            for (int i = 0; i < mixedBatch.size(); i++) {
                TableDto result = mixedBatch.get(i);
                if (result.message != null && !result.message.isEmpty()) {
                    System.out.println("   Statement " + (i + 1) + ": " + result.message);
                } else {
                    System.out.println("   Statement " + (i + 1) + " query result:");
                    printTable(result);
                }
            }

            System.out.println("\n=== Example completed successfully! ===");

        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Always close the controller to release resources
            controller.close();
        }
    }

    /**
     * Helper method to print table results in a readable format.
 * @author Frank Mwangi
     */
    private static void printTable(TableDto table) {
        if (table.columnNames == null || table.columnNames.isEmpty()) {
            System.out.println("   (No results)");
            return;
        }

        // Print column headers
        System.out.print("   ");
        for (String col : table.columnNames) {
            System.out.printf("%-20s", col);
        }
        System.out.println();

        // Print separator
        System.out.print("   ");
        for (int i = 0; i < table.columnNames.size(); i++) {
            System.out.print("--------------------");
        }
        System.out.println();

        // Print rows
        if (table.rowValues != null) {
            for (List<String> row : table.rowValues) {
                System.out.print("   ");
                for (String value : row) {
                    System.out.printf("%-20s", value);
                }
                System.out.println();
            }
        }
    }
}
