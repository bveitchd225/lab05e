@echo off
javac -cp MainWindow.jar Snowflake.java || exit /b 1
jar -uf MainWindow.jar Snowflake.class || exit /b 1
javac -cp MainWindow.jar Lab05E.java || exit /b 1
jar -uf MainWindow.jar Lab05E.class || exit /b 1
del /q Snowflake.class Lab05E.class 2>nul
java -jar MainWindow.jar