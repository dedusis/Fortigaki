@echo off
echo Compiling Java files...
cd backend

javac -cp ".;lib/mysql-connector-j-9.5.0.jar" -d . ^
    Server.java ^
    src/config/DB.java ^
    src/config/LoggerConfig.java
    src/router/Routes.java ^
    src/user/Controller.java ^
    src/user/Model.java ^
    src/user/Service.java ^
    src/user/UserRouter.java

echo Starting server...
java -cp ".;lib/mysql-connector-j-9.5.0.jar;." backend.Server

pause