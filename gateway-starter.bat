@echo off
title My Application
echo Starting application...
java -jar auth-gateway-1.0.jar --server.port=8090
echo.
echo Application stopped.
echo Press any key to exit...
pause > nul