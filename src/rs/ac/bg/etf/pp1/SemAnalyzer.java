package rs.ac.bg.etf.pp1;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

import org.apache.log4j.Logger;

import rs.ac.bg.etf.pp1.ast.VisitorAdaptor;

import rs.ac.bg.etf.pp1.ast.*;
import rs.etf.pp1.symboltable.Tab;
import rs.etf.pp1.symboltable.concepts.Obj;
import rs.etf.pp1.symboltable.concepts.Struct;

public class SemAnalyzer extends VisitorAdaptor {
	
	private boolean errorDetected = false;
	Logger log = Logger.getLogger(getClass());
	private Struct boolType = Tab.find("bool").getType();
	
	/*program*/
	private Obj currentProgam;
	
	/*konstantne i tipovi*/
	private Struct currentType;
	private int constant;
	private Struct constantType;
	
	/*metode*/
	private boolean mainHappend = false;
	private Obj currentMethod;
	
	/*enum*/
	private Obj currentEnumObj = null;
	private int currentEnumValue = 0;
	private java.util.HashSet<Integer> usedEnumValues = new java.util.HashSet<>();
	
	//private boolean returnHappend;
	private List<Number> listaCase=new ArrayList<Number>();
	private int forLoopCount = 0;
	private int switchLoopCount = 0;
	private boolean trenutnoFor=false;
	private boolean trenutnoSwitch=false;
	int nVars;
	
	/* LOG MESSAGES */
	public void report_error(String message, SyntaxNode info) {
		errorDetected  = true;
		StringBuilder msg = new StringBuilder(message);
		int line = (info == null) ? 0: info.getLine();
		if (line != 0)
			msg.append (" na liniji ").append(line);
		log.error(msg.toString());
	}

	public void report_info(String message, SyntaxNode info) {
		StringBuilder msg = new StringBuilder(message); 
		int line = (info == null) ? 0: info.getLine();
		if (line != 0)
			msg.append (" na liniji ").append(line);
		log.info(msg.toString());
	}
	
	public boolean passed() {
		return !errorDetected;
	}
	
	
	/* SEMANTICKI KOD */
	
	//Program ::= (Program) PROG ProgramName ConVarEnumList OPENCURLY MethodDeclList CLOSECURLY;
	@Override
	public void visit(Program program) {
		
		nVars=Tab.currentScope().getnVars();
		
		Tab.chainLocalSymbols(currentProgam);
		Tab.closeScope();
		currentProgam=null;
		
		if(!mainHappend) {
			report_error("Program nema main", program);
		}
	}
	
	//ProgramName ::= (ProgramName) IDENT;
	@Override
	public void visit(ProgramName programName) {
		currentProgam=Tab.insert(Obj.Prog, programName.getI1(), Tab.noType);
		Tab.openScope();
		
	}
	
	//ConstDecl ::= (ConstDecl) IDENT EQUAL Constant;
	//dodela konstanti globalnih u programu
	@Override
	public void visit(ConstDecl constDecl) {
		Obj conObj=Tab.find(constDecl.getI1());
		if(conObj != Tab.noObj) {
			report_error("Dvostruka identifikacija tipa: "+constDecl.getI1(), constDecl);
			
		}else {
			
			if(constantType.equals(currentType)) {
				Obj c=Tab.insert(Obj.Con, constDecl.getI1(), currentType);
				c.setAdr(constant);
			}else {
				report_error("Neadekvatna dodela konstanti: "+ constDecl.getI1(), constDecl);
			}

		}

	}
	
	//Type ::= (Type) IDENT;
	@Override
	public void visit(Type type) {
		Obj typeObj=Tab.find(type.getI1());
		if(typeObj == Tab.noObj) {
			report_error("Nepostojeci tip podatka: "+type.getI1(), type);
			currentType=Tab.noType;
			type.struct=Tab.noType;
		}else if(typeObj.getKind() != Obj.Type){
			report_error("Neadekvatan tip podatka: "+type.getI1(), type);
			currentType=Tab.noType;
			type.struct=Tab.noType;
		}else {
			currentType = typeObj.getType();
			type.struct=typeObj.getType();
		}
		
		
	}
	
	
	//(Constant_Number) NUMBER
	@Override
	public void visit(Constant_Number constant_Number) {
		constant=constant_Number.getN1();
		constantType=Tab.intType;
	}
	
	//(Constant_Character) CHARACTER
	@Override
	public void visit(Constant_Character constant_Character) {
		constant=constant_Character.getC1();
		constantType=Tab.charType;
	}
	
	//(Constant_Bool) BOOL
	@Override
	public void visit(Constant_Bool constant_Bool) {
		constant=constant_Bool.getB1();
		constantType=boolType;
	}
	
