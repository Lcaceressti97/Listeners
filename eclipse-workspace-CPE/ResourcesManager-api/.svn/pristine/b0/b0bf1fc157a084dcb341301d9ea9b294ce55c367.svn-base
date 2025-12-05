/*
 * Classname: EnumMaterialStatus.java
 * @version 21/03/2017
 * Copyright (c) Millicom
 */
package com.millicom.rm.api.enums;



/**
 * The Enum EnumMaterialStatus.
 */
public enum EnumMaterialStatus {

	/**
	 * The new.
	 */
	NEW("enum.materialstatus.new"),
	
	/**
	 * The pending.
	 */
	PENDING("enum.materialstatus.pending"),
	
	/**
	 * The rejected.
	 */
	REJECTED("enum.materialstatus.rejected"),
	
	/**
	 * The removed.
	 */
	REMOVED("enum.materialstatus.removed"),
	
	/**
	 * The returned.
	 */
	RETURNED("enum.materialstatus.returned"),
	
	/**
	 * The accepted.
	 */
	ACCEPTED("enum.materialstatus.accepted"),
	
	/**
	 * The consumed.
	 */
	CONSUMED("enum.materialstatus.consumed"),
	
	/**
	 * The defective.
	 */
	DEFECTIVE("enum.materialstatus.defective"),
	
	/**
	 * The stolen.
	 */
	STOLEN("enum.materialstatus.stolen"),
	
	/**
	 * The recovered.
	 */
	RECOVERED("enum.materialstatus.recovered");
	
	/**
	 * The label.
	 */
	private String label;

	/**
	 * Instantiates a new enum material status.
	 *
	 * @param label
	 *            the label
	 */
	private EnumMaterialStatus(String label) {
		this.label = label;
	}

	
	/**
	 * Gets the label.
	 *
	 * @return the label
	 */
	public String getLabel() {
		return label;
	}
	
	
	/**
	 * String to object.
	 *
	 * @param label
	 *            the label
	 * @return the enum material status
	 */
	public static EnumMaterialStatus stringToObject(String label) {
		if (label.equals("enum.materialstatus.pending")) {
			return PENDING;
		}
		if (label.equals("enum.materialstatus.rejected")) {
			return REJECTED;
		}
		if (label.equals("enum.materialstatus.removed")) {
			return REMOVED;
		}
		if (label.equals("enum.materialstatus.returned")) {
			return RETURNED;
		}
		if (label.equals("enum.materialstatus.accepted")) {
			return ACCEPTED;
		}
		if (label.equals("enum.materialstatus.consumed")) {
			return CONSUMED;
		}
		if (label.equals("enum.materialstatus.defective")) {
			return DEFECTIVE;
		}
		if (label.equals("enum.materialstatus.stolen")) {
			return STOLEN;
		}
		if (label.equals("enum.materialstatus.recovered")) {
			return RECOVERED;
		}
		return null;
	}

	
	/**
	 * Gets the material status for material report.
	 *
	 * @return the material status for material report
	 */
	public static EnumMaterialStatus[] getMaterialStatusForMaterialReport(){
		return new EnumMaterialStatus[]{NEW, PENDING, REJECTED, RETURNED, ACCEPTED, CONSUMED, DEFECTIVE, STOLEN, RECOVERED};
	}
}
