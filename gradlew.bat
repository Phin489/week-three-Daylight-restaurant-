@echo off
setlocal

set APP_HOME=%~dp0
set APP_HOME=%APP_HOME:~0,-1%

if "%JAVA_HOME%"=="" (
    echo ERROR: JAVA_HOME not set
    exit /b 1
)

set JAVA_EXE=%JAVA_HOME%\bin\java.exe
if not exist "%JAVA_EXE%" (
    echo ERROR: java.exe not found in JAVA_HOME
    exit /b 1
)

set DEFAULT_JVM_OPTS="-Xmx64m" "-Xms64m"
set JVM_OPTS=%DEFAULT_JVM_OPTS%

set CLASSPATH=%APP_HOME%\gradle\wrapper\gradle-wrapper.jar

set COMMAND=org.gradle.wrapper.GradleWrapperMain
"%JAVA_EXE%" %JVM_OPTS% -classpath "%CLASSPATH%" %COMMAND% %*

endlocal