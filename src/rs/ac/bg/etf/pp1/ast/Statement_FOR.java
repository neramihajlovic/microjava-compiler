// generated with ast extension for cup
// version 0.8
// 8/2/2026 23:18:25


package rs.ac.bg.etf.pp1.ast;

public class Statement_FOR extends Statement {

    private ForStart ForStart;
    private DesignatorStatementList DesignatorStatementList;
    private CondStart CondStart;
    private ConditionList ConditionList;
    private EndCond EndCond;
    private DesignatorStatementList DesignatorStatementList1;
    private EndSt EndSt;
    private Statement Statement;

    public Statement_FOR (ForStart ForStart, DesignatorStatementList DesignatorStatementList, CondStart CondStart, ConditionList ConditionList, EndCond EndCond, DesignatorStatementList DesignatorStatementList1, EndSt EndSt, Statement Statement) {
        this.ForStart=ForStart;
        if(ForStart!=null) ForStart.setParent(this);
        this.DesignatorStatementList=DesignatorStatementList;
        if(DesignatorStatementList!=null) DesignatorStatementList.setParent(this);
        this.CondStart=CondStart;
        if(CondStart!=null) CondStart.setParent(this);
        this.ConditionList=ConditionList;
        if(ConditionList!=null) ConditionList.setParent(this);
        this.EndCond=EndCond;
        if(EndCond!=null) EndCond.setParent(this);
        this.DesignatorStatementList1=DesignatorStatementList1;
        if(DesignatorStatementList1!=null) DesignatorStatementList1.setParent(this);
        this.EndSt=EndSt;
        if(EndSt!=null) EndSt.setParent(this);
        this.Statement=Statement;
        if(Statement!=null) Statement.setParent(this);
    }

    public ForStart getForStart() {
        return ForStart;
    }

    public void setForStart(ForStart ForStart) {
        this.ForStart=ForStart;
    }

    public DesignatorStatementList getDesignatorStatementList() {
        return DesignatorStatementList;
    }

    public void setDesignatorStatementList(DesignatorStatementList DesignatorStatementList) {
        this.DesignatorStatementList=DesignatorStatementList;
    }

    public CondStart getCondStart() {
        return CondStart;
    }

    public void setCondStart(CondStart CondStart) {
        this.CondStart=CondStart;
    }

    public ConditionList getConditionList() {
        return ConditionList;
    }

    public void setConditionList(ConditionList ConditionList) {
        this.ConditionList=ConditionList;
    }

    public EndCond getEndCond() {
        return EndCond;
    }

    public void setEndCond(EndCond EndCond) {
        this.EndCond=EndCond;
    }

    public DesignatorStatementList getDesignatorStatementList1() {
        return DesignatorStatementList1;
    }

    public void setDesignatorStatementList1(DesignatorStatementList DesignatorStatementList1) {
        this.DesignatorStatementList1=DesignatorStatementList1;
    }

    public EndSt getEndSt() {
        return EndSt;
    }

    public void setEndSt(EndSt EndSt) {
        this.EndSt=EndSt;
    }

    public Statement getStatement() {
        return Statement;
    }

    public void setStatement(Statement Statement) {
        this.Statement=Statement;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(ForStart!=null) ForStart.accept(visitor);
        if(DesignatorStatementList!=null) DesignatorStatementList.accept(visitor);
        if(CondStart!=null) CondStart.accept(visitor);
        if(ConditionList!=null) ConditionList.accept(visitor);
        if(EndCond!=null) EndCond.accept(visitor);
        if(DesignatorStatementList1!=null) DesignatorStatementList1.accept(visitor);
        if(EndSt!=null) EndSt.accept(visitor);
        if(Statement!=null) Statement.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(ForStart!=null) ForStart.traverseTopDown(visitor);
        if(DesignatorStatementList!=null) DesignatorStatementList.traverseTopDown(visitor);
        if(CondStart!=null) CondStart.traverseTopDown(visitor);
        if(ConditionList!=null) ConditionList.traverseTopDown(visitor);
        if(EndCond!=null) EndCond.traverseTopDown(visitor);
        if(DesignatorStatementList1!=null) DesignatorStatementList1.traverseTopDown(visitor);
        if(EndSt!=null) EndSt.traverseTopDown(visitor);
        if(Statement!=null) Statement.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(ForStart!=null) ForStart.traverseBottomUp(visitor);
        if(DesignatorStatementList!=null) DesignatorStatementList.traverseBottomUp(visitor);
        if(CondStart!=null) CondStart.traverseBottomUp(visitor);
        if(ConditionList!=null) ConditionList.traverseBottomUp(visitor);
        if(EndCond!=null) EndCond.traverseBottomUp(visitor);
        if(DesignatorStatementList1!=null) DesignatorStatementList1.traverseBottomUp(visitor);
        if(EndSt!=null) EndSt.traverseBottomUp(visitor);
        if(Statement!=null) Statement.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("Statement_FOR(\n");

        if(ForStart!=null)
            buffer.append(ForStart.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(DesignatorStatementList!=null)
            buffer.append(DesignatorStatementList.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(CondStart!=null)
            buffer.append(CondStart.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(ConditionList!=null)
            buffer.append(ConditionList.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(EndCond!=null)
            buffer.append(EndCond.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(DesignatorStatementList1!=null)
            buffer.append(DesignatorStatementList1.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(EndSt!=null)
            buffer.append(EndSt.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(Statement!=null)
            buffer.append(Statement.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [Statement_FOR]");
        return buffer.toString();
    }
}
