#!/bin/bash
set -e

# Make scripts executable
chmod +x 1_init_repo.sh
chmod +x 2_parser_feature.sh
chmod +x 3_storage_feature.sh
chmod +x 4_query_feature.sh
chmod +x 5_api_feature.sh

echo "🚀 Starting Git History Reorganization..."
echo "Target Dates: Jan 10 - Jan 17, 2026"

# Cleanup previous run
if [ -d "tiny-sql-new" ]; then
    echo "Cleaning up previous run..."
    rm -rf tiny-sql-new
fi

./1_init_repo.sh
./2_parser_feature.sh
./3_storage_feature.sh
./4_query_feature.sh
./5_api_feature.sh

echo ""
echo "✨ DONE! New repository created at 'tiny-sql-new'"
echo "You can inspect the history with: cd tiny-sql-new && git log --graph --all --decorate"
