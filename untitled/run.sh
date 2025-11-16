#!/bin/bash

cd "$(dirname "$0")" || exit 1

mvn -q -DskipTests clean package || { echo "Maven build failed"; exit 1; } #building of Maven

echo "--- Start of Server ---"
java -cp target/communication-1.0-SNAPSHOT.jar com.example.ServerResponder & RESP_PID=$!

sleep 1

echo "---Start of Client (initiator) ---"
java -cp target/communication-1.0-SNAPSHOT.jar com.example.ClientInitiator

wait "$RESP_PID" #wait the end of server
echo ".   END   ."
