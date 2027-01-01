@echo off
cd /d "%~dp0"
set "JAVA_TOOL_OPTIONS=-agentlib:zbNative"
"ProjectZomboid64.exe" %*
