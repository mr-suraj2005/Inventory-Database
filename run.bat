@echo off
javac -cp ".;lib/mysql-connector-j-8.0.33.jar" src/*.java -d .
java -cp ".;lib/mysql-connector-j-8.0.33.jar;." Main
pause