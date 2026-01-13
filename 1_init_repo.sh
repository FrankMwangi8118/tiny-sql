#!/bin/bash

# TinyDB Git History Reorganization Script
# This script rewrites git history to create a logical commit sequence
# WARNING: This will completely rewrite your repository's history
# Make sure you have a backup before running this script

set -e  # Exit on error

# Color output
RED='\033[0;31m'
GREEN='\033[0;32m'
YELLOW='\033[1;33m'
NC='\033[0m' # No Color

echo -e "${YELLOW}==================================================${NC}"
echo -e "${YELLOW}TinyDB Git History Reorganization${NC}"
echo -e "${YELLOW}==================================================${NC}"
echo ""
echo -e "${RED}WARNING: This will completely rewrite your git history!${NC}"
echo -e "${RED}Make sure you have a backup of your repository.${NC}"
echo ""
read -p "Do you want to continue? (yes/no): " confirm

if [ "$confirm" != "yes" ]; then
    echo "Aborted."
    exit 1
fi

# Store current branch
CURRENT_BRANCH=$(git rev-parse --abbrev-ref HEAD)
echo -e "${GREEN}Current branch: $CURRENT_BRANCH${NC}"

# Create a backup branch
BACKUP_BRANCH="backup-$(date +%Y%m%d-%H%M%S)"
git branch "$BACKUP_BRANCH"
echo -e "${GREEN}Created backup branch: $BACKUP_BRANCH${NC}"

# Create orphan branch for clean history
TEMP_BRANCH="temp-reorg"
git checkout --orphan "$TEMP_BRANCH"
git rm -rf .
git clean -fdx

echo -e "${GREEN}Created clean orphan branch${NC}"

# Base date: Jan 10, 2026, 09:00:00
BASE_DATE="2026-01-10T09:00:00"

# Helper function to commit with specific date
commit_with_date() {
    local commit_msg="$1"
    local date_str="$2"

    git add .
    GIT_AUTHOR_DATE="$date_str" GIT_COMMITTER_DATE="$date_str" \
        git commit -m "$commit_msg"
}

# Restore files from backup branch
restore_files() {
    for file in "$@"; do
        git checkout "$BACKUP_BRANCH" -- "$file" 2>/dev/null || echo "Warning: Could not restore $file"
    done
}

echo -e "${GREEN}Starting commit sequence...${NC}"

# =============================================================================
# DAY 1 (Jan 10): Foundation & Core Infrastructure
# =============================================================================

echo -e "${YELLOW}Day 1 (Jan 10): Foundation & Core Infrastructure${NC}"

# Commit 1: Initial project structure
echo "  [1/26] Initial project structure..."
restore_files "README.md" "pom.xml"
commit_with_date "Initial project structure and build configuration" "2026-01-10T09:30:00"

# Commit 2: Storage engine foundation
echo "  [2/26] Storage engine foundation..."
restore_files \
    "src/main/java/com/arjunsk/tiny_db/server/d_storage_engine/common/file/BlockId.java" \
    "src/main/java/com/arjunsk/tiny_db/server/d_storage_engine/common/file/FileMgr.java" \
    "src/main/java/com/arjunsk/tiny_db/server/d_storage_engine/common/file/Page.java"
commit_with_date "Add storage engine foundation: file management and page handling" "2026-01-10T11:00:00"

# Commit 3: Transaction management
echo "  [3/26] Transaction management..."
restore_files \
    "src/main/java/com/arjunsk/tiny_db/server/d_storage_engine/common/transaction/Transaction.java" \
    "src/main/java/com/arjunsk/tiny_db/server/d_storage_engine/common/transaction/b_page_pinner/TxnPagesPinner.java" \
    "src/main/java/com/arjunsk/tiny_db/server/d_storage_engine/common/transaction/d_buffer_mgr/BufferMgr.java"
commit_with_date "Implement transaction management and buffer system" "2026-01-10T13:30:00"

# Commit 4: Heap storage
echo "  [4/26] Heap storage implementation..."
restore_files \
    "src/main/java/com/arjunsk/tiny_db/server/d_storage_engine/impl/data/heap/HeapRWRecordScan.java" \
    "src/main/java/com/arjunsk/tiny_db/server/d_storage_engine/impl/data/heap/page/HeapRecordPageImpl.java" \
    "src/main/java/com/arjunsk/tiny_db/server/d_storage_engine/impl/data/heap/page/RecordKey.java"
commit_with_date "Add heap storage implementation for data records" "2026-01-10T16:00:00"

# =============================================================================
# DAY 2 (Jan 11): Indexing & Catalog System
# =============================================================================

