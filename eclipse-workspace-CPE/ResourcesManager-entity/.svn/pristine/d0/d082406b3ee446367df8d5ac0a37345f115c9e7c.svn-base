/**
 * 
 */
package com.millicom.rm.entity.business;

import javax.persistence.Cacheable;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import com.millicom.rm.api.entity.EntityBase;

/**
 * @author Administrador
 *
 */
@Entity
@Table(name = "RM_NODE_OPERATIVE_STATE")
@Cacheable(false)
public class NodeOperativeState extends EntityBase {

    private static final long serialVersionUID = 1L;

    @Id
    private Long id;

    private String name;

    /**
     * @return the id
     */
    public Long getId() {
	return id;
    }

    /**
     * @param id
     *            the id to set
     */
    public void setId(Long id) {
	this.id = id;
    }

    /**
     * @return the name
     */
    public String getName() {
	return name;
    }

    /**
     * @param name
     *            the name to set
     */
    public void setName(String name) {
	this.name = name;
    }

}
