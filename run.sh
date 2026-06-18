#!/bin/bash

# Use below Command when Coding in Crio Workspace. Add comment for below command during code submission on course_scheduling Platform
# ./gradlew clean build -x test --no-daemon

# Remove the below comment during code submission on course_scheduling Platform
gradle clean build -x test --no-daemon

# java -jar /tmp/gradle_builds/backend/backend/libs/course_scheduling.jar sample_input/input2.txt

java -jar build/libs/course_scheduling.jar sample_input/input1.txt