echo -e "${YELLOW}Day 2 (Jan 11): Indexing & Catalog System${NC}"

# Commit 5: B+ tree structure
echo "  [5/26] B+ tree index structure..."
restore_files \
    "src/main/java/com/arjunsk/tiny_db/server/d_storage_engine/impl/index/bplustree/basic/common/BTPage.java" \
    "src/main/java/com/arjunsk/tiny_db/server/d_storage_engine/impl/index/bplustree/basic/common/DirEntry.java" \
    "src/main/java/com/arjunsk/tiny_db/server/d_storage_engine/impl/index/bplustree/basic/BTreeDir.java" \
    "src/main/java/com/arjunsk/tiny_db/server/d_storage_engine/impl/index/bplustree/basic/BTreeLeaf.java" \
    "src/main/java/com/arjunsk/tiny_db/server/d_storage_engine/impl/index/bplustree/basic/BasicBPlusTreeIndex.java"
commit_with_date "Implement B+ tree index structure" "2026-01-11T09:30:00"

# Commit 6: Advanced B+ tree
echo "  [6/26] Advanced B+ tree optimizations..."
restore_files \
    "src/main/java/com/arjunsk/tiny_db/server/d_storage_engine/impl/index/bplustree/advanced/AdvancedBPlusTreeIndex.java"
commit_with_date "Add advanced B+ tree index optimizations" "2026-01-11T11:00:00"

# Commit 7: Storage scan interfaces
echo "  [7/26] Storage scan interfaces..."
restore_files \
    "src/main/java/com/arjunsk/tiny_db/server/d_storage_engine/RORecordScan.java" \
    "src/main/java/com/arjunsk/tiny_db/server/d_storage_engine/RWRecordScan.java" \
    "src/main/java/com/arjunsk/tiny_db/server/d_storage_engine/RWIndexScan.java"
commit_with_date "Define storage engine scan interfaces" "2026-01-11T12:00:00"

# Commit 8: Table catalog
echo "  [8/26] Table catalog..."
restore_files \
    "src/main/java/com/arjunsk/tiny_db/server/b_query_engine/common/catalog/table/TableDefinition.java" \
    "src/main/java/com/arjunsk/tiny_db/server/b_query_engine/common/catalog/table/TablePhysicalLayout.java" \
    "src/main/java/com/arjunsk/tiny_db/server/b_query_engine/common/catalog/table/TableMgr.java"
commit_with_date "Add metadata catalog: table definitions and schemas" "2026-01-11T13:30:00"

# Commit 9: Index catalog
echo "  [9/26] Index catalog management..."
restore_files \
    "src/main/java/com/arjunsk/tiny_db/server/b_query_engine/common/catalog/index/IndexInfo.java" \
    "src/main/java/com/arjunsk/tiny_db/server/b_query_engine/common/catalog/index/IndexMgr.java"
commit_with_date "Implement index catalog management" "2026-01-11T14:30:00"

# Commit 10: Statistics collection
echo "  [10/26] Statistics collection..."
restore_files \
    "src/main/java/com/arjunsk/tiny_db/server/b_query_engine/common/catalog/stats/domain/StatInfo.java" \
    "src/main/java/com/arjunsk/tiny_db/server/b_query_engine/common/catalog/stats/StatMgr.java"
commit_with_date "Add statistics collection for query optimization" "2026-01-11T15:30:00"

# Commit 11: Metadata manager
echo "  [11/26] Metadata manager integration..."
restore_files \
    "src/main/java/com/arjunsk/tiny_db/server/b_query_engine/common/catalog/MetadataMgr.java" \
    "src/main/java/com/arjunsk/tiny_db/server/b_query_engine/common/dto/TableDto.java"
commit_with_date "Integrate metadata manager for unified catalog access" "2026-01-11T16:30:00"

# =============================================================================
# DAY 3 (Jan 12): Parser & Query Planning
# =============================================================================

echo -e "${YELLOW}Day 3 (Jan 12): Parser & Query Planning${NC}"

# Commit 12: Parser interface
echo "  [12/26] Parser interface..."
restore_files \
    "src/main/java/com/arjunsk/tiny_db/server/a_frontend/IParser.java" \
    "src/main/java/com/arjunsk/tiny_db/server/a_frontend/common/exception/BadSyntaxException.java"
commit_with_date "Define SQL parser interface and domain models" "2026-01-12T09:00:00"

