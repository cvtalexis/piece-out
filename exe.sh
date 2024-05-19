#!/usr/bin/env bash
if [ "$1" == "clean" ]; then
    rm -rf build sources.txt
else
    mkdir -p build
    find src/main -name "*.java" > sources.txt
    javac -d build @sources.txt
    mkdir -p build/res
    cp -R src/res/* build/res/
    cd build/
    java main/vue/Game
fi