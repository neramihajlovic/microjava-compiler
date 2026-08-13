// generated with ast extension for cup
// version 0.8
// 8/2/2026 23:18:25


package rs.ac.bg.etf.pp1.ast;

public class CaseListAnother_case extends CaseListAnother {

    private CaseListAnother CaseListAnother;
    private Integer N2;
    private CaseStart CaseStart;
    private StatementList StatementList;

    public CaseListAnother_case (CaseListAnother CaseListAnother, Integer N2, CaseStart CaseStart, StatementList StatementList) {
        this.CaseListAnother=CaseListAnother;
        if(CaseListAnother!=null) CaseListAnother.setParent(this);
        this.N2=N2;
        this.CaseStart=CaseStart;
        if(CaseStart!=null) CaseStart.setParent(this);
        this.StatementList=StatementList;
        if(StatementList!=null) StatementList.setParent(this);
    }

    public CaseListAnother getCaseListAnother() {
        return CaseListAnother;
    }

    public void setCaseListAnother(CaseListAnother CaseListAnother) {
        this.CaseListAnother=CaseListAnother;
    }

    public Integer getN2() {
        return N2;
    }

    public void setN2(Integer N2) {
        this.N2=N2;
    }

    public CaseStart getCaseStart() {
        return CaseStart;
    }

    public void setCaseStart(CaseStart CaseStart) {
        this.CaseStart=CaseStart;
    }

    public StatementList getStatementList() {
        return StatementList;
    }

    public void setStatementList(StatementList StatementList) {
        this.StatementList=StatementList;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(CaseListAnother!=null) CaseListAnother.accept(visitor);
        if(CaseStart!=null) CaseStart.accept(visitor);
        if(StatementList!=null) StatementList.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(CaseListAnother!=null) CaseListAnother.traverseTopDown(visitor);
        if(CaseStart!=null) CaseStart.traverseTopDown(visitor);
        if(StatementList!=null) StatementList.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(CaseListAnother!=null) CaseListAnother.traverseBottomUp(visitor);
        if(CaseStart!=null) CaseStart.traverseBottomUp(visitor);
        if(StatementList!=null) StatementList.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("CaseListAnother_case(\n");

        if(CaseListAnother!=null)
            buffer.append(CaseListAnother.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(" "+tab+N2);
        buffer.append("\n");

        if(CaseStart!=null)
            buffer.append(CaseStart.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(StatementList!=null)
            buffer.append(StatementList.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [CaseListAnother_case]");
        return buffer.toString();
    }
}
