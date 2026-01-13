package com.arjunsk.tiny_db;

import com.arjunsk.tiny_db.server.rest.TinyDbRestServer;

/**
 * TinyDB REST Server Launcher.
 * 
 * Usage:
 * java -jar tiny-db.jar [port] [db-directory]
 * 
 * Examples:
 * java -jar tiny-db.jar 7000 tinydb-rest
 * java -jar tiny-db.jar 8080 /path/to/database
 *
 * @author Frank Mwangi
 */
public class TinyDbServer {

    private static final int DEFAULT_PORT = 7000;
    private static final String DEFAULT_DB_DIR = "tinydb-rest";

    public static void main(String[] args) {
        int port = DEFAULT_PORT;
        String dbDirectory = DEFAULT_DB_DIR;

        // Parse command line arguments
        if (args.length >= 1) {
            try {
                port = Integer.parseInt(args[0]);
            } catch (NumberFormatException e) {
                System.err.println("Invalid port number: " + args[0]);
                System.err.println("Usage: java -jar tiny-db.jar [port] [db-directory]");
                System.exit(1);
            }
        }

        if (args.length >= 2) {
            dbDirectory = args[1];
        }

        // Start the REST server
        TinyDbRestServer server = new TinyDbRestServer(port, dbDirectory);

        // Add shutdown hook
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            System.out.println("\nShutting down TinyDB REST Server...");
            server.stop();
        }));

        server.start();
    }
}
