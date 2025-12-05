package hn.com.tigo.josm.tigoapi.entities;


import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/**
 * The class NamedParameterStatement contains the NamedParameterStatement in order to
 *  get the values of parameters to execute queries for TigoApiDriver project.
 *
 * @author Peter Galdamez, Hsabillon <mailto:hsabillon@stefaninicolombia.com/>
 * @version 1.0.0
 * @since 27/04/2016
 */
public class NamedParameterStatement {

    /**
     * Maps parameter names to arrays of ints which are the parameter indices.
     */
    private final Map indexMap;
    
    /** The query. */
    private final String query;
    
    /** The values. */
    private final Map<String, String> values;
    
    /** The miss values. */
    private final List<String> missValues;
    
    /** The sorted list. */
    private final List sortedList;

    /**
     * Creates a NamedParameterStatement.
     *
     * @param query the parameterized query
     * @param values the parameter values
     */
    public NamedParameterStatement(String query, Map<String, String> values) {
        this.indexMap =  new TreeMap(String.CASE_INSENSITIVE_ORDER);
        this.missValues = new LinkedList<>();
        this.query = parse(query, indexMap);
        this.values = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        this.values.putAll(values);
        this.sortedList = this.getSortedValues();
    }

    /**
     * Gets the query.
     *
     * @return the query
     */
    public String getQuery() {
        return query;
    }

    /**
     * Gets the sorted list.
     *
     * @return the sorted list
     */
    public List getSortedList() {
        return sortedList;
    }
    
    /**
     * Gets the error log array list.
     *
     * @return the error log array list
     */
    public String[] getErrorLogArrayList(){
        List<String> list = new LinkedList<>();
        for (String s : missValues){
            list.add(s);
            list.add(s + " not bounded.");
        }
        
        return list.toArray(new String[list.size()]);
    }

    /**
     * Checks if is valid.
     *
     * @return true, if is valid
     */
    public boolean isValid() {
        return this.missValues.isEmpty();
    }

    /**
     * Parses a query with named parameters. The parameter-index mappings are
     * put into the map, and the parsed query is returned.
     *
     * @param query query to parse
     * @param paramMap map to hold parameter-index mappings
     * @return the parsed query
     */
    private static String parse(String query, Map paramMap) {
 
        int length = query.length();
        StringBuilder parsedQuery = new StringBuilder(length);

        boolean inSingleQuote = false;
        boolean inDoubleQuote = false;
        int index = 1;

        for (int i = 0; i < length; i++) {
            char c = query.charAt(i);
            if (inSingleQuote) {
                if (c == '\'') {
                    inSingleQuote = false;
                }
            } else if (inDoubleQuote) {
                if (c == '"') {
                    inDoubleQuote = false;
                }
            } else {
                if (c == '\'') {
                    inSingleQuote = true;
                } else if (c == '"') {
                    inDoubleQuote = true;
                } else if (c == ':' && i + 1 < length
                        && Character.isJavaIdentifierStart(query.charAt(i + 1))) {
                    int j = i + 2;
                    while (j < length && Character.isJavaIdentifierPart(query.charAt(j))) {
                        j++;
                    }
                    String name = query.substring(i + 1, j);
                    c = '?'; 
                    i += name.length(); 

                    List indexList = (List) paramMap.get(name.toLowerCase());
                    if (indexList == null) {
                        indexList = new LinkedList();
                        paramMap.put(name.toLowerCase(), indexList);
                    }
                    indexList.add(index);

                    index++;
                }
            }
            parsedQuery.append(c);
        }
      
        for (Iterator itr = paramMap.entrySet().iterator(); itr.hasNext();) {
            Map.Entry entry = (Map.Entry) itr.next();
            List list = (List) entry.getValue();
            int[] indexes = new int[list.size()];
            int i = 0;
            for (Iterator itr2 = list.iterator(); itr2.hasNext();) {
                Integer x = (Integer) itr2.next();
                indexes[i++] = x;
            }
            entry.setValue(indexes);
        }

        return parsedQuery.toString();
    }

    /**
     * Returns the indexes for a parameter.
     *
     * @param name parameter name
     * @return parameter indexes
     */
    private int[] getIndexes(String name) {
        int[] indexes = (int[]) indexMap.get(name.toLowerCase());
        if (indexes == null) {
            throw new IllegalArgumentException("Parameter not found: " + name);
        }
        return indexes;
    }

    /**
     * gets sorted values.
     *
     * @return the sorted values
     */
    private List getSortedValues() {
        List<Object> result = new LinkedList<>();
        Map<Integer, Object> map = new TreeMap<>();
        for (Object name : indexMap.keySet()) {
            int[] indexes = getIndexes(name.toString());
            for (int i = 0; i < indexes.length; i++) {
                if (values.containsKey(name.toString())) {
                    Object value = values.get(name.toString());
                    map.put(indexes[i], value);
                } else {
                    if (!missValues.contains(name.toString())){
                        missValues.add(name.toString());
                    }
                }
            }
        }

        for (Map.Entry<Integer, Object> entry : map.entrySet()) {
            result.add(entry.getValue());
        }

        return result;
    }

	/**
	 * Gets the index map.
	 *
	 * @return the index map
	 */
	public Map getIndexMap() {
		return indexMap;
	}     
}
