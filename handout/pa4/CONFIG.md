
### Directory Structure

    CONFIG.md     this file
    README.md     Your write-up.
    build.sbt     the sbt build definition
    ./src         all source code
    ./test        put your test files in this directory

### Building

**In VS Code (with Metals) or IntelliJ:**

- Open the project folder; the editor imports `build.sbt` automatically
  and rebuilds whenever you save a file.

**In a shell:**

- run `sbt compile` to build everything
- run `sbt test` to run the unit tests
- run `sbt assembly` to build `target/icc.jar` for the test scripts
- run `sbt clean` to remove generated files

### Running

**In VS Code / IntelliJ**: use the `run` code lens on `ic.Compiler`,
or create a Run Configuration with main class `ic.Compiler` and program
arguments like `test/test1.ic`.

**In a shell:** Run:

```
sbt "run test/test1.ic"
```

or, after `sbt assembly`:

```
java -jar target/icc.jar test/test1.ic
```

### Git

**In VS Code / IntelliJ**: both editors have built-in git support.

**In a shell:** Use the standard `git` command as usual.
