#!/usr/bin/env bash
# Compiles and runs every MIT 6.092 assignment, capturing text output to
# results/ and rendering PNG snapshots for the two graphics assignments.
# Requires JDK 21 (javac / java) on PATH.
set -e
cd "$(dirname "$0")"
mkdir -p out results results/a5 results/a6

echo "== Assignment 1: GravityCalculator =="
javac -d out/a1 src/a1_gravity/GravityCalculator.java
java -cp out/a1 GravityCalculator | tee results/a1_gravity_output.txt

echo; echo "== Assignment 2: FooCorporation =="
javac -d out/a2 src/a2_foocorp/FooCorporation.java
java -cp out/a2 FooCorporation | tee results/a2_foocorp_output.txt

echo; echo "== Assignment 3: Marathon =="
javac -d out/a3 src/a3_marathon/Marathon.java
java -cp out/a3 Marathon | tee results/a3_marathon_output.txt

echo; echo "== Assignment 4: Library (Book + Library) =="
javac -d out/a4 src/a4_library/Book.java src/a4_library/Library.java
{ echo "=== Book main ==="; java -cp out/a4 Book; \
  echo; echo "=== Library main ==="; java -cp out/a4 Library; } \
  | tee results/a4_library_output.txt

echo; echo "== Assignment 5: Graphics (headless render) =="
javac -d out/a5 src/a5_graphics/*.java
java -Djava.awt.headless=true -cp out/a5 RenderFrames results/a5

echo; echo "== Assignment 6: Graphics strikes back (headless render) =="
javac -d out/a6 src/a6_graphics2/*.java
java -Djava.awt.headless=true -cp out/a6 RenderFrames results/a6

echo; echo "== Assignment 7: MagicSquares =="
javac -d out/a7 src/a7_magicsquares/MagicSquares.java
java -cp out/a7 MagicSquares | tee results/a7_magicsquares_output.txt

echo; echo "All assignments compiled and run. See results/ for output."