	//VarDecl ::= (VarDecl_i) IDENT
	@Override
	public void visit(VarDecl_i varDecl_i) {
		Obj varObj=null;
		if(currentMethod==null) {
			varObj=Tab.find(varDecl_i.getI1()); //trazimo u globalnom scopu
		}else{
			varObj=Tab.currentScope().findSymbol(varDecl_i.getI1()); //trazimo u trenutnom scopu
		}
		
		if(varObj == null || varObj== Tab.noObj) { //ako nije pronadjen
			Tab.insert(Obj.Var, varDecl_i.getI1(), currentType);
			
		}else {
			report_error("Dvostruka identifikacija promenljive: "+varDecl_i.getI1(), varDecl_i);
			

		}
	}
	
	
	//(VarDecl_Square) IDENT OPENSQUARE CLOSESQUARE
	/* NIZ a[] */
	@Override
	public void visit(VarDecl_Square varDecl_Square) {
		Obj varObj=null;
		if(currentMethod==null) {
			varObj=Tab.find(varDecl_Square.getI1());
		}else{
			varObj=Tab.currentScope().findSymbol(varDecl_Square.getI1());
		}
		
		
		if(varObj == null || varObj== Tab.noObj) {
			Tab.insert(Obj.Var, varDecl_Square.getI1(), new Struct(Struct.Array, currentType));
			
		}else {
			report_error("Dvostruka identifikacija promenljive: "+varDecl_Square.getI1(), varDecl_Square);
		}
	}
	
	/* enum */

	//EnumName ::= (EnumName) ENUM IDENT;
	@Override
	public void visit(EnumName enumName) {

	    String ime = enumName.getI1();

	    if (Tab.currentScope().findSymbol(ime) != null) {
	        report_error("Ime enuma '" + ime + "' je vec zauzeto.", enumName);
	        return;
	    }

	    //Struct enumStruct = new Struct(Struct.Enum);
	    currentEnumObj = Tab.insert(Obj.Type, ime, Tab.intType);

	    Tab.openScope();
	    
	    //enumStruct.setMembers(Tab.currentScope().getLocals());

	    currentEnumValue = 0;
	    usedEnumValues.clear();
	}


	//EnumDecl ::= (EnumDecl) EnumName OPENCURLY ConstIdentAnother CLOSECURLY;
	@Override
	public void visit(EnumDecl enumDecl) {

	    //Tab.chainLocalSymbols(currentEnumObj.getType());
	    //Tab.chainLocalSymbols(currentEnumObj);
		currentEnumObj.setLocals(Tab.currentScope().getLocals());
		Tab.closeScope();

	    currentEnumObj = null;
	}
	
	
	//ConstIdent ::= 	(ConstIdent_i) IDENT
	/* enum clan bez vrednosti */
	@Override
	public void visit(ConstIdent_i node) {

	    String ime = node.getI1();

	    if (Tab.currentScope().findSymbol(ime) != null) {
	        report_error("Dvostruka identifikacija: " + ime, node);
	        return;
	    }

	    if (usedEnumValues.contains(currentEnumValue)) {
	        report_error("Vrednost mora biti jedinstvena.", node);
	        return;
	    }

	    Obj obj = Tab.insert(Obj.Con, ime, Tab.intType);
	    obj.setAdr(currentEnumValue);

	    usedEnumValues.add(currentEnumValue);

	    currentEnumValue++;
	}

	//(ConstIdent_equal)  IDENT EQUAL NUMBER
	/* enum clan sa eksplicitnom vrednoscu */
	@Override
	public void visit(ConstIdent_equal constIdent_equal) {

	    String ime = constIdent_equal.getI1();
	    int value = constIdent_equal.getN2();

	    if (Tab.currentScope().findSymbol(ime) != null) {
	        report_error("Dvostruka identifikacija: " + ime, constIdent_equal);
	        return;
	    }

	    if (usedEnumValues.contains(value)) {
	        report_error("Vrednost mora biti jedinstvena.", constIdent_equal);
	        return;
	    }

	    Obj obj = Tab.insert(Obj.Con, ime, Tab.intType);
	    obj.setAdr(value);

	    usedEnumValues.add(value);

	    currentEnumValue = value + 1;

	}


	/* metode */
	//TypeVoid ::= 	(TypeVoid_Type) Type IDENT 
	//metoda sa povratim tipom, pravljenje metode
	@Override
	public void visit(TypeVoid_Type typeVoid_Type) {
		if(typeVoid_Type.getI2().equalsIgnoreCase("ord") || typeVoid_Type.getI2().equalsIgnoreCase("chr") || typeVoid_Type.getI2().equalsIgnoreCase("len")) {
	        report_error("Metoda ord, chr i len je ugradjena ne moze se praviti.Trenutna greska za funkciju: "+typeVoid_Type.getI2(), typeVoid_Type);
	        currentMethod = Tab.noObj;
	        Tab.openScope();
	        return;
	    }
		typeVoid_Type.obj=currentMethod=Tab.insert(Obj.Meth, typeVoid_Type.getI2(), currentType); 
		Tab.openScope();
	}

	//(TypeVoid_Void) VOID IDENT
	//metoda sa povratim tipom void, pravljenje metode
	@Override
	public void visit(TypeVoid_Void typeVoid_Void) {
		if(typeVoid_Void.getI1().equalsIgnoreCase("main")) {
			mainHappend=true;
		}
		
		else if(typeVoid_Void.getI1().equalsIgnoreCase("ord") || typeVoid_Void.getI1().equalsIgnoreCase("chr") || typeVoid_Void.getI1().equalsIgnoreCase("len")) {
	        report_error("Metoda ord, chr i len je ugradjena ne moze se praviti.Trenutna greska za funkciju: "+typeVoid_Void.getI1(), typeVoid_Void);
	        currentMethod = Tab.noObj; 
	        Tab.openScope();
	        return;
	    }
		typeVoid_Void.obj=currentMethod=Tab.insert(Obj.Meth, typeVoid_Void.getI1(), Tab.noType);
		Tab.openScope();
	}
	
