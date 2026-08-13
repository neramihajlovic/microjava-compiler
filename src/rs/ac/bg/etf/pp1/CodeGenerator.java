package rs.ac.bg.etf.pp1;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

import rs.ac.bg.etf.pp1.ast.*;
import rs.etf.pp1.mj.runtime.Code;
import rs.etf.pp1.symboltable.Tab;
import rs.etf.pp1.symboltable.concepts.Obj;
import rs.etf.pp1.symboltable.concepts.Struct;

public class CodeGenerator extends VisitorAdaptor {

	private Stack<List<Integer>> activeBreakLists = new Stack<>();
	Obj currentMethod;
//	private boolean returnHappend = false;
//	private boolean errorDetected = false;

//    public boolean isErrorDetected() {
//        return errorDetected;
//    }
    
	public CodeGenerator() {
		Obj ordMethods=Tab.find("ord");
		Obj chrMethods=Tab.find("chr");
		ordMethods.setAdr(Code.pc);
		chrMethods.setAdr(Code.pc);
		Code.put(Code.enter);
		Code.put(1);
		Code.put(1);
		Code.put(Code.load_n);
		Code.put(Code.exit);
		Code.put(Code.return_);
		
		Obj lenMethods=Tab.find("len");
		lenMethods.setAdr(Code.pc);
		Code.put(Code.enter);
		Code.put(1);
		Code.put(1);
		Code.put(Code.load_n);
		Code.put(Code.arraylength);
		Code.put(Code.exit);
		Code.put(Code.return_);
	}
	
	private int mainPc=0;
	public int getMainPc() {
		// TODO Auto-generated method stub
		return mainPc;
	}


	//TypeVoid ::= 	(TypeVoid_Type) Type IDENT
	@Override
	public void visit(TypeVoid_Type typeVoid_Type) {
		currentMethod = typeVoid_Type.obj;
		typeVoid_Type.obj.setAdr(Code.pc);
		Code.put(Code.enter);
		Code.put(typeVoid_Type.obj.getLevel()); //b1
		Code.put(typeVoid_Type.obj.getLocalSymbols().size()); //b2
	}
	
	//(TypeVoid_Void) VOID IDENT
	@Override
	public void visit(TypeVoid_Void typeVoid_Void) {
		currentMethod = typeVoid_Void.obj;
		typeVoid_Void.obj.setAdr(Code.pc);
		if(typeVoid_Void.getI1().equals("main")) {
			this.mainPc=Code.pc;
		}
		Code.put(Code.enter);
		Code.put(typeVoid_Void.obj.getLevel()); //b1
		Code.put(typeVoid_Void.obj.getLocalSymbols().size()); //b2
	}
	
	//MethodDecl ::= (MethodDecl) TypeVoid OPENROUND FormList CLOSEROUND VarDeclListTwo OPENCURLY StatementList CLOSECURLY;
	@Override
	public void visit(MethodDecl methodDecl) {
		if (currentMethod.getType() != Tab.noType) {
	        Code.put(Code.trap);
	        Code.put(1);
//			System.err.println("Greska: Metoda '" + currentMethod.getName() +  "' na liniji " + methodDecl.getLine() + " nema return naredbu!");
//	        errorDetected = true;
		}else {
			Code.put(Code.exit);
			Code.put(Code.return_);
		}

//		returnHappend = false; 
//	    currentMethod = null;

	}
	
	/*(Statement_PRINT) PRINT OPENROUND Expr NumberList CLOSEROUND SEMI*/
	@Override
	public void visit(Statement_PRINT statement_PRINT) {
		Code.loadConst(broj);
		if(statement_PRINT.getExpr().struct.equals(Tab.charType)) {
			Code.put(Code.bprint);
		}else{
			Code.put(Code.print);
		}
		broj = 0;

	}
	
	//(Factor_FuncCall) Designator OPENROUND ActParsList CLOSEROUND
	//poziv funkcije koja je vec definisana tako sto napravimo pomeraj
	@Override
	public void visit(Factor_FuncCall factor_FuncCall) {
		int offset= factor_FuncCall.getDesignator().obj.getAdr()-Code.pc;
		
		Code.put(Code.call);
		Code.put2(offset);
		
	}
	
