# PA 4 Starter Files

Starter files for PA 4 (dataflow analysis and optimization). See the
PA 4 handout for a full discussion of these classes.

## What's here

- `src/main/scala/ic/dfa/DataFlowAnalysis.scala` — a generic
  iterative dataflow analysis engine, parameterized by the lattice
  value type `T`. Subclass it and define the six abstract methods
  (`isForward`, `boundary`, `top`, `meet`, `equals`, `transfer`) to
  create a new analysis.
- `src/main/scala/ic/cfg/` — `ControlFlowGraph` and `BasicBlock`
  (one instruction per block), including `dotToFile` to dump a
  Graphviz `.dot` rendering of the CFG for debugging
  (`dot -Tpdf < graph.dot > graph.pdf`).
- `src/main/scala/ic/dfa/ReachableAnalysis.scala` — an example
  analysis (block reachability) built on the engine, with a small
  `main` that constructs a CFG by hand and solves the analysis.
- `src/main/scala/ic/dfa/Test.scala` — another tiny hand-built CFG
  exercise of the engine and dot output.
- `src/main/scala/ic/opt/Optimization.scala` — the base class for
  optimizations (apply to each method of a program).
- `src/main/scala/ic/opt/UnReachableCodeElimination.scala` — an
  example optimization skeleton showing how to stage building a CFG,
  running an analysis, and rewriting a method's TAC list.

## CRITICAL: integrating these files into your compiler

These files import *placeholder* types in package `ic.tac`
(`TACInstr`, `TACBinary`, `TACCopy`, `TACComment`, ...) and `ic.ast`
(`Program`, `ClassDecl`, `MethodDecl`). The placeholder `ic/tac` and
`ic/ast` directories (and `ic/Util.scala`) exist in this project
**only so that it compiles standalone** — they are deliberately *not*
shipped in the starter tarball, and they are not a real TAC or AST.

After copying `dfa/`, `cfg/`, and `opt/` into your own compiler you
must adapt them to *your* representation:

1. Re-point every `import ic.tac...` at your own TAC instruction
   types, and rename `TACInstr`/`TACComment`/etc. in the code to
   whatever your base TAC instruction class and comment/no-op
   instruction are called.
2. Re-point the `ic.ast` imports in `opt/` at your own
   `Program`/`ClassDecl`/`MethodDecl` classes, and replace the
   placeholder `getTACList`/`setTACList` calls with however your
   `MethodDecl` stores its TAC list.
3. Replace uses of `ic.Util.debug` with your own debugging support
   (or copy in your compiler's `Util`).
4. `ControlFlowGraph.getBlock` compares instructions with `eq`
   (reference equality) because case-class TAC instructions with the
   same fields are `==`-equal; keep that behavior when adapting.
5. Delete the placeholder files — do not copy `ic/tac` or `ic/ast`
   from this starter into your compiler.

## Building

```
sbt compile
sbt "runMain ic.dfa.ReachableAnalysis"
```

The example `main` writes `orig.dot`, which you can render with
Graphviz as described above.
