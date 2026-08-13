// generated with ast extension for cup
// version 0.8
// 8/2/2026 23:18:25


package rs.ac.bg.etf.pp1.ast;

public class VarDeclAnother_List extends VarDeclAnother {

    private VarDeclAnother VarDeclAnother;
    private VarDecl VarDecl;

    public VarDeclAnother_List (VarDeclAnother VarDeclAnother, VarDecl VarDecl) {
        this.VarDeclAnother=VarDeclAnother;
        if(VarDeclAnother!=null) VarDeclAnother.setParent(this);
        this.VarDecl=VarDecl;
        if(VarDecl!=null) VarDecl.setParent(this);
    }

    public VarDeclAnother getVarDeclAnother() {
        return VarDeclAnother;
    }

    public void setVarDeclAnother(VarDeclAnother VarDeclAnother) {
        this.VarDeclAnother=VarDeclAnother;
    }

    public VarDecl getVarDecl() {
        return VarDecl;
    }

    public void setVarDecl(VarDecl VarDecl) {
        this.VarDecl=VarDecl;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(VarDeclAnother!=null) VarDeclAnother.accept(visitor);
        if(VarDecl!=null) VarDecl.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(VarDeclAnother!=null) VarDeclAnother.traverseTopDown(visitor);
        if(VarDecl!=null) VarDecl.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(VarDeclAnother!=null) VarDeclAnother.traverseBottomUp(visitor);
        if(VarDecl!=null) VarDecl.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("VarDeclAnother_List(\n");

        if(VarDeclAnother!=null)
            buffer.append(VarDeclAnother.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(VarDecl!=null)
            buffer.append(VarDecl.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [VarDeclAnother_List]");
        return buffer.toString();
    }
}
