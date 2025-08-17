@echo off

:: Clean previous builds
rmdir /s /q mods 2>nul
mkdir mods

:: Set JAVA_HOME if not set
if "%JAVA_HOME%" == "" (
    echo JAVA_HOME is not set
    exit /b 1
)

:: Compile modules
echo Compiling API module...
%JAVA_HOME%\bin\javac -d mods/com.example.api ^
    src/modules/com.example.api/module-info.java ^
    src/modules/com.example.api/com/example/api/service/*.java

echo Compiling Provider module...
%JAVA_HOME%\bin\javac -d mods/com.example.provider ^
    --module-path mods ^
    src/modules/com.example.provider/module-info.java ^
    src/modules/com.example.provider/com/example/provider/service/*.java

echo Compiling Consumer module...
%JAVA_HOME%\bin\javac -d mods/com.example.consumer ^
    --module-path mods ^
    src/modules/com.example.consumer/module-info.java ^
    src/modules/com.example.consumer/com/example/consumer/app/*.java

echo Compiling Reflection module...
%JAVA_HOME%\bin\javac -d mods/com.example.reflection ^
    --module-path mods ^
    src/modules/com.example.reflection/module-info.java ^
    src/modules/com.example.reflection/com/example/reflection/*.java

:: Create JARs
echo Creating JARs...
%JAVA_HOME%\bin\jar --create --file=mods/com.example.api.jar ^
    --module-version=1.0 -C mods/com.example.api .

%JAVA_HOME%\bin\jar --create --file=mods/com.example.provider.jar ^
    --module-version=1.0 -C mods/com.example.provider .

%JAVA_HOME%\bin\jar --create --file=mods/com.example.consumer.jar ^
    --main-class=com.example.consumer.app.MessageApp ^
    --module-version=1.0 -C mods/com.example.consumer .

%JAVA_HOME%\bin\jar --create --file=mods/com.example.reflection.jar ^
    --main-class=com.example.reflection.ReflectionDemo ^
    --module-version=1.0 -C mods/com.example.reflection .

:: Create runtime image
echo Creating custom runtime image...
%JAVA_HOME%\bin\jlink ^
    --module-path "%JAVA_HOME%\jmods;mods" ^
    --add-modules com.example.api,com.example.provider,com.example.consumer,com.example.reflection ^
    --launcher messageapp=com.example.consumer/com.example.consumer.app.MessageApp ^
    --output runtime-image

echo Build complete!