# Commit 13: Clause domain models
echo "  [13/26] SQL clause domain models..."
restore_files \
    "src/main/java/com/arjunsk/tiny_db/server/a_frontend/common/domain/clause/A_Predicate.java" \
    "src/main/java/com/arjunsk/tiny_db/server/a_frontend/common/domain/clause/B_Term.java" \
    "src/main/java/com/arjunsk/tiny_db/server/a_frontend/common/domain/clause/C_Expression.java" \
    "src/main/java/com/arjunsk/tiny_db/server/a_frontend/common/domain/clause/D_Constant.java"
commit_with_date "Add SQL clause domain models (predicates, terms, expressions)" "2026-01-12T10:00:00"

# Commit 14: Command data structures
echo "  [14/26] Command data structures..."
restore_files \
    "src/main/java/com/arjunsk/tiny_db/server/a_frontend/common/domain/commands/CreateTableData.java" \
    "src/main/java/com/arjunsk/tiny_db/server/a_frontend/common/domain/commands/CreateIndexData.java" \
    "src/main/java/com/arjunsk/tiny_db/server/a_frontend/common/domain/commands/InsertData.java" \
    "src/main/java/com/arjunsk/tiny_db/server/a_frontend/common/domain/commands/DeleteData.java" \
    "src/main/java/com/arjunsk/tiny_db/server/a_frontend/common/domain/commands/ModifyData.java" \
    "src/main/java/com/arjunsk/tiny_db/server/a_frontend/common/domain/commands/QueryData.java"
commit_with_date "Define command data structures for DDL/DML operations" "2026-01-12T11:00:00"

# Commit 15: Derby parser
echo "  [15/26] Derby parser implementation..."
restore_files \
    "src/main/java/com/arjunsk/tiny_db/server/a_frontend/impl/derby/DerbyLexer.java" \
    "src/main/java/com/arjunsk/tiny_db/server/a_frontend/impl/derby/DerbyParser.java"
commit_with_date "Implement Derby SQL parser" "2026-01-12T12:30:00"

# Commit 16: MySQL parser
echo "  [16/26] MySQL parser with ANTLR..."
restore_files \
    "src/main/java/com/arjunsk/tiny_db/server/a_frontend/impl/mysql/MySqlParser.java" \
    "src/main/java/com/arjunsk/tiny_db/server/a_frontend/impl/mysql/MySqlStatementVisitor.java" \
    "src/main/java/com/arjunsk/tiny_db/server/a_frontend/impl/mysql/AntlrParserTest.java"
commit_with_date "Add MySQL parser with ANTLR support" "2026-01-12T14:00:00"

# Commit 17: Query plan interface
echo "  [17/26] Query plan interface..."
restore_files \
    "src/main/java/com/arjunsk/tiny_db/server/b_query_engine/impl/basic/a_query_optimizer/plan/Plan.java"
commit_with_date "Define query plan interface and base classes" "2026-01-12T14:45:00"

# Commit 18: Basic query plan operators
echo "  [18/26] Query plan operators..."
restore_files \
    "src/main/java/com/arjunsk/tiny_db/server/b_query_engine/impl/basic/a_query_optimizer/plan/impl/A_TablePlan.java" \
    "src/main/java/com/arjunsk/tiny_db/server/b_query_engine/impl/basic/a_query_optimizer/plan/impl/B_SelectPlan.java" \
    "src/main/java/com/arjunsk/tiny_db/server/b_query_engine/impl/basic/a_query_optimizer/plan/impl/B_SelectWithIndexPlan.java" \
    "src/main/java/com/arjunsk/tiny_db/server/b_query_engine/impl/basic/a_query_optimizer/plan/impl/C_ProjectPlan.java"
commit_with_date "Implement basic query plan operators" "2026-01-12T15:30:00"

# Commit 19: Naive query planner
echo "  [19/26] Naive query planner..."
restore_files \
    "src/main/java/com/arjunsk/tiny_db/server/b_query_engine/impl/basic/a_query_optimizer/planner/QueryPlanner.java" \
    "src/main/java/com/arjunsk/tiny_db/server/b_query_engine/impl/basic/a_query_optimizer/planner/UpdatePlanner.java" \
    "src/main/java/com/arjunsk/tiny_db/server/b_query_engine/impl/basic/a_query_optimizer/planner/a_naive/BasicQueryPlanner.java" \
    "src/main/java/com/arjunsk/tiny_db/server/b_query_engine/impl/basic/a_query_optimizer/planner/a_naive/BasicUpdatePlanner.java"
commit_with_date "Add naive query planner implementation" "2026-01-12T16:30:00"

# Commit 20: Rule-based optimizer
echo "  [20/26] Rule-based query optimizer..."
restore_files \
    "src/main/java/com/arjunsk/tiny_db/server/b_query_engine/impl/basic/a_query_optimizer/planner/b_rule_base/BetterQueryPlanner.java" \
    "src/main/java/com/arjunsk/tiny_db/server/b_query_engine/impl/basic/a_query_optimizer/planner/b_rule_base/BetterUpdatePlanner.java"
