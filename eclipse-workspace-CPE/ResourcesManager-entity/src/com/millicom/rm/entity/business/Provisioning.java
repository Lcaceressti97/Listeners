package com.millicom.rm.entity.business;

import java.io.Serializable;
import javax.persistence.*;

import com.millicom.rm.api.entity.EntityBase;


/**
 * The persistent class for the RM_PROVISIONING database table.
 * 
 */
@Entity
@Table(name="RM_PROVISIONING")
@NamedQuery(name="Provisioning.findAll", query="SELECT p FROM Provisioning p")
public class Provisioning extends EntityBase implements Serializable {
	
	
	/** The Constant serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/** The id. */
	@Id
	@SequenceGenerator(name="RM_PROVISIONING_ID", sequenceName="SEQ_PROVISIONING")
	@GeneratedValue(strategy=GenerationType.SEQUENCE, generator="RM_PROVISIONING_ID")
	private Long id;

	/** The level 1. */
	@Column(name="LEVEL_1")
	private String level1;

	/** The level 10. */
	@Column(name="LEVEL_10")
	private String level10;

	/** The level 2. */
	@Column(name="LEVEL_2")
	private String level2;

	/** The level 3. */
	@Column(name="LEVEL_3")
	private String level3;

	/** The level 4. */
	@Column(name="LEVEL_4")
	private String level4;

	/** The level 5. */
	@Column(name="LEVEL_5")
	private String level5;

	/** The level 6. */
	@Column(name="LEVEL_6")
	private String level6;

	/** The level 7. */
	@Column(name="LEVEL_7")
	private String level7;

	/** The level 8. */
	@Column(name="LEVEL_8")
	private String level8;

	/** The level 9. */
	@Column(name="LEVEL_9")
	private String level9;

	/** The provisioning action. */
	@Column(name="PROVISIONING_ACTION")
	private String provisioningAction;

	/** The provisioning comment. */
	@Column(name="PROVISIONING_COMMENT")
	private String provisioningComment;

	/** The provisioning status. */
	@Column(name="PROVISIONING_STATUS")
	private String provisioningStatus;

	/** The request. */
	@Lob
	private String request;

	/** The response. */
	@Lob
	private String response;

	/** The Service. */
	//bi-directional many-to-one association to Service
//	@ManyToOne(fetch = FetchType.LAZY)
//	@JoinColumn(name="SERVICE_EXT_REF_ID")
//	private Service Service;

	/** The Task. */
	//bi-directional many-to-one association to Task
//	@ManyToOne(fetch = FetchType.LAZY)
//	private Task Task;

