// generated with ast extension for cup
// version 0.8
// 8/2/2026 23:18:25


package rs.ac.bg.etf.pp1.ast;

public class VarDeclListTwo_list extends VarDeclListTwo {

    private VarDeclListTwo VarDeclListTwo;
    private VarDeclList VarDeclList;

    public VarDeclListTwo_list (VarDeclListTwo VarDeclListTwo, VarDeclList VarDeclList) {
        this.VarDeclListTwo=VarDeclListTwo;
        if(VarDeclListTwo!=null) VarDeclListTwo.setParent(this);
        this.VarDeclList=VarDeclList;
        if(VarDeclList!=null) VarDeclList.setParent(this);
    }

    public VarDeclListTwo getVarDeclListTwo() {
        return VarDeclListTwo;
    }

    public void setVarDeclListTwo(VarDeclListTwo VarDeclListTwo) {
        this.VarDeclListTwo=VarDeclListTwo;
    }

    public VarDeclList getVarDeclList() {
        return VarDeclList;
    }

    public void setVarDeclList(VarDeclList VarDeclList) {
        this.VarDeclList=VarDeclList;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(VarDeclListTwo!=null) VarDeclListTwo.accept(visitor);
        if(VarDeclList!=null) VarDeclList.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(VarDeclListTwo!=null) VarDeclListTwo.traverseTopDown(visitor);
        if(VarDeclList!=null) VarDeclList.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(VarDeclListTwo!=null) VarDeclListTwo.traverseBottomUp(visitor);
        if(VarDeclList!=null) VarDeclList.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("VarDeclListTwo_list(\n");

        if(VarDeclListTwo!=null)
            buffer.append(VarDeclListTwo.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(VarDeclList!=null)
            buffer.append(VarDeclList.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [VarDeclListTwo_list]");
        return buffer.toString();
    }
}
