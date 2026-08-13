// generated with ast extension for cup
// version 0.8
// 8/2/2026 23:18:25


package rs.ac.bg.etf.pp1.ast;

public class ActParsList_A extends ActParsList {

    private ActParsListDodatno ActParsListDodatno;
    private ActPars ActPars;
    private ActParsAnother ActParsAnother;

    public ActParsList_A (ActParsListDodatno ActParsListDodatno, ActPars ActPars, ActParsAnother ActParsAnother) {
        this.ActParsListDodatno=ActParsListDodatno;
        if(ActParsListDodatno!=null) ActParsListDodatno.setParent(this);
        this.ActPars=ActPars;
        if(ActPars!=null) ActPars.setParent(this);
        this.ActParsAnother=ActParsAnother;
        if(ActParsAnother!=null) ActParsAnother.setParent(this);
    }

    public ActParsListDodatno getActParsListDodatno() {
        return ActParsListDodatno;
    }

    public void setActParsListDodatno(ActParsListDodatno ActParsListDodatno) {
        this.ActParsListDodatno=ActParsListDodatno;
    }

    public ActPars getActPars() {
        return ActPars;
    }

    public void setActPars(ActPars ActPars) {
        this.ActPars=ActPars;
    }

    public ActParsAnother getActParsAnother() {
        return ActParsAnother;
    }

    public void setActParsAnother(ActParsAnother ActParsAnother) {
        this.ActParsAnother=ActParsAnother;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(ActParsListDodatno!=null) ActParsListDodatno.accept(visitor);
        if(ActPars!=null) ActPars.accept(visitor);
        if(ActParsAnother!=null) ActParsAnother.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(ActParsListDodatno!=null) ActParsListDodatno.traverseTopDown(visitor);
        if(ActPars!=null) ActPars.traverseTopDown(visitor);
        if(ActParsAnother!=null) ActParsAnother.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(ActParsListDodatno!=null) ActParsListDodatno.traverseBottomUp(visitor);
        if(ActPars!=null) ActPars.traverseBottomUp(visitor);
        if(ActParsAnother!=null) ActParsAnother.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("ActParsList_A(\n");

        if(ActParsListDodatno!=null)
            buffer.append(ActParsListDodatno.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(ActPars!=null)
            buffer.append(ActPars.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(ActParsAnother!=null)
            buffer.append(ActParsAnother.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [ActParsList_A]");
        return buffer.toString();
    }
}
