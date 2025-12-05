package com.millicom.rm.web.beans.business.manualDownload;


import java.io.Serializable;
import java.util.List;

import com.millicom.rm.entity.business.Labor;
import com.millicom.rm.web.common.GenericDataModel;

/**
 * ManualDownloadWarehouseLaborList.
 *
 * @author eaberrio@stefanini.com
 * @version 1.0
 * @since 03-oct-2016 11:23:20 2016
 */
public class ManualDownloadLaborList extends GenericDataModel<Labor> implements Serializable {

	/** Attribute that determine a Constant of serialVersionUID. */
	private static final long serialVersionUID = 1L;

	/**
	 * Instantiates a new manual download warehouse labor list.
	 *
	 * @param resultList the result list
	 */
	public ManualDownloadLaborList(List<Labor> resultList) {
		super(resultList);
	}
}
