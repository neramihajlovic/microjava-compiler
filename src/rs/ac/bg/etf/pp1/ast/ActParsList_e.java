// generated with ast extension for cup
// version 0.8
// 8/2/2026 23:18:25


package rs.ac.bg.etf.pp1.ast;

public class ActParsList_e extends ActParsList {

    private ActParsListDodatno ActParsListDodatno;

    public ActParsList_e (ActParsListDodatno ActParsListDodatno) {
        this.ActParsListDodatno=ActParsListDodatno;
        if(ActParsListDodatno!=null) ActParsListDodatno.setParent(this);
    }

    public ActParsListDodatno getActParsListDodatno() {
        return ActParsListDodatno;
    }

    public void setActParsListDodatno(ActParsListDodatno ActParsListDodatno) {
        this.ActParsListDodatno=ActParsListDodatno;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(ActParsListDodatno!=null) ActParsListDodatno.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(ActParsListDodatno!=null) ActParsListDodatno.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(ActParsListDodatno!=null) ActParsListDodatno.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("ActParsList_e(\n");

        if(ActParsListDodatno!=null)
            buffer.append(ActParsListDodatno.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [ActParsList_e]");
        return buffer.toString();
    }
}