	//(Factor_NewArray) NEW Type OPENSQUARE Expr CLOSESQUARE
	@Override
	public void visit(Factor_NewArray factor_NewArray) {
		Code.put(Code.newarray);
		if (factor_NewArray.getType().struct.equals(Tab.charType)) {
			Code.put(0);
		} else {
			Code.put(1);
		}
	}
	
	//(Factor_Num) NUMBER
	@Override
	public void visit(Factor_Num factor_Num) {
		Code.loadConst(factor_Num.getN1());

	}
	
	//(Factor_Char) CHARACTER
	@Override
	public void visit(Factor_Char factor_Char) {
		Code.loadConst(factor_Char.getC1());

	}
	
	//(Factor_Bool) BOOL
	@Override
	public void visit(Factor_Bool factor_Bool) {
		Code.loadConst(factor_Bool.getB1());

	}
		
	private int broj;
	
	//NumberList ::= (NumberList_COMA) COMA NUMBER
	@Override
	public void visit(NumberList_COMA numberList_COMA) {
		broj=numberList_COMA.getN1();
	}
	
	//(NumberList_e) /* epsilon */
	@Override
	public void visit(NumberList_e numberList_e) {
		broj=0;
	}
	
	
	//AddopTermList ::= 	(AddopTermList_list) AddopTermList Addop Term
	@Override
	public void visit(AddopTermList_list addopTermList_list) {
		if(addopTermList_list.getAddop() instanceof Addop_1) {
			Code.put(Code.add);
		}else if(addopTermList_list.getAddop() instanceof Addop_2) {
			Code.put(Code.sub);
		}
	}
	
	//(Term_m) Term Mulop Factor
	@Override
	public void visit(Term_m term_m) {
		if(term_m.getMulop() instanceof Mulop_1) {
			Code.put(Code.mul);
		}else if(term_m.getMulop() instanceof Mulop_2) {
			Code.put(Code.div);
		}else if(term_m.getMulop() instanceof Mulop_3) {
			Code.put(Code.rem);
		}
	}
	
	//DesignatorName ::= (DesignatorName) IDENT;
	@Override
	public void visit(DesignatorName designatorName) {
		if (designatorName.obj.getType().getKind() == Struct.Array) {
	        Code.load(designatorName.obj);
	    }
	}
	
	
	//Factor ::= (Factor) Unary FactorReal;
	//ako je dodat minus preko Unary_m
	@Override
	public void visit(Factor factor) {
		if(factor.getUnary() instanceof Unary_m) {
			Code.put(Code.neg);
		}
	}
	
	//DesignatorStatement ::= (DesignatorOperation_EQ) Designator Assingop Expr
	//dodeljivanje vrednosti promenljivoj
	@Override
	public void visit(DesignatorOperation_EQ designatorOperation_EQ) {
		Code.store(designatorOperation_EQ.getDesignator().obj);
	}


	//FactorReal ::= (Factor_Designator) Designator
	//samo stavljanje promenljive na stek
	@Override
	public void visit(Factor_Designator factor_Designator) {
	    Designator d = factor_Designator.getDesignator();
	    Obj obj = d.obj;
	    
	    if (obj.getKind() == Obj.Elem) {
	        Code.put(obj.getType() == Tab.charType ? Code.baload : Code.aload);
	    } 
	    else if (d instanceof Designato_len) {
	    } 
	    else {
	        Code.load(obj); 
	    }
	}
	
	//(DesignatorOperation_INC)Designator INC
	@Override
	public void visit(DesignatorOperation_INC designatorOperation_INC) {
		if(designatorOperation_INC.getDesignator().obj.getKind() == Obj.Elem) {
			Code.put(Code.dup2);
		}
		Code.load(designatorOperation_INC.getDesignator().obj);
		Code.loadConst(1);
		Code.put(Code.add);
		Code.store(designatorOperation_INC.getDesignator().obj);
		
	}
	
	//(DesignatorOperation_DEC)Designator DEC
	@Override
	public void visit(DesignatorOperation_DEC designatorOperation_DEC) {
		if(designatorOperation_DEC.getDesignator().obj.getKind() == Obj.Elem) {
			Code.put(Code.dup2);
		}
		Code.load(designatorOperation_DEC.getDesignator().obj);
		Code.loadConst(1);
		Code.put(Code.sub);
		Code.store(designatorOperation_DEC.getDesignator().obj);
		
	}
	
