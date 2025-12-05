/**
 * 
 */
package com.millicom.rm.entity.business;

import java.util.Date;

import javax.persistence.Cacheable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;
import javax.persistence.Transient;

import com.millicom.rm.api.entity.EntityBase;

/**
 * @author aportiz@stefanini.com
 *
 */
@Entity
@Table(name = "RM_NODE_EVENT_HISTORY")
@Cacheable(false)
public class NodeEventHistory extends EntityBase {

    @Transient
    private static final long serialVersionUID = 1L;

    @Id
    @SequenceGenerator(name = "RM_NODE_EVENT_HISTORY_SEQ_GEN", sequenceName = "SEQ_NODE_EVENT_HISTORY", allocationSize = 1)
    @GeneratedValue(generator = "RM_NODE_EVENT_HISTORY_SEQ_GEN", strategy = GenerationType.SEQUENCE)
    private Long id;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "CAUSE")
    private NodeEventCause cause;

    @OneToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "OPERATIVE_STATE")
    private NodeOperativeState operativeState;

    @Column(name = "RESOLUTION_TIME")
    private Long resolutionTime;

    @Column(name = "EVENT_DATE")
    @Temporal(TemporalType.TIMESTAMP)
    private Date eventDate;

    @Column(name = "EVENT_RESPONSIBLE")
    private String eventResponsible;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "NODE_ID", nullable = false)
    private Node node;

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
     * @return the cause
     */
    public NodeEventCause getCause() {
	return cause;
    }

    /**
     * @param cause
     *            the cause to set
     */
    public void setCause(NodeEventCause cause) {
	this.cause = cause;
    }

    /**
     * @return the operativeState
     */
    public NodeOperativeState getOperativeState() {
	return operativeState;
    }

    /**
     * @param operativeState
     *            the operativeState to set
     */
    public void setOperativeState(NodeOperativeState operativeState) {
	this.operativeState = operativeState;
    }

    /**
     * @return the resolutionTime
     */
    public Long getResolutionTime() {
	return resolutionTime;
    }

    /**
     * @param resolutionTime
     *            the resolutionTime to set
     */
    public void setResolutionTime(Long resolutionTime) {
	this.resolutionTime = resolutionTime;
    }

    /**
     * @return the eventDate
     */
    public Date getEventDate() {
	return eventDate;
    }

    /**
     * @param eventDate
     *            the eventDate to set
     */
    public void setEventDate(Date eventDate) {
	this.eventDate = eventDate;
    }

    /**
     * @return the eventResponsible
     */
    public String getEventResponsible() {
	return eventResponsible;
    }

    /**
     * @param eventResponsible
     *            the eventResponsible to set
     */
    public void setEventResponsible(String eventResponsible) {
	this.eventResponsible = eventResponsible;
    }

    /**
     * @return the node
     */
    public Node getNode() {
	return node;
    }

    /**
     * @param node
     *            the node to set
     */
    public void setNode(Node node) {
	this.node = node;
    }

}
