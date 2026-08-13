// generated with ast extension for cup
// version 0.8
// 8/2/2026 23:18:25


package rs.ac.bg.etf.pp1.ast;

public class ConstIdentAnother_List extends ConstIdentAnother {

    private ConstIdentAnother ConstIdentAnother;
    private ConstIdent ConstIdent;

    public ConstIdentAnother_List (ConstIdentAnother ConstIdentAnother, ConstIdent ConstIdent) {
        this.ConstIdentAnother=ConstIdentAnother;
        if(ConstIdentAnother!=null) ConstIdentAnother.setParent(this);
        this.ConstIdent=ConstIdent;
        if(ConstIdent!=null) ConstIdent.setParent(this);
    }

    public ConstIdentAnother getConstIdentAnother() {
        return ConstIdentAnother;
    }

    public void setConstIdentAnother(ConstIdentAnother ConstIdentAnother) {
        this.ConstIdentAnother=ConstIdentAnother;
    }

    public ConstIdent getConstIdent() {
        return ConstIdent;
    }

    public void setConstIdent(ConstIdent ConstIdent) {
        this.ConstIdent=ConstIdent;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(ConstIdentAnother!=null) ConstIdentAnother.accept(visitor);
        if(ConstIdent!=null) ConstIdent.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(ConstIdentAnother!=null) ConstIdentAnother.traverseTopDown(visitor);
        if(ConstIdent!=null) ConstIdent.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(ConstIdentAnother!=null) ConstIdentAnother.traverseBottomUp(visitor);
        if(ConstIdent!=null) ConstIdent.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("ConstIdentAnother_List(\n");

        if(ConstIdentAnother!=null)
            buffer.append(ConstIdentAnother.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(ConstIdent!=null)
            buffer.append(ConstIdent.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [ConstIdentAnother_List]");
        return buffer.toString();
    }
}