	//(Statement_RET1) RETURN SEMI
	@Override
	public void visit(Statement_RET1 statement_RET1) {
//		returnHappend = true;
//		if (currentMethod.getType() != Tab.noType) {
//	        System.err.println("Greska: Metoda koja nije void mora imati povratnu vrednost!");
//	        errorDetected = true;
//		}
		Code.put(Code.exit);
		Code.put(Code.return_);
		
	}
	//(Statement_RET) RETURN Expr SEMI
	@Override
	public void visit(Statement_RET statement_RET) {
//		returnHappend = true;
//		if (currentMethod.getType() == Tab.noType) {
//			
//	        System.err.println("Greska: Void metoda ne sme vracati vrednost!");
//	        errorDetected = true;
//		} 
//	    else if (!statement_RET.getExpr().struct.assignableTo(currentMethod.getType())) {
//	        System.err.println("Greska: Tip izraza u return-u nije kompatibilan sa tipom metode!");
//	        errorDetected = true;
//	    }
		Code.put(Code.exit);
		Code.put(Code.return_);
		
	}
	
	//(Statement_READ) READ OPENROUND Designator CLOSEROUND SEMI
	@Override
	public void visit(Statement_READ statement_READ) {
		if(statement_READ.getDesignator().obj.getType().equals(Tab.charType)) {
			Code.put(Code.bread);
		}else {
			Code.put(Code.read);
		}
		Code.store(statement_READ.getDesignator().obj);
		
	}
	
	//(Designato_len) DesignatorName DOT LENGTH
	@Override
	public void visit(Designato_len designato_len) {
		Code.put(Code.arraylength);
		
	}
	
	
	//(DesignatorOperation_LIST)Designator OPENROUND ActParsList CLOSEROUND
	//poziv funkcije, racunamo offset
	@Override
	public void visit(DesignatorOperation_LIST designatorOperation_LIST) {
		int offset= designatorOperation_LIST.getDesignator().obj.getAdr()-Code.pc;
		
		Code.put(Code.call);
		Code.put2(offset);
		
		if(designatorOperation_LIST.getDesignator().obj.getType() != Tab.noType) {
			Code.put(Code.pop);
		}
		
	}
	
	//skokovi
	//IF
	
	private int vratiOperaciju(Relop relop) {
		if(relop instanceof Relop_1) {
			return Code.eq;
		}else if(relop instanceof Relop_2) {
			return Code.ne;
		}else if(relop instanceof Relop_3) {
			return Code.gt;
		}else if(relop instanceof Relop_4) {
			return Code.ge;
		}else if(relop instanceof Relop_5) {
			return Code.lt;
		}else if(relop instanceof Relop_6) {
			return Code.le;
		}else return 0;
	}
	
	private Stack<List<Integer>> orTrueJumps = new Stack<>(); 
	private Stack<List<Integer>> condFalseJumps = new Stack<>();
	private Stack<Integer> exitIf = new Stack<>();
	boolean insideFor=false;
	
	
	//StatementElse ::=(StatementElse_else) ELSE ElseStart Statement
	//kada se zavrsio ceo else popravi gde je trebalo da iskoci ako nije bio tacan uslov
	@Override
	public void visit(StatementElse_else statementElse_else) { 
		
		for (int addr : condFalseJumps.peek()) {
	        Code.fixup(addr);
	    }
	    condFalseJumps.peek().clear();
	}
	
	
	@Override
	public void visit(Statement_IF statementIf) {
	    
		if (statementIf.getStatementElse() instanceof StatementElse_else) {
	        if (!exitIf.isEmpty()) {
	            Code.fixup(exitIf.pop());
	        }
	    }
		
		
		for (int addr : condFalseJumps.peek()) {
	        Code.fixup(addr);
	    }
	    
	    orTrueJumps.pop();
	    condFalseJumps.pop();
	}
	

	@Override
	public void visit(ElseStart elseStart) {
	    Code.putJump(0);
	    exitIf.push(Code.pc - 2);
	    
	    for (int addr : condFalseJumps.peek()) {
	        Code.fixup(addr);
	    }
	    condFalseJumps.peek().clear();
	}
	
	@Override
	public void visit(IfStart ifStart) {
	    orTrueJumps.push(new ArrayList<>());
	    condFalseJumps.push(new ArrayList<>());
	}
	
	
	//SWITCH
	//(Statement_SWITCH) SwitchStart SWITCH OPENROUND Expr CLOSEROUND OPENCURLY CaseList CLOSECURLY
	
