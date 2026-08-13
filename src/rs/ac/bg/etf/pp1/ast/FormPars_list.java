// generated with ast extension for cup
// version 0.8
// 8/2/2026 23:18:25


package rs.ac.bg.etf.pp1.ast;

public class FormPars_list extends FormPars {

    private TypeIdentSquare TypeIdentSquare;

    public FormPars_list (TypeIdentSquare TypeIdentSquare) {
        this.TypeIdentSquare=TypeIdentSquare;
        if(TypeIdentSquare!=null) TypeIdentSquare.setParent(this);
    }

    public TypeIdentSquare getTypeIdentSquare() {
        return TypeIdentSquare;
    }

    public void setTypeIdentSquare(TypeIdentSquare TypeIdentSquare) {
        this.TypeIdentSquare=TypeIdentSquare;
    }

    public void accept(Visitor visitor) {
        visitor.visit(this);
    }

    public void childrenAccept(Visitor visitor) {
        if(TypeIdentSquare!=null) TypeIdentSquare.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(TypeIdentSquare!=null) TypeIdentSquare.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(TypeIdentSquare!=null) TypeIdentSquare.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("FormPars_list(\n");

        if(TypeIdentSquare!=null)
            buffer.append(TypeIdentSquare.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [FormPars_list]");
        return buffer.toString();
    }
}
