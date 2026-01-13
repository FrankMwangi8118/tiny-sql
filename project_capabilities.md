# Project Capabilities & Features

## 1. Overview
TinyDB is a custom relational database management system (RDBMS) implemented in Java. It follows a classic layered database architecture, separating the text-based SQL frontend from the underlying query execution and storage engines. The project appears to be derived from or inspired by "SimpleDB" but includes integrations with modern tools like Apache Calcite and ShardingSphere.

## 2. Core Components

### A. Frontend (SQL Processing)
*   **Dialect Support**: The system supports MySQL SQL dialect.
*   **Parsing Strategy**:
    *   **ANTLR & ShardingSphere**: Uses the `shardingsphere-sql-parser-mysql` library (which uses ANTLR4) to generate a parse tree.
    *   **Visitor Pattern**: A custom `MySqlStatementVisitor` traverses the parse tree to extract command data (predicates, table names, fields).
*   **Supported Commands**:
    *   `CREATE TABLE`
    *   `CREATE INDEX`
    *   `SELECT` (Query)
    *   `INSERT`
    *   `UPDATE` (Modify)
    *   `DELETE`

### B. Query Engine
The system features two distinct query engine implementations:

1.  **Basic Query Engine (`BasicQueryEngine`)**:
    *   **Planner**: Split into `QueryPlanner` (for reads) and `UpdatePlanner` (for writes/DDL).
    *   **Optimization**: Includes a `BetterQueryPlanner` that uses metadata (statistics) for clearer optimization paths (likely rule-based heuristics).
    *   **Execution**: Uses a comprehensive iterator model (Scan) for execution (e.g., `RORecordScan` for read-only, `RWRecordScan` for read-write).

2.  **Calcite Query Engine (`CalciteQueryEngine`)**:
    *   **Integration**: Wraps Apache Calcite to act as a SQL planner and execution engine.
    *   **Status**: Experimental/Incomplete.
    *   **Capabilities**:
        *   Supports `SELECT` queries on `ScannableTable`.
        *   **Limitations**: Does strictly read-only operations. `doUpdate` is not implemented. Hardcoded to look for table "T1" in schema "tinydb".

### C. Storage Engine
A custom storage backend handling low-level file and memory management:
*   **File Management**: `FileMgr` handles reading/writing data pages (blocks) to disk.
*   **Buffer Management**: `BufferMgr` manages in-memory pages and caching.
*   **Transaction Management**: `Transaction` class coordinates ACID properties, locking, and concurrency.
*   **Indexing**: includes B+Tree index implementations (`BTreeIndex`).

### D. Key-Value Store (KV)
*   There is evidence of a distributed Key-Value store component (`server/c_key_value_store`) with modules for:
    *   Replication
    *   Distributed Transactions
    *   Concurrency

## 3. Notable Limitations
*   **Command Coverage**: `CREATE DATABASE` is valid SQL but currently triggers a crash (NullPointerException) because it is unhandled in the visitor.
*   **Calcite Engine**: Currently hardcoded to specific test tables ("T1") and lacks write support.
*   **Driver Support**: No JDBC driver implementation found for client connections; interaction is primarily via CLI or direct embedding.

## 4. Summary Table

| Feature | Implementation | Status |
| :--- | :--- | :--- |
| **SQL Parser** | ShardingSphere / ANTLR | ✅ Working |
| **Storage** | Custom Page/Block System | ✅ Working |
| **Transactions** | Lock-based Manager | ✅ Working |
| **Optimizer** | Basic Heuristics / Calcite | ⚠️ Mixed/Experimental |
| **Indexing** | B+Tree | ✅ Working |
| **Network** | N/A (Embedded/CLI) | ❌ Missing |