	private Stack<Integer> switchSkok = new Stack<>();
	private Stack<List<Integer>> switchCaseVrednosti = new Stack<>();
	private Stack<List<Integer>> switchCaseAdreseTela = new Stack<>();
	
	@Override
	public void visit(SwitchStart switchStart) {
		switchCaseVrednosti.push(new ArrayList<>());
	    switchCaseAdreseTela.push(new ArrayList<>());
	    activeBreakLists.push(new ArrayList<>());
	}
	
	@Override
	public void visit(ExprEnd exprEnd) {
	    Code.putJump(0); 
	    switchSkok.push(Code.pc - 2);
	}

	@Override
	public void visit(CaseStart caseStart) {
	    int value = 0;
	    if (caseStart.getParent() instanceof CaseList_case) {
	        value = ((CaseList_case)caseStart.getParent()).getN2();
	    } else if (caseStart.getParent() instanceof CaseListAnother_case) {
	        value = ((CaseListAnother_case)caseStart.getParent()).getN2();
	    }
	    
	    switchCaseVrednosti.peek().add(value);
	    switchCaseAdreseTela.peek().add(Code.pc);
	}

	
	@Override
	public void visit(Statement_BREAK statement_break) {
	    if (!activeBreakLists.isEmpty()) {
	    	Code.putJump(0);
	        activeBreakLists.peek().add(Code.pc - 2);
	    }
	    
	}

	@Override
	public void visit(Statement_SWITCH statement_switch) {
	    Code.putJump(0);
	    
	    int adrPreskociDispatcher = Code.pc - 2;

	    Code.fixup(switchSkok.pop());

	    List<Integer> vrednosti = switchCaseVrednosti.pop();
	    List<Integer> adrese = switchCaseAdreseTela.pop();


	    for (int i = 0; i < vrednosti.size(); i++) {
	        Code.put(Code.dup);          
	        Code.loadConst(vrednosti.get(i));
	        Code.putFalseJump(Code.eq, 0); 
	        int adrSledeciCheck = Code.pc - 2;

	        Code.put(Code.pop);         
	        Code.putJump(adrese.get(i)); 

	        Code.fixup(adrSledeciCheck);
	    }

	    Code.put(Code.pop);

	    Code.fixup(adrPreskociDispatcher);
	    
	    if (!activeBreakLists.isEmpty()) {
	        List<Integer> breaks = activeBreakLists.pop();
	        for (int adr : breaks) {
	            Code.fixup(adr);
	        }
	    }
	}
	
	//FOR
	//(Statement_FOR) ForStart FOR OPENROUND DesignatorStatementList SEMI ConditionList SEMI DesignatorStatementList CLOSEROUND Statement

	private Stack<Integer> forUslovAdr = new Stack<>();      
	private Stack<Integer> forInkrementAdr = new Stack<>();  
	private Stack<Integer> skokNaTeloPetlje = new Stack<>(); 
	private Stack<List<Integer>> forCondFalseJumps = new Stack<>();

	@Override
	public void visit(ForStart forStart) {
		orTrueJumps.push(new ArrayList<>());
	    forCondFalseJumps.push(new ArrayList<>()); 
	    activeBreakLists.push(new ArrayList<>());
	}
	
	@Override
	public void visit(CondStart condStart) {
		insideFor=true;
		forUslovAdr.push(Code.pc); 
	}
	
	@Override
	public void visit(EndCond endCond) {
		Code.putJump(0);
	    skokNaTeloPetlje.push(Code.pc - 2); 
	    forInkrementAdr.push(Code.pc);
	    insideFor=false;
	}

	@Override
	public void visit(EndSt endSt) {
		Code.putJump(forUslovAdr.peek());
	    
	    Code.fixup(skokNaTeloPetlje.pop());
	}

	@Override
	public void visit(Statement_FOR statement_for) {
	    Code.putJump(forInkrementAdr.pop()); 
	    
	    if (!forCondFalseJumps.isEmpty()) {
	        List<Integer> falseJumps = forCondFalseJumps.pop();
	        for (int adr : falseJumps) {
	            Code.fixup(adr);
	        }
	    }

	    if (!activeBreakLists.isEmpty()) {
	        List<Integer> breaks = activeBreakLists.pop();
	        for (int adr : breaks) {
	            Code.fixup(adr);
	        }
	    }
	    
	    orTrueJumps.pop();
	    forUslovAdr.pop();
	}
	
