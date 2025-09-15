package natjoin.resource;

import natjoin.Tuple;

/**
 * A condition of the form cond1 or cond2, where cond1 and cond2 are conditions.
 */

public class OrCondition extends Condition {

	private Condition cond1, cond2;
	
	public OrCondition(Condition cond1, Condition cond2) {
		this.cond1 = cond1;
		this.cond2 = cond2;
	}
	
	@Override
	public Boolean eval(Tuple tuple) {
		 
		boolean resultCond1 = cond1.eval(tuple);
		boolean resultCond2 = cond2.eval(tuple);
		return resultCond1 || resultCond2;
	}
	
	@Override
	public String toString() {
		return "(" +cond1+" and "+cond2+ ")";
	}
}
