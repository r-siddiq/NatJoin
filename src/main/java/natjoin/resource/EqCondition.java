package natjoin.resource;

import natjoin.Tuple;

/**
 * A condition of the form colName = value.
 */

public class EqCondition extends Condition {
	
	private String colName;
	private Object value;
	
	public EqCondition(String colName, Object value) {
		this.colName = colName;
		this.value = value;
	}
	
	public String getColumnName() {
		return colName;
	}
	
	public Object getValue() {
		return value;
	}
	
	@Override
	public Boolean eval(Tuple tuple) {
		// compare the value of the tuple column to the value variable.
		Object tupleValue = tuple.get(colName);
		if (tupleValue == null && value == null) {
			return true;
		} else if (tupleValue == null || value == null) {
			return false;
		} else {
			return tupleValue.equals(value);
		}
	}
	
	@Override
	public String toString() {
		return colName+" = "+value;
	}
}