	//MethodDecl ::= (MethodDecl) TypeVoid OPENROUND FormList CLOSEROUND VarDeclListTwo OPENCURLY StatementList CLOSECURLY;
	//pravljenje metode, kraj
	public void visit(MethodDecl methodDecl) {
		Tab.chainLocalSymbols(currentMethod);
		Tab.closeScope();
		
//		if(currentMethod.getType()!=Tab.noType && !returnHappend) {
//			report_error("Ne postoji iskaz return unutra metode: "+currentMethod.getName(), methodDecl);
//		}
		
//		currentMethod=null;
//		returnHappend=false;
	}
	
	
	
	/* form pars declarations */
	//FormParsAnother ::= (FormParsAnother_coma) FormParsAnother COMA TypeIdentSquare
	//parametri metode
	@Override
	public void visit(TypeIdentSquare typeIdentSquare) {

	    if(currentMethod == null) {
	        report_error("Sintaksna greska, proveri smene: ", typeIdentSquare);
	        return;
	    }
	    
	    if(currentMethod.getName().equals("main")) {
	        report_error("Metoda main ne moze da ima parametre: ", typeIdentSquare);
	        return;
	    }
	    
	    String name = typeIdentSquare.getI2();

	    if(Tab.currentScope().findSymbol(name) != null) {
	        report_error("Dvostruka definicija parametra: " + name, typeIdentSquare); //proveravamo trenutni scope da li ima promenljivih istih, u globalnom i drugim scope je dozvoljeno da imamo iste promenljive
	        return;
	    }

	    Struct paramType = currentType;

	    //ukoliko je niz
	    if(typeIdentSquare.getSquare() instanceof Square_s) {
	        paramType = new Struct(Struct.Array, currentType);
	    }

	    Obj obj=Tab.insert(Obj.Var, name, paramType);
	    //postavljamo nivo jer je ovo u metodi 
	    obj.setFpPos(1);
	    //postavljamo level metode koliko ima parametara
	    currentMethod.setLevel(currentMethod.getLevel()+1);
	    
	}
	
	//(Factor_Char) CHARACTER
	@Override
	public void visit(Factor_Char factor_Char) {
		factor_Char.struct=Tab.charType;
	}
	
	//(Factor_Num) NUMBER
	@Override
	public void visit(Factor_Num factor_Num) {
		factor_Num.struct=Tab.intType;
	}
	
	//(Factor_Bool) BOOL
	@Override
	public void visit(Factor_Bool factor_Bool) {
		factor_Bool.struct=boolType;
	}
	
	//Factor ::= (Factor) Unary FactorReal;
	@Override
	public void visit(Factor factor) {
		if(factor.getUnary() instanceof Unary_m) {
			if(factor.getFactorReal().struct.equals(Tab.intType)) {
				factor.struct=Tab.intType;
			}else {
				report_error("Negacija ne int vrednosti", factor);
				factor.struct=Tab.noType;
			}
		}else {
			factor.struct=factor.getFactorReal().struct;
		}
	}
	
	//(Factor_Designator) Designator
	@Override
	public void visit(Factor_Designator factor_Designator) {
		factor_Designator.struct=factor_Designator.getDesignator().obj.getType();
	}
	
	//(Factor_NewArray) NEW Type OPENSQUARE Expr CLOSESQUARE
	@Override
	public void visit(Factor_NewArray factor_NewArray) {
		
		if(!factor_NewArray.getExpr().struct.equals(Tab.intType)) {
			report_error("Velicina niza nije int tipa ." , factor_NewArray);
			factor_NewArray.struct=Tab.noType;
		}else {
			factor_NewArray.struct=new Struct(Struct.Array, currentType);
		}
		
		
	}	
	