	/** The Warehouse material. */
	//bi-directional many-to-one association to WarehouseMaterial
	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name="WH_MATERIAL_ID")
	private WarehouseMaterial WarehouseMaterial;

	/**
	 * Instantiates a new provisioning.
	 */
	public Provisioning() {
	}

	/**
	 * Gets the level 1.
	 *
	 * @return the level 1
	 */
	public String getLevel1() {
		return this.level1;
	}

	/**
	 * Sets the level 1.
	 *
	 * @param level1 the new level 1
	 */
	public void setLevel1(String level1) {
		this.level1 = level1;
	}

	/**
	 * Gets the level 10.
	 *
	 * @return the level 10
	 */
	public String getLevel10() {
		return this.level10;
	}

	/**
	 * Sets the level 10.
	 *
	 * @param level10 the new level 10
	 */
	public void setLevel10(String level10) {
		this.level10 = level10;
	}

	/**
	 * Gets the level 2.
	 *
	 * @return the level 2
	 */
	public String getLevel2() {
		return this.level2;
	}

	/**
	 * Sets the level 2.
	 *
	 * @param level2 the new level 2
	 */
	public void setLevel2(String level2) {
		this.level2 = level2;
	}

	/**
	 * Gets the level 3.
	 *
	 * @return the level 3
	 */
	public String getLevel3() {
		return this.level3;
	}

	/**
	 * Sets the level 3.
	 *
	 * @param level3 the new level 3
	 */
	public void setLevel3(String level3) {
		this.level3 = level3;
	}

	/**
	 * Gets the level 4.
	 *
	 * @return the level 4
	 */
	public String getLevel4() {
		return this.level4;
	}

	/**
	 * Sets the level 4.
	 *
	 * @param level4 the new level 4
	 */
	public void setLevel4(String level4) {
		this.level4 = level4;
	}

	/**
	 * Gets the level 5.
	 *
	 * @return the level 5
	 */
	public String getLevel5() {
		return this.level5;
	}

	/**
	 * Sets the level 5.
	 *
	 * @param level5 the new level 5
	 */
	public void setLevel5(String level5) {
		this.level5 = level5;
	}

	/**
	 * Gets the level 6.
	 *
	 * @return the level 6
	 */
	public String getLevel6() {
		return this.level6;
	}

	/**
	 * Sets the level 6.
	 *
	 * @param level6 the new level 6
	 */
	public void setLevel6(String level6) {
		this.level6 = level6;
	}

	/**
	 * Gets the level 7.
	 *
	 * @return the level 7
	 */
	public String getLevel7() {
		return this.level7;
	}

	/**
	 * Sets the level 7.
	 *
	 * @param level7 the new level 7
	 */
	public void setLevel7(String level7) {
		this.level7 = level7;
	}

	/**
	 * Gets the level 8.
	 *
	 * @return the level 8
	 */
	public String getLevel8() {
		return this.level8;
	}

	/**
	 * Sets the level 8.
	 *
	 * @param level8 the new level 8
	 */
	public void setLevel8(String level8) {
		this.level8 = level8;
	}

	/**
	 * Gets the level 9.
	 *
	 * @return the level 9
	 */
	public String getLevel9() {
		return this.level9;
	}

	/**
	 * Sets the level 9.
	 *
	 * @param level9 the new level 9
	 */
	public void setLevel9(String level9) {
		this.level9 = level9;
	}

	/**
	 * Gets the provisioning action.
	 *
	 * @return the provisioning action
	 */
	public String getProvisioningAction() {
		return this.provisioningAction;
	}

	/**
	 * Sets the provisioning action.
	 *
	 * @param provisioningAction the new provisioning action
	 */
	public void setProvisioningAction(String provisioningAction) {
		this.provisioningAction = provisioningAction;
	}

	/**
	 * Gets the provisioning comment.
	 *
	 * @return the provisioning comment
	 */
	public String getProvisioningComment() {
		return this.provisioningComment;
	}

	/**
	 * Sets the provisioning comment.
	 *
	 * @param provisioningComment the new provisioning comment
	 */
	public void setProvisioningComment(String provisioningComment) {
		this.provisioningComment = provisioningComment;
	}

	/**
	 * Gets the provisioning status.
	 *
	 * @return the provisioning status
	 */
	public String getProvisioningStatus() {
		return this.provisioningStatus;
	}

	/**
	 * Sets the provisioning status.
	 *
	 * @param provisioningStatus the new provisioning status
	 */
	public void setProvisioningStatus(String provisioningStatus) {
		this.provisioningStatus = provisioningStatus;
	}

	/**
	 * Gets the request.
	 *
	 * @return the request
	 */
	public String getRequest() {
		return this.request;
	}

	/**
	 * Sets the request.
	 *
	 * @param request the new request
	 */
	public void setRequest(String request) {
		this.request = request;
	}

	/**
	 * Gets the response.
	 *
	 * @return the response
	 */
	public String getResponse() {
		return this.response;
	}

	/**
	 * Sets the response.
	 *
	 * @param response the new response
	 */
	public void setResponse(String response) {
		this.response = response;
	}

	/**
	 * Gets the service.
	 *
	 * @return the service
	 */
//	public Service getService() {
//		return this.Service;
//	}

	/**
	 * Sets the service.
	 *
	 * @param Service the new service
	 */
//	public void setService(Service Service) {
//		this.Service = Service;
//	}

	/**
	 * Gets the task.
	 *
	 * @return the task
	 */
//	public Task getTask() {
//		return this.Task;
//	}

	/**
	 * Sets the task.
	 *
	 * @param Task the new task
	 */
//	public void setTask(Task Task) {
//		this.Task = Task;
//	}

	/**
	 * Gets the warehouse material.
	 *
	 * @return the warehouse material
	 */
	public WarehouseMaterial getWarehouseMaterial() {
		return this.WarehouseMaterial;
	}

	/**
	 * Sets the warehouse material.
	 *
	 * @param WarehouseMaterial the new warehouse material
	 */
	public void setWarehouseMaterial(WarehouseMaterial WarehouseMaterial) {
		this.WarehouseMaterial = WarehouseMaterial;
	}

	/* (non-Javadoc)
	 * @see com.millicom.rm.api.entity.EntityBase#getId()
	 */
	public Long getId() {
		return this.id;
	}
	
	/**
	 * Sets the id.
	 *
	 * @param id the new id
	 */
	public void setId(Long id) {
		this.id = id;
	}

}