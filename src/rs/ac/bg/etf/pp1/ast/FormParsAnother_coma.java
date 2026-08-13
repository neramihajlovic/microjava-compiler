// generated with ast extension for cup
// version 0.8
// 8/2/2026 23:18:25


package rs.ac.bg.etf.pp1.ast;

public class FormParsAnother_coma extends FormParsAnother {

    private FormParsAnother FormParsAnother;
    private TypeIdentSquare TypeIdentSquare;

    public FormParsAnother_coma (FormParsAnother FormParsAnother, TypeIdentSquare TypeIdentSquare) {
        this.FormParsAnother=FormParsAnother;
        if(FormParsAnother!=null) FormParsAnother.setParent(this);
        this.TypeIdentSquare=TypeIdentSquare;
        if(TypeIdentSquare!=null) TypeIdentSquare.setParent(this);
    }

    public FormParsAnother getFormParsAnother() {
        return FormParsAnother;
    }

    public void setFormParsAnother(FormParsAnother FormParsAnother) {
        this.FormParsAnother=FormParsAnother;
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
        if(FormParsAnother!=null) FormParsAnother.accept(visitor);
        if(TypeIdentSquare!=null) TypeIdentSquare.accept(visitor);
    }

    public void traverseTopDown(Visitor visitor) {
        accept(visitor);
        if(FormParsAnother!=null) FormParsAnother.traverseTopDown(visitor);
        if(TypeIdentSquare!=null) TypeIdentSquare.traverseTopDown(visitor);
    }

    public void traverseBottomUp(Visitor visitor) {
        if(FormParsAnother!=null) FormParsAnother.traverseBottomUp(visitor);
        if(TypeIdentSquare!=null) TypeIdentSquare.traverseBottomUp(visitor);
        accept(visitor);
    }

    public String toString(String tab) {
        StringBuffer buffer=new StringBuffer();
        buffer.append(tab);
        buffer.append("FormParsAnother_coma(\n");

        if(FormParsAnother!=null)
            buffer.append(FormParsAnother.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        if(TypeIdentSquare!=null)
            buffer.append(TypeIdentSquare.toString("  "+tab));
        else
            buffer.append(tab+"  null");
        buffer.append("\n");

        buffer.append(tab);
        buffer.append(") [FormParsAnother_coma]");
        return buffer.toString();
    }
}
