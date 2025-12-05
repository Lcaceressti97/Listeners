/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package hn.com.tigo.josm.tigoapi.rulesengine.links;

import java.util.HashMap;
import java.util.Map;


/**
 * A factory for creating Link objects for TigoApiDriver project.
 *
 * @author Hsabillon <mailto:hsabillon@stefaninicolombia.com/>
 * @version 1.0.0
 * @since 27/04/2016
 */

public class LinkFactory {
    
    /** The Constant LINKS. */
    private static final Map<String, Link<?>> LINKS = new HashMap<>();
    static {
        LINKS.put("ANDBoolean", new AndBooleanComparatorLink());
        LINKS.put("ORBoolean", new OrBooleanComparatorLink());
    }
    
    /**
     * Method responsible to gets the comparator according to paramType
     * and return the key to a generic object LINK
     *
     * @param SpecifiedLink the specified link
     * @param paramType the param type
     * @return the comparator
     */
    public static Link<?> getComparator(LinkTypes SpecifiedLink, Class<?>paramType) {
            String key = SpecifiedLink.toString();
            if (Number.class.isAssignableFrom(paramType)) {
                key += "Number";
            } else if (String.class.isAssignableFrom(paramType)) {
                key += "String";
            } else if (Boolean.class.isAssignableFrom(paramType)){
                key += "Boolean";
            }
            return LINKS.get(key);
    }
}
