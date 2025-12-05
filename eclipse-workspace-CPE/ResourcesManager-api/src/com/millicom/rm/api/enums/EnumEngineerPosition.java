package com.millicom.rm.api.enums;

/**
 * 
 * @author stefanini
 *
 */
public enum EnumEngineerPosition {
	AUXILIAR(1L),
	TECHNICIAN(2L),
	SUPERVISOR(3L);
	
	private Long id;

	private EnumEngineerPosition(Long id) {
		this.id = id;
	}

	/**
	 * @return the id
	 */
	public Long getId() {
		return id;
	}
	
}
