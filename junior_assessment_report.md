# The Story of TinyDB: A Junior Dev's Journey into DB Internals

**To**: Review Team
**From**: [Your Name/Junior Dev]
**Date**: 2026-01-10

---

## 🚀 Phase 1: The Spark (Why I built this)

I use databases every day, but for the longest time, they felt like black magic. I’d type `SELECT *` and data would appear, but I had zero clue *how*.

I decided I was done just being a "user." I wanted to understand the machine.

I started by reading standard DB architecture blogs and tutorials (shoutout to the "SimpleDB" resources). They all gave the same advice: **"Don't start with storage. Start with understanding what the user wants."**

That meant I had to start with the **Parser**.

## 🚧 Phase 2: The Parsing Reality Check

I thought I could write a parser from scratch. I mean, it's just strings, right?
**Wrong.**
I spent three days fighting with Regex to handle nested parenthesis in `WHERE` clauses. It was a nightmare. I realized I was spending all my time on *string manipulation* instead of *database logic*.

**The Pivot**:
I needed a shortcut. I found **ShardingSphere**, a library implementation of the MySQL dialect.
*   **The Win**: It handled all the crazy SQL grammar edge cases.
*   **The Challenge**: It spit out this terrifyingly complex "Abstract Syntax Tree" (AST).
*   **The Solution (Visitor Pattern)**: I read about how compilers walk simple trees. I implemented a `MySqlStatementVisitor` that ignores 90% of the complexity and just "visits" the nodes I care about (like `TableName` or `ColumnName`). It was my first big interface design win.

## 🏗️ Phase 3: The Architecture (Separation of Concerns)

Once parsing was solved, I faced a choice: spaghetti code or structure?
The tutorials emphasized **Layering**. You don't want your disk writer knowing about SQL syntax.

So I drew a hard line in the sand:
1.  **`a_frontend`**: Only cares about SQL -> Objects (`QueryData`).
2.  **`b_query_engine`**: Only cares about Objects -> Execution Plan.

This decision saved my life later. It meant I could swap out the entire execution engine without rewriting a single line of the parser.

## 💾 Phase 4: The Storage Engine (The Hard Stuff)

People asked, "Why not just use RocksDB?"
But that would defeat the purpose. I wanted to learn **ACID**.

I built the Storage Engine from scratch (`d_storage_engine`):
*   **FileMgr**: Simulating the OS file system, reading bytes in 512-byte blocks.
*   **BufferMgr**: Managing memory pages (The Cache).
*   **Transactions**: This was the hardest part. Implementing a `TxnPagesPinner` to lock pages and prevent race conditions gave me actual headaches. I had to diagram deadlocks on paper to verify my logic.

**Takeaway**: I now have infinite respect for whoever wrote InnoDB. Safe concurrency is *hard*.

## 🧠 Phase 5: The "Reach" Goal (Optimizers & Calcite)

I got ambitious. I wanted my database to have a "Brain" (Cost-Based Optimizer).
I tried to read about implementing one and... whoa. It's too math-heavy for a solo project.

So I tried to integrate **Apache Calcite**.
*   **The Dream**: Wrap my storage tables, handover to Calcite, and let it perform magic optimization.
*   **The Reality**: Calcite is a beast. The documentation is sparse. I managed to get a prototype (`CalciteQueryEngine`) working for basic `SELECT`s on a hardcoded table ("T1"), but it's very brittle. It stands as a "Proof of Concept" rather than a finished feature.

## 🐛 Phase 6: Current State (and that Bug)

The system works! ... mostly.
I was so focused on the complex stuff that I missed a basic check in my Visitor.
*   **The Bug**: If you run `CREATE DATABASE` (a valid MySQL command), my Visitor sees it, but I never added a case for it in my logic switch.
*   **Result**: It tries to read `commandType`, finds `null`, and crashes with an NPE. `Simple fix coming soon!`

## Conclusion
TinyDB isn't production-ready. It's slow, the optimizer is half-baked, and it crashes on `CREATE DATABASE`.
But it's *mine*. And for the first time, when I type `SELECT *`, I know exactly how those bytes got from the disk to my screen.
