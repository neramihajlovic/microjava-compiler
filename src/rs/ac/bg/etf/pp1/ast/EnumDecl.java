// generated with ast extension for cup
// version 0.8
// 8/2/2026 23:18:25


package rs.ac.bg.etf.pp1.ast;

public class EnumDecl implements SyntaxNode {

    private SyntaxNode parent;
    private int line;
    private EnumName EnumName;
    private ConstIdentAnother ConstIdentAnother;

    public EnumDecl (EnumName EnumName, ConstIdentAnother ConstIdentAnother) {
        this.EnumName=EnumName;
        if(EnumName!=null) EnumName.setParent(this);
        this.ConstIdentAnother=ConstIdentAnother;
        if(ConstIdentAnother!=null) ConstIdentAnother.setParent(this);
    }

    public EnumName getEnumName() {
        return EnumName;
    }

    public void setEnumName(EnumName EnumName) {
        this.EnumName=EnumName;
    }

    public ConstIdentAnother getConstIdentAnother() {
        return ConstIdentAnother;
    }

    public void setConstIdentAnother(ConstIdentAnother ConstIdentAnother) {
        this.ConstIdentAnother=ConstIdentAnother;
    }

    public SyntaxNode getParent() {
        return parent;
    }

    public void setParent(SyntaxNode parent) {
        this.parent=parent;
    }

    public int getLine() {
        return line;
    }

    public void setLine(int line) {
        this.line=line;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(EnumName!=null) EnumName.accept(visitor);
        if(ConstIdentAnother!=null) ConstIdentAnother.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(EnumName!=null) EnumName.traverseTopDown(visitor);
        if(ConstIdentAnother!=null) ConstIdentAnother.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(EnumName!=null) EnumName.traverseBottomUp(visitor);
        if(ConstIdentAnother!=null) ConstIdentAnother.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("EnumDecl(\n");

        if(EnumName!=null)
            buffer.append(EnumName.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(ConstIdentAnother!=null)
            buffer.append(ConstIdentAnother.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [EnumDecl]");
        return buffer.toString();
    }
}
