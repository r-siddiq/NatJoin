package natjoin.resource;

import java.util.ArrayList;
import java.util.List;
import natjoin.ITable;
import natjoin.Schema;
import natjoin.Table;
import natjoin.Tuple;

public class SelectQuery {

	private Condition cond;
	private String[] colNames;  // a value of null means return all columns of the table

	public SelectQuery(String[] colNames, Condition cond) {
		this.colNames = colNames;
		this.cond = cond;
	}

	public SelectQuery(Condition cond) {
		this(null, cond);
	}

	public static Table naturalJoin(ITable table1, ITable table2) {
		// Generate the result schema using natural join of two schemas
		Schema resultSchema = table1.getSchema().naturaljoin(table2.getSchema());
		Table result = new Table(resultSchema);
		List<String> joinColumns = new ArrayList<>();

		// Identify common columns for the join condition
		for (int i = 0; i < table1.getSchema().size(); i++) {
			String colName = table1.getSchema().getName(i);
			if (table2.getSchema().getColumnIndex(colName) != -1) {
				joinColumns.add(colName);
			}
		}

		// Perform nested loop join
		for (Tuple t1 : table1) {
			for (Tuple t2 : table2) {
				boolean match = true;
				for (String colName : joinColumns) {
					if (!t1.get(colName).equals(t2.get(colName))) {
						match = false;
						break;
					}
				}
				if (match) {
					Tuple joinedTuple = Tuple.joinTuple(resultSchema, t1, t2);
					result.insert(joinedTuple);
				}
			}
		}

		return result;
	}

	public ITable eval(ITable table) {
		Schema s;
		// Project to a new schema if column names are specified, otherwise use the original schema
		if (colNames == null) {
			s = table.getSchema();
		} else {
			s = table.getSchema().project(colNames);
		}

		Table result = new Table(s);
		// Evaluate each tuple against the provided condition
		for (Tuple t : table) {
			if (cond.eval(t)) {
				result.insert(t.project(s));
			}
		}
		return result;
	}

	@Override
	public String toString() {
		String proj_columns;
		if (colNames != null) {
			proj_columns = String.join(",", colNames);
		} else {
			proj_columns = "*";
		}
		return "select " + proj_columns + " where " + cond;
	}

}
