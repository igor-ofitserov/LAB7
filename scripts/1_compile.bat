@echo off
cd ..
javac -d out src/rmiTask/interfaces/*.java src/rmiTask/server/*.java src/rmiTask/client/*.java
echo Compilation finished.
pause