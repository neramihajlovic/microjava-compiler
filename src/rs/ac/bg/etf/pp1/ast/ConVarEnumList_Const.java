// generated with ast extension for cup
// version 0.8
// 8/2/2026 23:18:25


package rs.ac.bg.etf.pp1.ast;

public class ConVarEnumList_Const extends ConVarEnumList {

    private ConVarEnumList ConVarEnumList;
    private ConstDeclList ConstDeclList;

    public ConVarEnumList_Const (ConVarEnumList ConVarEnumList, ConstDeclList ConstDeclList) {
        this.ConVarEnumList=ConVarEnumList;
        if(ConVarEnumList!=null) ConVarEnumList.setParent(this);
        this.ConstDeclList=ConstDeclList;
        if(ConstDeclList!=null) ConstDeclList.setParent(this);
    }

    public ConVarEnumList getConVarEnumList() {
        return ConVarEnumList;
    }

    public void setConVarEnumList(ConVarEnumList ConVarEnumList) {
        this.ConVarEnumList=ConVarEnumList;
    }

    public ConstDeclList getConstDeclList() {
        return ConstDeclList;
    }

    public void setConstDeclList(ConstDeclList ConstDeclList) {
        this.ConstDeclList=ConstDeclList;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(ConVarEnumList!=null) ConVarEnumList.accept(visitor);
        if(ConstDeclList!=null) ConstDeclList.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(ConVarEnumList!=null) ConVarEnumList.traverseTopDown(visitor);
        if(ConstDeclList!=null) ConstDeclList.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(ConVarEnumList!=null) ConVarEnumList.traverseBottomUp(visitor);
        if(ConstDeclList!=null) ConstDeclList.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("ConVarEnumList_Const(\n");

        if(ConVarEnumList!=null)
            buffer.append(ConVarEnumList.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(ConstDeclList!=null)
            buffer.append(ConstDeclList.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [ConVarEnumList_Const]");
        return buffer.toString();
    }
}