	//(Factor_FuncCall) Designator OPENROUND ActParsList CLOSEROUND
	//poziv funkcije
	@Override
	public void visit(Factor_FuncCall factor_FuncCall) {
		
		if(factor_FuncCall.getDesignator().obj.getName().equals("ord")){
			factor_FuncCall.struct=factor_FuncCall.getDesignator().obj.getType();
			
			ActParListCounter counter = new ActParListCounter();
			factor_FuncCall.getActParsList().traverseBottomUp(counter);

			List<Struct> list = counter.finalnalistaActPars;

			try {
				if (list.size()!=1) {
					throw new Exception("Funkcija ord mora da ima tacno jedan argument");
				} else {

					
					Struct fps1 = list.get(0);
					
					if (!fps1.assignableTo(Tab.charType)) {
						throw new Exception("Greska tipova");
					}
					factor_FuncCall.struct = Tab.intType;

				}

			} catch (Exception e) {
				report_error(e.getMessage() + " :: " + "Greska prilikom poziva metode: "
						+ factor_FuncCall.getDesignator().obj.getName(), factor_FuncCall);
			}

		}else if(factor_FuncCall.getDesignator().obj.getName().equals("chr")){
			factor_FuncCall.struct=factor_FuncCall.getDesignator().obj.getType();
			
			

			ActParListCounter counter = new ActParListCounter();
			factor_FuncCall.getActParsList().traverseBottomUp(counter);

			List<Struct> list = counter.finalnalistaActPars;

			try {
				if (list.size()!=1) {
					throw new Exception("Funkcija chr mora da ima tacno jedan argument");
				} else {

					
					Struct fps1 = list.get(0);
					
					if (!fps1.assignableTo(Tab.intType)) {
						throw new Exception("Greska tipova");
					}
					factor_FuncCall.struct = Tab.charType;

				}

			} catch (Exception e) {
				report_error(e.getMessage() + " :: " + "Greska prilikom poziva metode: "
						+ factor_FuncCall.getDesignator().obj.getName(), factor_FuncCall);
			}

		}else if(factor_FuncCall.getDesignator().obj.getName().equals("len")){
			factor_FuncCall.struct=factor_FuncCall.getDesignator().obj.getType();
			
			

			ActParListCounter counter = new ActParListCounter();
			factor_FuncCall.getActParsList().traverseBottomUp(counter);

			List<Struct> list = counter.finalnalistaActPars;

			try {
				if (list.size()!=1) {
					throw new Exception("Funkcija chr mora da ima tacno jedan argument");
				} else {

										
					if (list.get(0).getKind()!=Struct.Array) {
						throw new Exception("Greska tipova");
					}
					factor_FuncCall.struct = Tab.intType;

				}

			} catch (Exception e) {
				report_error(e.getMessage() + " :: " + "Greska prilikom poziva metode: "
						+ factor_FuncCall.getDesignator().obj.getName(), factor_FuncCall);
			}

		}else {
			if(factor_FuncCall.getDesignator().obj.getKind() != Obj.Meth) {
				report_error("Poziv neadekvatne metode : "+factor_FuncCall.getDesignator().obj.getName(), factor_FuncCall);
				factor_FuncCall.struct=Tab.noType;
				
			}else {
				factor_FuncCall.struct=factor_FuncCall.getDesignator().obj.getType();
				
				List<Struct> listParametara = new ArrayList<Struct>();
				for (Obj local : factor_FuncCall.getDesignator().obj.getLocalSymbols()) {
					if (local.getKind() == Obj.Var && local.getLevel() == 1 && local.getFpPos() == 1) {
						listParametara.add(local.getType());
					}
				}

				ActParListCounter counter = new ActParListCounter();
				factor_FuncCall.getActParsList().traverseBottomUp(counter);

				List<Struct> list = counter.finalnalistaActPars;

				try {
					if (list.size() != listParametara.size()) {
						throw new Exception("Nije isti broj parametara");
					} else {

						for (int i = 0; i < list.size(); i++) {
							Struct fps1 = list.get(i);
							Struct fps2 = listParametara.get(i);
							if (!fps1.assignableTo(fps2)) {
								throw new Exception("Greska tipova");
							}
						}
						report_info("Poziv funkcije : "+factor_FuncCall.getDesignator().obj.getName(), factor_FuncCall);


					}

				} catch (Exception e) {
					report_error(e.getMessage() + " :: " + "Greska prilikom poziva metode: "
							+ factor_FuncCall.getDesignator().obj.getName(), factor_FuncCall);
				}

			}
		}
		
		
			
	}
	
	//(Factor_Paren) OPENROUND Expr CLOSEROUND
	@Override
	public void visit(Factor_Paren factor_Paren) {
		
		factor_Paren.struct=factor_Paren.getExpr().struct;
		
	}	
	
                 
	//DesignatorName ::= (DesignatorName) IDENT;
	@Override
	public void visit(DesignatorName designatorName) {
		Obj obj = Tab.find(designatorName.getI1());
	    if (obj == Tab.noObj) {
	        report_error("Pristup nedefinisanoj promenljivi: " + designatorName.getI1(), designatorName);
	    }
	    designatorName.obj = obj;
	}
	
