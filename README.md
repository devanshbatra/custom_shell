# Custom Java Shell

A custom Unix-like shell built in Java that supports built-in commands, external command execution using PATH, redirection, and interactive features like tab completion and command history.

---

## Overview

This project started as an attempt to understand how shells work internally. What began as a simple REPL loop evolved into a functional shell that mimics core behaviors of Unix shells like Bash.

The shell supports:

* Built-in commands (`cd`, `pwd`, `echo`, etc.)
* Execution of external programs via the `PATH` environment variable
* Output redirection (`>`, `1>`, `2>`)
* Interactive input with tab completion and history (using JLine)

---

## Features

### Built-in Commands

* `cd` — change directory (managed internally via shell state)
* `pwd` — print current directory
* `echo` — print text
* `type` — identify command type (builtin or external)

---

### External Command Execution

* Resolves executables using the `PATH` environment variable
* Executes system binaries like `ls`, `cat`, etc.
* Supports passing arguments to commands

---

### Redirection

* `>` and `1>` — redirect standard output
* `2>` — redirect standard error
* Supports file creation, overwrite, and append modes

---

### Interactive Shell (JLine)

* Tab completion:

  * Single match → auto-complete
  * Multiple matches → bell on first tab, suggestions on second tab
* Command history navigation using ↑ ↓ keys
* Custom key bindings for fine-grained control

---

## Key Design Decisions

### 1. Shell Context (State Management)

Instead of relying on JVM properties, the shell maintains its own state:

```java
class ShellContext {
    Path currentDirectory;
    CommandRegistry commandRegistry;
    List<String> history;
}
```

This allows consistent behavior across commands like `cd`, `pwd`, and external executions.

---

### 2. Command Pattern for Built-ins

Built-in commands are implemented using a command pattern:

```java
interface BuiltinCommand {
    String execute(List<String> tokens, ShellContext context);
}
```

Each command (`cd`, `pwd`, etc.) has its own class, making the system modular and extensible.

---

### 3. Command Registry

A registry maps command names to implementations:

```java
Map<String, BuiltinCommand> registry;
```

Execution becomes:

```java
registry.get(command).execute(tokens, shellContext);
```

---

### 4. PATH-Based Resolution

External commands are discovered by iterating over directories in `PATH`, similar to real shells.

---

### 5. JLine Integration

JLine is used for advanced terminal input handling:

* Custom TAB behavior using key bindings
* History management
* Handling of special keys

---

## Tech Stack

* Java
* JLine (for terminal input handling)

---

## How to Run

```bash
./your_program.sh
```

Or compile and run manually:

```bash
javac -d out src/**/*.java
java -cp out shell.Main
```
```

---

## What I Learned

* How shells manage state independently of the OS
* Difference between built-in and external commands
* How the `PATH` environment variable works
* Process execution using Java
* Importance of clean architecture (Command Pattern)
* Complexity of terminal input handling (JLine)

---

## Future Improvements

* Support for pipes (`|`)
* Background processes (`&`)
* Environment variable expansion
* File path autocompletion
* Improved parsing for quotes and escapes

---

## License

This project is for learning purposes and experimentation.

---

## Acknowledgements

Inspired by real Unix shells and built as part of a hands-on learning journey into system design and command-line interfaces.
