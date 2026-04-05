#!/bin/bash
sh env.sh

# Add code to read command line args below
ARGS="$1"

if [ -z "$ARGS" ]; then
    echo "Running without compiling"
else
    echo "Running with compiling $ARGS"
    mvn clean install -DskipTests
fi

cd entry-points || return 1

# Start the Quarkus application
mvn quarkus:dev