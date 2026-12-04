# PA 4 Starter Files

Starter files for PA 4 (dataflow analysis and optimization). See the
PA 4 handout for a full discussion of these classes. They are optional:
use any or all of them, or write your own.

## What's here

- `dfa/DataFlowAnalysis.scala` — a generic iterative dataflow analysis
  engine, parameterized by the lattice value type `T`. Subclass it and
  define the six abstract methods (`isForward`, `boundary`, `top`,
  `meet`, `equals`, `transfer`) to create a new analysis.
- `cfg/` — `ControlFlowGraph` and `BasicBlock` (one instruction per
  block), including `dotToFile` to dump a Graphviz `.dot` rendering of
  the CFG for debugging (`dot -Tpdf < graph.dot > graph.pdf`).
- `dfa/ReachableAnalysis.scala` — an example analysis (block
  reachability) built on the engine, with a small `main` that
  constructs a CFG by hand and solves the analysis.
- `dfa/Test.scala` — another tiny hand-built CFG exercise of the
  engine and dot output.
- `opt/Optimization.scala` — the base class for optimizations (apply
  to each method of a program).
- `opt/UnReachableCodeElimination.scala` — an example optimization
  skeleton showing how to stage building a CFG, running an analysis,
  and rewriting a method's TAC list.

## CRITICAL: integrating these files into your compiler

These files are written against *placeholder* names, not your
compiler's: TAC types in package `ic.tac` (`TACInstr`, `TACBinary`,
`TACCopy`, `TACComment`, ...), AST types in `ic.ast` (`Program`,
`ClassDecl`, `MethodDecl`). They will not compile
until you adapt them, so:

1. Copy the three directories into your compiler:
   `cp -r handout/pa4/cfg handout/pa4/dfa handout/pa4/opt src/main/scala/ic/`
   (adjust the destination if your packages live elsewhere).
2. Re-point every `import ic.tac...` at your own TAC instruction
   types, and rename `TACInstr`/`TACComment`/etc. in the code to
   whatever your base TAC instruction class and comment/no-op
   instruction are called.
3. Re-point the `ic.ast` imports in `opt/` at your own
   `Program`/`ClassDecl`/`MethodDecl` classes, and replace the
   placeholder `getTACList`/`setTACList` calls with however your
   `MethodDecl` stores its TAC list.
4. `ControlFlowGraph.getBlock` compares instructions with `eq`
   (reference equality) because case-class TAC instructions with the
   same fields are `==`-equal; keep that behavior when adapting.

(The debugging calls use `ic.Util.debug`, which your project already
has from the PA 2 starter.)

Leave `handout/pa4/` itself alone (it is not part of your build), so
later `git pull upstream main` updates apply cleanly.

## Trying the examples

Once the files compile in your project, run the example analysis from
your project root:

```
sbt "runMain ic.dfa.ReachableAnalysis"
```

It writes `orig.dot`, which you can render with Graphviz as described
above.
