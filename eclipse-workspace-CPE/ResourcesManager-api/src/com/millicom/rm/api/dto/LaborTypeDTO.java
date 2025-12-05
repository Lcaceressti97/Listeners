package com.millicom.rm.api.dto;

import java.io.Serializable;
import java.util.List;

public class LaborTypeDTO implements Serializable {

	/**
	 * The serialVersionUID
	 */
	private static final long serialVersionUID = 1L;

	private List<ProviderDTO> providers;
	private List<TaskTypeCategoryDTO> categories;
	
	public List<ProviderDTO> getProviders() {
		return providers;
	}
	
	public void setProviders(List<ProviderDTO> providers) {
		this.providers = providers;
	}
	
	public List<TaskTypeCategoryDTO> getCategories() {
		return categories;
	}
	
	public void setCategories(List<TaskTypeCategoryDTO> categories) {
		this.categories = categories;
	}
	
}