commit_with_date "Implement rule-based query optimizer" "2026-01-12T17:30:00"

# =============================================================================
# DAY 4 (Jan 13): Integration & User Interfaces
# =============================================================================

echo -e "${YELLOW}Day 4 (Jan 13): Integration & User Interfaces${NC}"

# Commit 21: Query execution engine
echo "  [21/26] Query execution engine..."
restore_files \
    "src/main/java/com/arjunsk/tiny_db/server/b_query_engine/impl/basic/b_execution_engine/A_SelectUsingIndex_RORecordScan.java" \
    "src/main/java/com/arjunsk/tiny_db/server/b_query_engine/impl/basic/b_execution_engine/A_Select_RWRecordScan.java" \
    "src/main/java/com/arjunsk/tiny_db/server/b_query_engine/impl/basic/b_execution_engine/C_Project_RORecordScan.java"
commit_with_date "Add query execution engine implementations" "2026-01-13T09:00:00"

# Commit 22: Basic query engine integration
echo "  [22/26] Basic query engine integration..."
restore_files \
    "src/main/java/com/arjunsk/tiny_db/server/b_query_engine/IQueryEngine.java" \
    "src/main/java/com/arjunsk/tiny_db/server/b_query_engine/impl/basic/BasicQueryEngine.java" \
    "src/main/java/com/arjunsk/tiny_db/server/b_query_engine/impl/basic/a_query_optimizer/BasicPlanner.java"
commit_with_date "Integrate basic query engine with planner" "2026-01-13T10:30:00"

# Commit 23: Calcite integration
echo "  [23/26] Apache Calcite integration..."
restore_files \
    "src/main/java/com/arjunsk/tiny_db/server/b_query_engine/impl/calcite/core/D_JavaSqlTypeToCalciteSqlTypeConversionRules.java" \
    "src/main/java/com/arjunsk/tiny_db/server/b_query_engine/impl/calcite/core/A_Enumerator.java" \
    "src/main/java/com/arjunsk/tiny_db/server/b_query_engine/impl/calcite/core/B_Table.java" \
    "src/main/java/com/arjunsk/tiny_db/server/b_query_engine/impl/calcite/core/C_Schema.java" \
    "src/main/java/com/arjunsk/tiny_db/server/b_query_engine/impl/calcite/core/CalciteTest.java" \
    "src/main/java/com/arjunsk/tiny_db/server/b_query_engine/impl/calcite/CalciteQueryEngine.java"
commit_with_date "Add Apache Calcite integration for advanced optimization" "2026-01-13T12:00:00"

# Commit 24: CLI interface
echo "  [24/26] CLI interface..."
restore_files \
    "src/main/java/com/arjunsk/tiny_db/cli/utils/TablePrinter.java" \
    "src/main/java/com/arjunsk/tiny_db/cli/TinyDbCli.java"
commit_with_date "Build CLI interface with table printer utility" "2026-01-13T14:00:00"

# Commit 25: Main application
echo "  [25/26] Main application entry point..."
restore_files \
    "src/main/java/com/arjunsk/tiny_db/TinyDB.java"
commit_with_date "Add main application entry point" "2026-01-13T15:00:00"

# Commit 26: System catalog tables
echo "  [26/26] System catalog initialization..."
restore_files \
    "tinydb/T1.tbl" \
    "tinydb/tinydb_columns.tbl" \
    "tinydb/tinydb_tables.tbl"
commit_with_date "Initialize database with system catalog tables" "2026-01-13T16:00:00"

# =============================================================================
# Finalization
# =============================================================================

echo ""
echo -e "${GREEN}==================================================${NC}"
echo -e "${GREEN}Reorganization complete!${NC}"
echo -e "${GREEN}==================================================${NC}"
echo ""
echo "Summary:"
echo "  - Created 26 logical commits"
echo "  - Spanning Jan 10-13, 2026"
echo "  - Backup saved as: $BACKUP_BRANCH"
echo ""
echo "Next steps:"
echo "  1. Review the history: git log --oneline --graph"
echo "  2. If satisfied, replace your main branch:"
echo "     git branch -D $CURRENT_BRANCH"
echo "     git branch -m $TEMP_BRANCH $CURRENT_BRANCH"
echo "  3. Force push (if remote): git push -f origin $CURRENT_BRANCH"
echo "  4. Delete backup when confident: git branch -D $BACKUP_BRANCH"
echo ""
echo -e "${YELLOW}Remember: Force pushing rewrites history for all collaborators!${NC}"