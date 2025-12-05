/**
 * Copyright (c) Tigo Honduras.
 */
package hn.com.tigo.josm.orchestrator.adapter.siebel.mock;

import javax.ejb.Stateless;
import javax.jws.WebService;

import hn.com.tigo.cpe.siebel.driver.core.SiebelDriver;
import hn.com.tigo.josm.common.adapter.config.MockTaskConfig;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.adapter.task.Task;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.siebel.task.SiebelCreateAssetTask;

/**
 * Mock for {@link SiebelCreateAssetTask}.
 *
 * @author David Diaz
 * @version 1.0
 * @since 11/05/2018 2:37 P.M.
 */
@WebService
@Stateless(mappedName = "SiebelCreateAssetMockTask")
public class SiebelCreateAssetMockTask extends SiebelCreateAssetTask implements Task {

	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.tigo.josm.orchestrator.adapter.siebel.task.SiebelCreateAssetTask#
	 * executeDriverTask(hn.com.tigo.josm.siebel.driver.core.SiebelDriver)
	 */
	@Override
	protected TaskResponseType executeDriverTask(final SiebelDriver driver) throws AdapterException {
		final MockTaskConfig mockConfig = findMockTaskConfig(SiebelCreateAssetMockTask.class.getSimpleName());
		return ResponseMock.responseMock(mockConfig);
	}
}