	@Override
	public void visit(Statement_CONT statement_cont) {
	    if (!forInkrementAdr.isEmpty()) {
	        Code.putJump(forInkrementAdr.peek());
	    }
	}
	
	//TERNARNI 
	
	private Stack<Integer> ternaryEndJumps = new Stack<>();
	
	@Override
	public void visit(TernarySeparate ternarySeparate) {
		
		Code.putJump(0);
	    ternaryEndJumps.push(Code.pc - 2);


	    if (!condFalseJumps.isEmpty()) {
	        List<Integer> falseJumps = condFalseJumps.pop();
	        for (int adr : falseJumps) {
	            Code.fixup(adr);
	        }
	    }
	    
	    if (!orTrueJumps.isEmpty()) orTrueJumps.pop();
	}
	
	@Override
	public void visit(Expr_q expr_q) {

		if (!ternaryEndJumps.isEmpty()) {
	        Code.fixup(ternaryEndJumps.pop());
	    }
	}

	//CONDITION/USLOVI
	
	@Override
	public void visit(CondFact_simple condFact_simple) {
	    Code.loadConst(0);
	    Code.putFalseJump(Code.ne, 0); 
	    if (condFalseJumps.isEmpty()) {
	        condFalseJumps.push(new ArrayList<>());
	    }
	    if (orTrueJumps.isEmpty()) {
	        orTrueJumps.push(new ArrayList<>());
	    }
	    if (insideFor) {
	        forCondFalseJumps.peek().add(Code.pc - 2);
	    } else {
	        condFalseJumps.peek().add(Code.pc - 2);
	    }
	}
	
	@Override
	public void visit(CondFact_rel condFact_rel) {
		Code.putFalseJump(vratiOperaciju(condFact_rel.getRelop()), 0);
		if (condFalseJumps.isEmpty()) {
	        condFalseJumps.push(new ArrayList<>());
	    }
	    if (orTrueJumps.isEmpty()) {
	        orTrueJumps.push(new ArrayList<>());
	    }
		if (insideFor) {
	        forCondFalseJumps.peek().add(Code.pc - 2);
	    } else {
	        condFalseJumps.peek().add(Code.pc - 2);
	    }
	}
	
	@Override
	public void visit(OrStart orStart) {
		Code.putJump(0); 
	    orTrueJumps.peek().add(Code.pc - 2);
	    for (int address : condFalseJumps.peek()) {
	        Code.fixup(address);
	    }
	    condFalseJumps.peek().clear(); 
	}
	
	@Override
	public void visit(CondTerm_c condTerm) {
		//ako je jedan izraz or tacan onda nema potrebe drugi da proveravamo pa samo skacemo
	    if (condTerm.getParent() instanceof Condition_or) {
	        Code.putJump(0); 
	        orTrueJumps.peek().add(Code.pc - 2); 
	    }
	}
	
	@Override
	public void visit(CondTerm_and condTermAnd) {
		//ako je jedan izraz or tacan onda nema potrebe drugi da proveravamo pa samo skacemo
	     if (condTermAnd.getParent() instanceof Condition_or) {
	        Code.putJump(0); 
	        orTrueJumps.peek().add(Code.pc - 2); 
	    }
	}
	
	@Override
	public void visit(Condition_c condition) {
	    
	    for (int addr : orTrueJumps.peek()) {
	        Code.fixup(addr);
	    }
	    
	    orTrueJumps.peek().clear();
	}
	
	@Override
	public void visit(Condition_or conditionOr) {
	    for (int addr : orTrueJumps.peek()) {
	        Code.fixup(addr);
	    }
	    
	    orTrueJumps.peek().clear();
	}
	
	/*Condition ::= 	(Condition_or) Condition OR CondTerm
	| 
	(Condition_c) CondTerm
	;


CondTerm ::= 	(CondTerm_and) CondTerm AND CondFact
		| 
		(CondTerm_c) CondFact
		;

CondFact ::=  	(CondFact_rel) AddopTermList Relop AddopTermList
	|
		(CondFact_simple) AddopTermList
	;*/
	
}
