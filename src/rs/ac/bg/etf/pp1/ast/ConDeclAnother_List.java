// generated with ast extension for cup
// version 0.8
// 8/2/2026 23:18:25


package rs.ac.bg.etf.pp1.ast;

public class ConDeclAnother_List extends ConDeclAnother {

    private ConDeclAnother ConDeclAnother;
    private ConstDecl ConstDecl;

    public ConDeclAnother_List (ConDeclAnother ConDeclAnother, ConstDecl ConstDecl) {
        this.ConDeclAnother=ConDeclAnother;
        if(ConDeclAnother!=null) ConDeclAnother.setParent(this);
        this.ConstDecl=ConstDecl;
        if(ConstDecl!=null) ConstDecl.setParent(this);
    }

    public ConDeclAnother getConDeclAnother() {
        return ConDeclAnother;
    }

    public void setConDeclAnother(ConDeclAnother ConDeclAnother) {
        this.ConDeclAnother=ConDeclAnother;
    }

    public ConstDecl getConstDecl() {
        return ConstDecl;
    }

    public void setConstDecl(ConstDecl ConstDecl) {
        this.ConstDecl=ConstDecl;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(ConDeclAnother!=null) ConDeclAnother.accept(visitor);
        if(ConstDecl!=null) ConstDecl.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(ConDeclAnother!=null) ConDeclAnother.traverseTopDown(visitor);
        if(ConstDecl!=null) ConstDecl.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(ConDeclAnother!=null) ConDeclAnother.traverseBottomUp(visitor);
        if(ConstDecl!=null) ConstDecl.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("ConDeclAnother_List(\n");

        if(ConDeclAnother!=null)
            buffer.append(ConDeclAnother.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(ConstDecl!=null)
            buffer.append(ConstDecl.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [ConDeclAnother_List]");
        return buffer.toString();
    }
}
