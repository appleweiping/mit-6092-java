# MIT 6.092 — Introduction to Programming in Java

> Solutions to every assignment of **MIT 6.092 Introduction to Programming in Java**
> (January IAP 2010) — an independent, from-skeleton implementation, part of a
> [csdiy.wiki](https://csdiy.wiki/) full-catalog build. All code compiles with `javac`
> and runs with `java` on JDK 21; every result below was actually produced on this machine.

![status](https://img.shields.io/badge/status-complete-brightgreen)
![language](https://img.shields.io/badge/Java-21-informational)
![license](https://img.shields.io/badge/license-MIT-blue)

## Overview

6.092 is MIT's short IAP course that introduces software engineering using Java: types and
operators, methods and conditionals, loops and arrays, objects and classes, access control,
interfaces, inheritance, exceptions, and file I/O. This repo implements all **seven graded
assignments**. For the assignments that ship an MIT-provided framework (the two graphics
assignments), that framework is imported unchanged as the first commit and only the classes
students are meant to write/modify are implemented on top of it.

## Results (measured on Windows 11, CPU-only, JDK 21.0.7 Temurin)

| # | Assignment | What it does | Result (measured) |
|---|---|---|---|
| 1 | **GravityCalculator** | `x(t)=0.5·a·t²+vi·t+xi` for a 10 s fall | `-490.5 m` (spec-required value; prints `-490.50000000000006`, extra digits are unimportant per the assignment) |
| 2 | **FooCorporation** | Weekly pay with overtime, min-wage & max-hours checks | Emp1 → error (below $8.00); **Emp2 → $414.1** (40·8.20 + 7·8.20·1.5); Emp3 → error (73 > 60 h) |
| 3 | **Marathon** | `findFastest` + `findSecondFastest` over 16 runners | Fastest **John (243)**, second **Kate (265)** |
| 4 | **Library** | `Book` + `Library` rental system; provided `main` unmodified | Output matches the assignment spec byte-for-byte (borrow/already-borrowed/not-in-catalog/return/list) |
| 5 | **Graphics!** | Draw ≥3 shapes + animate 3 `BouncingBox`es via an `ArrayList` | 121 frames rendered offscreen; 3 boxes bounce in different directions (see figure) |
| 6 | **Graphics strikes back!** | `Mover` interface, custom `Star` sprite, one `ArrayList<Mover>` of 2 Bouncers + 2 StraightMovers | 91 frames rendered; 2 shapes bounce, 2 slide off-screen (see figure) |
| 7 | **Magic Squares** | Parse tab-separated square, check rows/cols/diagonals | **Mercury.txt** 8×8 → magic, constant **260**; **Luna.txt** 9×9 → magic, constant **369**; non-magic control correctly rejected |

### Figures (real frames rendered by the actual assignment code)

Assignment 5 — three different shapes plus three bouncing boxes moving in different directions:

![Assignment 5 frame 0](results/a5/a5_frame_000.png)
![Assignment 5 frame 40](results/a5/a5_frame_040.png)

Assignment 6 — a `Rectangle` and a custom `Star` sprite, driven by `Bouncer` and `StraightMover`
through a single `ArrayList<Mover>`:

![Assignment 6 frame 0](results/a6/a6_frame_000.png)
![Assignment 6 frame 30](results/a6/a6_frame_030.png)

## Implemented assignments

- [x] **Assignment 1 — GravityCalculator** — kinematics of a falling object.
- [x] **Assignment 2 — FooCorporation** — payroll with overtime and validation rules.
- [x] **Assignment 3 — Marathon** — arrays + a method returning the index of the minimum.
- [x] **Assignment 4 — Library** — `Book`/`Library` classes, static vs. instance methods, `String.equals`.
- [x] **Assignment 5 — Graphics!** — `java.awt.Graphics` drawing + `ArrayList` animation.
- [x] **Assignment 6 — Graphics strikes back!** — interfaces (`Sprite`, `Mover`), polymorphism, and the optional duplication-reduction refactor (`AbstractMover`).
- [x] **Assignment 7 — Magic Squares** — file I/O, `split("\t")`, `Integer.valueOf`, `IOException`; rows (required) + columns & diagonals (optional).

## Project structure

```
mit-6092-java/
├── data/                      # official magic-square data files (Assignment 7)
│   ├── Mercury.txt            #   8x8 magic square (constant 260)
│   └── Luna.txt               #   9x9 magic square (constant 369)
├── src/
│   ├── a1_gravity/GravityCalculator.java
│   ├── a2_foocorp/FooCorporation.java
│   ├── a3_marathon/Marathon.java
│   ├── a4_library/{Book.java, Library.java}
│   ├── a5_graphics/           # SimpleDraw, BouncingBox (provided) + DrawGraphics (mine) + RenderFrames (test harness)
│   ├── a6_graphics2/          # SimpleDraw, Sprite, Rectangle, Bouncer, StraightMover (provided)
│   │                          #   + Mover, AbstractMover, Star, DrawGraphics (mine) + RenderFrames
│   └── a7_magicsquares/MagicSquares.java
├── results/                   # captured stdout + rendered PNG frames (evidence)
├── run_all.sh                 # compile + run + capture everything
├── LICENSE                    # MIT (covers only the original code in this repo)
└── README.md
```

## How to run

Requires JDK 21 (`javac` / `java` on PATH). Each assignment is in its own package-less
folder, so compile/run per assignment, or use the script.

```bash
# Everything at once (compiles, runs, captures output + renders PNGs):
bash run_all.sh

# Or individually, e.g.:
javac -d out/a1 src/a1_gravity/GravityCalculator.java && java -cp out/a1 GravityCalculator
javac -d out/a2 src/a2_foocorp/FooCorporation.java     && java -cp out/a2 FooCorporation
javac -d out/a3 src/a3_marathon/Marathon.java          && java -cp out/a3 Marathon
javac -d out/a4 src/a4_library/*.java                  && java -cp out/a4 Library
javac -d out/a7 src/a7_magicsquares/MagicSquares.java  && java -cp out/a7 MagicSquares

# The two graphics assignments open a Swing window when run normally:
javac -d out/a5 src/a5_graphics/*.java  && java -cp out/a5 SimpleDraw
javac -d out/a6 src/a6_graphics2/*.java && java -cp out/a6 SimpleDraw
# ...or render frames headlessly (no window), as run_all.sh does:
java -Djava.awt.headless=true -cp out/a5 RenderFrames results/a5
```

## Verification

There is no autograder for 6.092; each assignment specifies an expected output or a
verifiable property, and every one was checked with a real run:

- **A1** prints the spec's required `-490.5 m`.
- **A2** reproduces the three documented cases (two errors + `$414.1`).
- **A3** returns John (243) and Kate (265), the true two lowest times.
- **A4** uses the assignment's own `main` **unmodified** and its output matches the spec
  line-for-line (see `results/a4_library_output.txt`).
- **A5 / A6** are Swing programs; a headless `RenderFrames` harness (not part of the
  submission) drives the real `DrawGraphics` scene offscreen and saves PNG frames, proving
  the shapes draw and the boxes/sprites move (`results/a5`, `results/a6`).
- **A7** confirms Mercury.txt (260) and Luna.txt (369) are magic across rows, columns and
  both diagonals, and a deliberately non-magic 3×3 control is correctly rejected — so the
  passes are genuine, not vacuous.

Captured stdout for A1–A4 and A7 lives in `results/*.txt`.

## Tech stack

Java 21 (Temurin), `java.awt`/`javax.swing` for the graphics assignments,
`java.io.BufferedReader`/`FileReader` for file I/O. No third-party dependencies.

## Key ideas / what I learned

- Primitive types, expressions, and how floating-point printing differs from the exact value.
- Methods, parameters, conditionals, and building a computation up one rule at a time.
- Arrays and a "return the index of the extremum" pattern reused to find the runner-up.
- Objects vs. classes, and the distinction between **static** (shared: library hours) and
  **instance** (per-object: address, catalog) members; comparing strings with `.equals`.
- Using someone else's framework by only touching the class you own; `ArrayList` for
  collections of drawable objects.
- **Interfaces and polymorphism**: `Sprite` decouples *what a shape looks like* from *how it
  moves*, and a `Mover` interface lets one `ArrayList<Mover>` hold mixed movement strategies;
  common code is lifted into an `AbstractMover` base to remove duplication.
- File I/O: reading line by line, splitting on tabs, parsing integers, and handling `IOException`.

## Credits & license

Based on the assignments of **MIT 6.092 Introduction to Programming in Java** (January IAP
2010) by Evan Jones, Adam Marcus, and Eugene Wu, published on
[MIT OpenCourseWare](https://ocw.mit.edu/courses/6-092-introduction-to-programming-in-java-january-iap-2010/).
Course materials © MIT OCW, used under their Terms of Use. The `Mercury.txt` / `Luna.txt`
data files and the MIT-provided graphics framework classes originate from the course. This
repository is an independent educational reimplementation; the original code written here
(the assignment solutions, the custom `Star`/`Mover`/`AbstractMover`, and the test harnesses)
is released under the [MIT License](LICENSE).