	//Designator ::= (Designator_simple) IDENT
	@Override
	public void visit(Designator_simple designator_simple) {
	    Obj varObj = Tab.find(designator_simple.getI1());
	    if(varObj == Tab.noObj) {
	        report_error("Pristup nedefinisanoj promenljivi: " + designator_simple.getI1(), designator_simple);
	        designator_simple.obj = Tab.noObj;
	    }
	    else if(varObj.getKind() != Obj.Var && varObj.getKind() != Obj.Con && 
	            varObj.getKind() != Obj.Meth && varObj.getKind() != Obj.Type) {
	        report_error("Neadekvatna promenljiva: " + designator_simple.getI1(), designator_simple);
	        designator_simple.obj = Tab.noObj;
	    }
	    else {
	        designator_simple.obj = varObj;
	        
	        switch(varObj.getKind()) {
	        case Obj.Var:
	            if (varObj.getLevel() == 0) {
	                report_info("Korišćena globalna promenljiva: " + varObj.getName(), designator_simple);
	            } else if (varObj.getLevel() == 1 && varObj.getFpPos() >= 1) {
	                report_info("Korišćen formalni argument: " + varObj.getName() 
	                            + " u funkciji " + currentMethod.getName(), designator_simple);
	            } else {
	                report_info("Korišćena lokalna promenljiva: " + varObj.getName(), designator_simple);
	            }
	            break;
	        }
	        
	    }
	}

	
	//(Designator_elem) DesignatorName OPENSQUARE Expr CLOSESQUARE
	@Override
	public void visit(Designator_elem designator_elem) {
		Obj arrObj = designator_elem.getDesignatorName().obj;
		if(arrObj.getType().getKind() != Struct.Array) {
			report_error("Greska: Simbol " + arrObj.getName() + " nije niz.", designator_elem);
			designator_elem.obj = Tab.noObj;
		}else if(!designator_elem.getExpr().struct.equals(Tab.intType)) {
			report_error("Indeksiranje sa ne int vrednosti.", designator_elem);
			designator_elem.obj = Tab.noObj;
		}
		else {
			designator_elem.obj = new Obj(Obj.Elem, arrObj.getName() + "[$]", arrObj.getType().getElemType());
			report_info("Pristup elementu niza  : "+designator_elem.getDesignatorName(), designator_elem);
		}
		
	}
	
	
	//(Designator_enum) DesignatorName DOT IDENT
	@Override
	public void visit(Designator_enum designator_enum) {
	    Obj typeObj = designator_enum.getDesignatorName().obj;
	    String constantName = designator_enum.getI2(); 
	    designator_enum.obj = Tab.noObj;

	    if (typeObj != Tab.noObj) {
	        if (typeObj.getKind() == Obj.Type) {
	            Obj found = null;
	            for (Obj o : typeObj.getLocalSymbols()) {
	                if (o.getName().equals(constantName)) {
	                    found = o;
	                    break;
	                }
	            }
	            
	            if (found != null) {
	                designator_enum.obj = found;
	            } else {
	                report_error("Greska: Konstanta " + constantName + " ne postoji u nabrajanju " + typeObj.getName(), designator_enum);
	            }
	        } else {
	            report_error("Greska: " + typeObj.getName() + " nije enum tip.", designator_enum);
	        }
	    }
	}
	
	
	//(Designato_len) DesignatorName DOT LENGTH
	@Override
	public void visit(Designato_len designato_len) {
	    Obj arrObj = designato_len.getDesignatorName().obj;
	    designato_len.obj = Tab.noObj; 

	    if (arrObj != Tab.noObj) {
	        if (arrObj.getType().getKind() == Struct.Array) {
	        	designato_len.obj = new Obj(Obj.Var, "len", Tab.intType);
	        } else {
	            report_error("Greska: .length se moze koristiti samo uz nizove.", designato_len);
	        }
	    }
	}
	
	//Term ::= 	(Term_f) Factor
	@Override
	public void visit(Term_f term_f) {
		term_f.struct=term_f.getFactor().struct;
	}
	
	//(Term_m) Term Mulop Factor
	@Override
	public void visit(Term_m term_m) {
		
		Struct left=term_m.getTerm().struct;
		Struct right=term_m.getFactor().struct;
		if(left.equals(Tab.intType) && right.equals(Tab.intType)) {
			term_m.struct=Tab.intType;
		}else {
	        report_error("Mulop operacija na ne int vrednosti", term_m);
	        term_m.struct=Tab.noType;
		}
		
		
	}
	
	//(AddopTermList_term) Term
	@Override
	public void visit(AddopTermList_term addopTermList_term) {
		addopTermList_term.struct=addopTermList_term.getTerm().struct;
	}
	
	//AddopTermList ::= 	(AddopTermList_list) AddopTermList Addop Term
	@Override
	public void visit(AddopTermList_list addopTermList_list) {
		
		Struct left=addopTermList_list.getAddopTermList().struct;
		Struct right=addopTermList_list.getTerm().struct;
		if(left.equals(Tab.intType) && right.equals(Tab.intType)) {
			addopTermList_list.struct=Tab.intType;
		}else {
	        report_error("Addop operacija na ne int vrednosti", addopTermList_list);
	        addopTermList_list.struct=Tab.noType;
		}
		
		
	}
	
	//Expr ::= 	(Expr_term) AddopTermList
	@Override
	public void visit(Expr_term expr_term) {
		expr_term.struct=expr_term.getAddopTermList().struct;
	}
	
	//(Expr_q) Condition QUESTION Expr COLON Expr
	@Override
	public void visit(Expr_q expr_q) {
		Struct left=expr_q.getExpr().struct;
		Struct right=expr_q.getExpr1().struct;
		if (!expr_q.getCondition().struct.equals(boolType)) {
	        report_error("Uslov ternarnog operatora mora biti tipa bool", expr_q);
	    }
		if(!left.equals(right)) {
			report_error("Nisu istog tipa ternarni operator: "+expr_q.struct, expr_q);
			expr_q.struct = Tab.noType;
		}else {
	        expr_q.struct = left; 
	    }
		
		
	}
	

