@echo off

:: Use 'call' so control returns to this script after Gradle finishes
call gradle clean build -x test --no-daemon

:: This will now execute properly
java -jar build\libs\course_scheduling.jar sample_input\input1.txt