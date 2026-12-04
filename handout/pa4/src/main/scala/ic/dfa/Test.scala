package ic.dfa;

import ic.cfg.ControlFlowGraph
import ic.tac.TACInstr
import ic.tac.TACComment

/*
 * A very simple test of the cfg and dfa packages.  This program
 * builds a small graph, generates the dot file for it, and then runs
 * the reachability analysis.  Block t4 should be unreachable.
 */
object Test {
    def main(s : Array[String]) = {
        ic.Util.debug = true;
        val cfg = new ControlFlowGraph();

        val enterBlock = cfg.newBlock(new TACComment("enter"));
        cfg.setEnter(enterBlock);
        val exitBlock = cfg.newBlock(new TACComment("exit"));
        cfg.setExit(exitBlock);

        val t1 = cfg.newBlock(new TACComment("t1"));
        val t2 = cfg.newBlock(new TACComment("t2"));
        val t4 = cfg.newBlock(new TACComment("t4"));
        val t3 = cfg.newBlock(new TACComment("t3"));

        enterBlock.addEdge(t3);
        t3.addEdge(t2);
        t2.addEdge(t1);
        t4.addEdge(t1);
        t1.addEdge(exitBlock);

        cfg.dotToFile("a.dot");

        val d = new ReachableAnalysis(cfg);
        d.solve();
        println(d);
    }
}