	//(DesignatorOperation_LIST)Designator OPENROUND ActParsList CLOSEROUND
	@Override
	public void visit(DesignatorOperation_LIST designatorOperation_LIST) {
		if(designatorOperation_LIST.getDesignator().obj.getName().equals("ord")){
			//designatorOperation_LIST.struct=designatorOperation_LIST.getDesignator().obj.getType();
			
			ActParListCounter counter = new ActParListCounter();
			designatorOperation_LIST.getActParsList().traverseBottomUp(counter);

			List<Struct> list = counter.finalnalistaActPars;

			try {
				if (list.size()!=1) {
					throw new Exception("Funkcija ord mora da ima tacno jedan argument");
				} else {

					
					Struct fps1 = list.get(0);
					
					if (!fps1.assignableTo(Tab.charType)) {
						throw new Exception("Greska tipova");
					}

				}

			} catch (Exception e) {
				report_error(e.getMessage() + " :: " + "Greska prilikom poziva metode: "
						+ designatorOperation_LIST.getDesignator().obj.getName(), designatorOperation_LIST);
			}

		}else if(designatorOperation_LIST.getDesignator().obj.getName().equals("chr")){
			//designatorOperation_LIST.struct=designatorOperation_LIST.getDesignator().obj.getType();
			
		
			ActParListCounter counter = new ActParListCounter();
			designatorOperation_LIST.getActParsList().traverseBottomUp(counter);

			List<Struct> list = counter.finalnalistaActPars;

			try {
				if (list.size()!=1) {
					throw new Exception("Funkcija chr mora da ima tacno jedan argument");
				} else {

					
					Struct fps1 = list.get(0);
					
					if (!fps1.assignableTo(Tab.intType)) {
						throw new Exception("Greska tipova");
					}

				}

			} catch (Exception e) {
				report_error(e.getMessage() + " :: " + "Greska prilikom poziva metode: "
						+ designatorOperation_LIST.getDesignator().obj.getName(), designatorOperation_LIST);
			}

		}else if(designatorOperation_LIST.getDesignator().obj.getName().equals("len")){
			//designatorOperation_LIST.struct=designatorOperation_LIST.getDesignator().obj.getType();
			
		
			ActParListCounter counter = new ActParListCounter();
			designatorOperation_LIST.getActParsList().traverseBottomUp(counter);

			List<Struct> list = counter.finalnalistaActPars;

			try {
				if (list.size()!=1) {
					throw new Exception("Funkcija chr mora da ima tacno jedan argument");
				} else {

										
					if (list.get(0).getKind()!=Struct.Array) {
						throw new Exception("Greska tipova");
					}

				}

			} catch (Exception e) {
				report_error(e.getMessage() + " :: " + "Greska prilikom poziva metode: "
						+ designatorOperation_LIST.getDesignator().obj.getName(), designatorOperation_LIST);
			}

		}else {
			if(designatorOperation_LIST.getDesignator().obj.getKind() != Obj.Meth) {
				report_error("Poziv neadekvatne metode : "+designatorOperation_LIST.getDesignator().obj.getName(), designatorOperation_LIST);
			}else {
				//provera prosledjenih parametara metode prilikom poziva
				List<Struct> listParametara=new ArrayList<Struct>();
				for(Obj local: designatorOperation_LIST.getDesignator().obj.getLocalSymbols()) {
					if(local.getKind() == Obj.Var && local.getLevel() == 1 && local.getFpPos()==1) {
						listParametara.add(local.getType());
					}
				}
				
				ActParListCounter counter=new ActParListCounter();
				designatorOperation_LIST.getActParsList().traverseBottomUp(counter);
				
				List<Struct> list= counter.finalnalistaActPars;
				
				try {
					if(list.size() != listParametara.size()) {
						throw new Exception("Nije isti broj parametara");
					}else {
						
						for(int i=0; i<list.size(); i++) {
							Struct fps1=list.get(i);
							Struct fps2=listParametara.get(i);
							if(!fps1.assignableTo(fps2)) {
								throw new Exception("Greska tipova");
							}
						}
						report_info("Poziv funkcije : "+designatorOperation_LIST.getDesignator().obj.getName(), designatorOperation_LIST);
						
					}
					
					
				} catch (Exception e) {
					report_error(e.getMessage()+" :: " +"Greska prilikom poziva metode: "+designatorOperation_LIST.getDesignator().obj.getName(), designatorOperation_LIST);
				}
				
			}
		}
			
		
	}
	

	//(DesignatorOperation_EQ) Designator Assingop Exp
	//dodela vrednosti
	@Override
	public void visit(DesignatorOperation_EQ designatorOperation_EQ) {
		
		int kind=designatorOperation_EQ.getDesignator().obj.getKind();
		if(kind != Obj.Var && kind!=Obj.Elem) {
			report_error("Dodela u neadekvatnu promenljivu: "+designatorOperation_EQ.getDesignator().obj.getName(), designatorOperation_EQ);
			
		}else if(!designatorOperation_EQ.getExpr().struct.assignableTo(designatorOperation_EQ.getDesignator().obj.getType())) {
			report_error("Neadekvatna dodela vrednosti u promeniljivu: "+designatorOperation_EQ.getDesignator().obj.getName(), designatorOperation_EQ);
		}
		
	}

