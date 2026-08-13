package rs.ac.bg.etf.pp1;


import java.util.ArrayList;
import java.util.List;
import java.util.Stack;


import rs.ac.bg.etf.pp1.ast.*;
import rs.etf.pp1.symboltable.concepts.Struct;

public class ActParListCounter extends VisitorAdaptor {

	List<Struct> finalnalistaActPars=new ArrayList<Struct>();
	
	Stack<List<Struct>> stek=new Stack<List<Struct>>();
	
	@Override
	public void visit(ActParsListDodatno actParsListDodatno) {
		stek.push(new ArrayList<Struct>());
	}
	@Override
	public void visit(ActPars actPars) {
		stek.peek().add(actPars.getExpr().struct);
	}
	
	@Override
	public void visit(ActParsList_A actParsList_A) {
		finalnalistaActPars=stek.pop();
	}
	
	@Override
	public void visit(ActParsList_e actParsList_e) {
		finalnalistaActPars=stek.pop();
	}
	
	
}
