# Java Programming Masterclass coursework

Archived Java exercise implementations covering control flow, number manipulation, and small algorithmic utilities.

> Status: archived coursework; preserved for reference, not actively maintained.

## Overview

This repository contains Java practice files committed in January 2019 while working through the Java Programming Masterclass for Software Developers course named by the repository. It is a learning archive rather than a package or production application. Most files are small exercise classes with static methods; `Main` only prints a hello-world smoke-test message.

## Contents

| Directory or file | What it contains |
| --- | --- |
| [src/Section 4](src/Section%204/) | Early exercises for equality checks, unit conversion, leap years, decimal comparison, teen-number checks, barking dogs, playing cats, and minutes-to-years conversion. |
| [src](src/) | Later exercises for digit sums, factors, greatest common divisors, prime factors, palindromes, perfect numbers, shared digits, odd-number ranges, number words, and square-star output. |
| [src/Main.java](src/Main.java) | Minimal `Hello World!` smoke-test entry point. |

`.idea/` and the `.iml` files contain historical IDE metadata.

## Quick start

A JDK is required; the commands below were verified with OpenJDK 17. Compile all source files and run the smoke-test entry point:

```bash
mkdir -p build/classes
javac -d build/classes src/*.java "src/Section 4/"*.java
java -cp build/classes Main
# Hello World!
```

Most exercise classes do not have their own `main` method. They are static-method exercises intended to be called from another Java class or a Java shell rather than run as standalone command-line programs.

## Known issues

The code here is kept exactly as it was submitted. These bugs were found during a 2026 review and deliberately **not** fixed in the archived code:

- `NumberToWords` does not print `Zero` correctly for an input of `0`, because zero is not handled before the digits are reversed.

Tested fixes are preserved, unmerged, on the [`fix/number-to-words-zero`](https://github.com/aldridge-fonseca/Java-Programming-Masterclass-for-Software-Developers/tree/fix/number-to-words-zero) branch ([pull request #2](https://github.com/aldridge-fonseca/Java-Programming-Masterclass-for-Software-Developers/pull/2)), if you ever need working versions.

## Limitations

- There is no project build system or automated test suite.
- The repository does not include a complete course curriculum, prompts, or course-provided solution material.
- Most classes are not standalone command-line programs.
- Implementations are preserved as coursework and are not hardened or packaged for reuse.
- No completion certificate, grader output, or measured result is included in the repository.

## Contributing

This repository is preserved for reference and is not actively maintained. Issues or pull requests may not be reviewed.
