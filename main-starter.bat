@echo off
title My Application
echo Starting application...
java -jar auth-dispatcher-1.0.jar --server.port=8080
echo.
echo Application stopped.
echo Press any key to exit...
pause > nul