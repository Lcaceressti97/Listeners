/**
 * 
 */
package com.millicom.rm.api.enums;

/**
 * @author aportiz@stefanini.com
 *
 */
public enum MaterialTypeCategory {

	/**
	 * The rg cable.
	 */
	RG_CABLE("message.label.common.materialType.rg_cable"),

	/**
	 * The rg connector.
	 */
	RG_CONNECTOR("message.label.common.materialType.rg_connector"),

	/**
	 * The rg divisor.
	 */
	RG_DIVISOR("message.label.common.materialType.rg_divisor"),

	/**
	 * The rg tap.
	 */
	RG_TAP("message.label.common.materialType.rg_tap"),

	/**
	 * The accessories and filters.
	 */
	ACCESSORIES_AND_FILTERS("message.label.common.materialType.accessories_and_filters"),

	/**
	 * The fittings.
	 */
	FITTINGS("message.label.common.materialType.fittings"),

	/**
	 * The complementary material.
	 */
	COMPLEMENTARY_MATERIAL("message.label.common.materialType.complementary_material"),

	/**
	 * The telephone equipment.
	 */
	TELEPHONE_EQUIPMENT("message.label.common.materialType.telephone_equipment"),

	/**
	 * The accessory cable.
	 */
	ACCESSORY_CABLE("message.label.common.materialType.accessory_cable"),

	/**
	 * The DOCSI s3_0_ mode m_ cable.
	 */
	DOCSIS3_0_MODEM_CABLE("message.label.common.materialType.docsis_3_0_modem_cable"),

	/**
	 * The DOCSI s2_0_ mode m_ cable.
	 */
	DOCSIS2_0_MODEM_CABLE("message.label.common.materialType.docsis_2_0_modem_cable"),

	/**
	 * The top box set sd.
	 */
	TOP_BOX_SET_SD("message.label.common.materialType.top_box_set_sd"),

	/**
	 * The top box set hd.
	 */
	TOP_BOX_SET_HD("message.label.common.materialType.top_box_set_hd"),

	/**
	 * The top box set hd dvr.
	 */
	TOP_BOX_SET_HD_DVR("message.label.common.materialType.top_box_set_hd_dvr"),

	/**
	 * The top box set dvb.
	 */
	TOP_BOX_SET_DVB("message.label.common.materialType.top_box_set_dvb"),

	/**
	 * The D_ emt a_3_0.
	 */
	D_EMTA_3_0("message.label.common.materialType.d_emta_3_0"),

	/**
	 * The D_ emt a_2_0.
	 */
	D_EMTA_2_0("message.label.common.materialType.d_emta_2_0"),

	/**
	 * The analog phone.
	 */
	ANALOG_PHONE("message.label.common.materialType.analog_phone"),

	/**
	 * The remote control.
	 */
	REMOTE_CONTROL("message.label.common.materialType.remote_control"),

	/**
	 * The ip camera.
	 */
	IP_CAMERA("message.label.common.materialType.ip_camera"),

	/**
	 * The equipment collected generic.
	 */
	EQUIPMENT_COLLECTED_GENERIC("message.label.common.materialType.equipment_collected_generic");

	/**
	 * The Constant EXTERNAL_REF_ID_PREFIX.
	 */
	public static final String EXTERNAL_REF_ID_SUFFIX = "ExternalRefID";

	/**
	 * Material type
	 */
	private String materialTypeCategory;

	/**
	 * Constructor
	 * 
	 * @param type
	 */
	private MaterialTypeCategory(String materialTypeCategory) {
		this.materialTypeCategory = materialTypeCategory;
	}

	/**
	 * Returns the material type
	 * 
	 * @return
	 */
	public String getMaterialTypeCategory() {
		return materialTypeCategory;
	}

}