	//(DesignatorOperation_INC)Designator INC
	@Override
	public void visit(DesignatorOperation_INC designatorOperation_INC) {
		
		int kind=designatorOperation_INC.getDesignator().obj.getKind();
		if(kind != Obj.Var && kind!=Obj.Elem) {
			report_error("Dodela u neadekvatnu promenljivu tokom inkrementa: "+designatorOperation_INC.getDesignator().obj.getName(), designatorOperation_INC);
			
		}else if(!designatorOperation_INC.getDesignator().obj.getType().equals(Tab.intType)) {
			report_error("Inkrement nad ne int promenljive: "+designatorOperation_INC.getDesignator().obj.getName(), designatorOperation_INC);
		}
		
	}

	//(DesignatorOperation_DEC)Designator DEC
	@Override
	public void visit(DesignatorOperation_DEC designatorOperation_DEC) {
		
		int kind=designatorOperation_DEC.getDesignator().obj.getKind();
		if(kind != Obj.Var && kind!=Obj.Elem) {
			report_error("Dodela u neadekvatnu promenljivu tokom dekrementa: "+designatorOperation_DEC.getDesignator().obj.getName(), designatorOperation_DEC);
			
		}else if(!designatorOperation_DEC.getDesignator().obj.getType().equals(Tab.intType)) {
			report_error("Dekrement nad ne int promenljive: "+designatorOperation_DEC.getDesignator().obj.getName(), designatorOperation_DEC);
		}
		
	}
	
	//(Statement_READ) READ OPENROUND Designator CLOSEROUND SEMI
	@Override
	public void visit(Statement_READ statement_READ) {
		
		int kind=statement_READ.getDesignator().obj.getKind();
		if(kind != Obj.Var && kind!=Obj.Elem && kind != Obj.Fld) {
			report_error("Neadekvatna operacija read: "+statement_READ.getDesignator().obj.getName(), statement_READ);
			
		}else if (statement_READ.getDesignator().obj.getName().equals("len")) {
			report_error("Read operacija nad lenght: "+statement_READ.getDesignator().obj.getName(), statement_READ);
 
		}else if(!statement_READ.getDesignator().obj.getType().equals(Tab.intType) && !statement_READ.getDesignator().obj.getType().equals(Tab.charType) && !statement_READ.getDesignator().obj.getType().equals(boolType)) {
			report_error("Read operacija nije nad int/char/bool promenljivom: "+statement_READ.getDesignator().obj.getName(), statement_READ);
		}
		
	}
	
	//(Statement_PRINT) PRINT OPENROUND Expr NumberList CLOSEROUND SEMI
	@Override
	public void visit(Statement_PRINT statement_PRINT) {
		if (statement_PRINT.getExpr().struct == null) return;
		if(!statement_PRINT.getExpr().struct.equals(Tab.intType) && !statement_PRINT.getExpr().struct.equals(Tab.charType) && !statement_PRINT.getExpr().struct.equals(boolType)) {
			report_error("Print operacija nije nad int/char/bool promenljivom: ", statement_PRINT);
		}
		
	}
	
//	@Override
//	public void visit(Statement_RET1 statement_RET1) {
//		returnHappend=true;
//		if(currentMethod.getType() != Tab.noType) {
//			report_error("Dogodio se return bez expr u ne void metodi: "+currentMethod.getName(), statement_RET1);
//		}
//		
//	}
//	
//	@Override
//	public void visit(Statement_RET statement_RET) {
//		returnHappend=true;
//		if(currentMethod.getType() != statement_RET.getExpr().struct) {
//			report_error("Dogodio se return sa pogresnom povratnom vrednoscu: "+currentMethod.getName(), statement_RET);
//		}
//		
//	}
	
	
	//(CondFact_simple) AddopTermList
	@Override
	public void visit(CondFact_simple condFact_simple) {
		
		if(!condFact_simple.getAddopTermList().struct.equals(boolType)) {
			report_error("Logicki operand nije tipa bool.", condFact_simple);
			condFact_simple.struct=Tab.noType;
		}else {
			condFact_simple.struct=boolType;
		}
		
	}
	
	//CondFact ::=(CondFact_rel) AddopTermList Relop AddopTermList
	@Override
	public void visit(CondFact_rel condFact_rel) {
		Struct left=condFact_rel.getAddopTermList().struct;
		Struct right=condFact_rel.getAddopTermList1().struct;
		if(left.compatibleWith(right)) {
			if(left.isRefType() || right.isRefType()) {
				if(condFact_rel.getRelop() instanceof Relop_1 || condFact_rel.getRelop() instanceof Relop_2) {
					condFact_rel.struct=boolType;
				}else {
					report_error("Poredjenje ref tipova sa neadekvatnim relacionim operatorom", condFact_rel);
					//condFact_rel.struct=boolType;
					condFact_rel.struct=Tab.noType;
				}
				
			}else {
				condFact_rel.struct=boolType;
			}
			
			
		}else {
			report_error("Logicki operandi nisu kompatibilni: ", condFact_rel);
			condFact_rel.struct=Tab.noType;
		}
		
	}
	
	
	//(CondTerm_c) CondFact
	@Override
	public void visit(CondTerm_c condTerm_c) {
		condTerm_c.struct=condTerm_c.getCondFact().struct;
		
	}	
	
	//CondTerm ::= 	(CondTerm_and) CondTerm AND CondFa
	@Override
	public void visit(CondTerm_and condTerm_and) {
		Struct left=condTerm_and.getCondTerm().struct;
		Struct right=condTerm_and.getCondFact().struct;
		if(left.equals(boolType) && right.equals(boolType)) {
			condTerm_and.struct=boolType;
		}else {
			report_error("AND operand nije tipa bool: ", condTerm_and);
			condTerm_and.struct=Tab.noType;
		}
		
	}
	
	//(Condition_c) CondTerm
	@Override
	public void visit(Condition_c condition_c) {
		condition_c.struct=condition_c.getCondTerm().struct;
		
	}					
	
	//Condition ::= 	(Condition_or) Condition OR CondTerm
	@Override
	public void visit(Condition_or condition_or) {
		Struct left=condition_or.getCondition().struct;
		Struct right=condition_or.getCondTerm().struct;
		if(left.equals(boolType) && right.equals(boolType)) {
			condition_or.struct=boolType;
		}else {
			report_error("OR operand nije tipa bool: ", condition_or);
			condition_or.struct=Tab.noType;
		}
		
	}	
	
	//ConditionList ::= 	(ConditionList_c) Condition
	@Override
	public void visit(ConditionList_c conditionList_c) {
		conditionList_c.struct=conditionList_c.getCondition().struct;
		if(!conditionList_c.struct.equals(boolType)) {
			report_error("Uslov nije tipa bool", conditionList_c);
		}
	}
	

	//(Statement_SWITCH) SWITCH OPENROUND Expr CLOSEROUND OPENCURLY CaseList CLOSECURLY
	@Override
	public void visit(Statement_SWITCH statement_SWITCH) {
		
		if(statement_SWITCH.getExpr().struct!=Tab.intType) {
			report_error("Expr nije tipa int: ", statement_SWITCH);
		}
		
		for(int i=0; i<listaCase.size(); i++) {
			for(int j=0; j<listaCase.size(); j++) {
				if(i!=j) {
					if(listaCase.get(i).equals(listaCase.get(j))) {
						report_error("Vise istih case-ova: " + listaCase.get(i), statement_SWITCH);
					}
				}
			}
		}
		
		switchLoopCount--;
	    if (!switchCaseStack.isEmpty()) {
	        switchCaseStack.pop();
	    }
		
		
	}
	
		
	//CaseList ::= 	(CaseList_case) CaseList CASE NUMBER COLON StatementList
	@Override
	public void visit(CaseList_case caseList_case) {
	
		int value = caseList_case.getN2(); 
	    
	    if (switchCaseStack.isEmpty()) {
	        report_error("Case se nalazi van switch bloka!", caseList_case);
	        return;
	    }

	    List<Integer> trenutniCaseovi = switchCaseStack.peek();
	    if (trenutniCaseovi.contains(value)) {
	        report_error("Vise istih case-ova: " + value, caseList_case);
	    } else {
	        trenutniCaseovi.add(value);
	    }
	}
	
	//CaseListAnother ::= (CaseListAnother_case) CaseListAnother CASE NUMBER COLON StatementList
	@Override
	public void visit(CaseListAnother_case caseListAnother_case) {
	
		int value = caseListAnother_case.getN2(); 
	    
	    if (switchCaseStack.isEmpty()) {
	        report_error("Case se nalazi van switch bloka!", caseListAnother_case);
	        return;
	    }

	    List<Integer> trenutniCaseovi = switchCaseStack.peek();
	    if (trenutniCaseovi.contains(value)) {
	        report_error("Vise istih case-ova: " + value, caseListAnother_case);
	    } else {
	        trenutniCaseovi.add(value);
	    }
	}
	
	//(Statement_FOR) FOR OPENROUND DesignatorStatementList SEMI ConditionList SEMI DesignatorStatementList CLOSEROUND Statement
	@Override
	public void visit(Statement_FOR statement_FOR) {
	
		if(statement_FOR.getConditionList().struct!=boolType) {
			report_error("Uslov nije tipa bool: ", statement_FOR);
		}
		forLoopCount--;
		trenutnoFor=false;
		
	}
	

	@Override
	public void visit(ForStart forStart) {
	    forLoopCount++;
	    trenutnoFor=true;
	}

	private Stack<List<Integer>> switchCaseStack = new Stack<>();
	@Override
	public void visit(SwitchStart switchStart) {
	    switchLoopCount++;
	    switchCaseStack.push(new ArrayList<Integer>());
	}
	
	//(Statement_CONT) CONT SEMI
	@Override
	public void visit(Statement_CONT statement_cont) {
	    if (forLoopCount == 0 && !trenutnoFor) {
	        report_error("Greska: 'continue' se moze koristiti samo unutar for petlje.", statement_cont);
	    }
	    
	}
	
	//(Statement_BREAK) BREAK SEMI
	@Override
	public void visit(Statement_BREAK statement_BREAK) {
	    if ((forLoopCount == 0 && !trenutnoFor) && ( switchLoopCount== 0 && !trenutnoSwitch)) {
	        report_error("Greska: 'break' se moze koristiti samo unutar for i switch.", statement_BREAK);
	    }
	}


	
}
