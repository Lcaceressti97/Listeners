package hn.com.tigo.josm.orchestrator.adapter.ckg.mock;

import javax.ejb.Stateless;
import javax.jws.WebService;

import hn.com.tigo.josm.common.adapter.config.MockTaskConfig;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;
import hn.com.tigo.josm.common.exceptions.AdapterException;
import hn.com.tigo.josm.orchestrator.adapter.ckg.task.CkgGetTask;
import hn.com.tigo.josm.orchestrator.ckg.driver.core.CkgDriver;

/**
 * Mock class for {@link CkgGetTask}
 *
 * @author María de Lourdes Chaparro Candiani
 * @version 1.0.0
 * @since 15/05/2018 05:02:24 PM
 */
@WebService
@Stateless(mappedName = "CkgGetMockTask")
public class CkgGetMockTask extends CkgGetTask {

	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.orchestrator.adapter.ckg.task.CkgGetTask#executeDriverTask(hn.com.tigo.josm.orchestrator.ckg.driver.core.CkgDriver)
	 */
	@Override
	protected TaskResponseType executeDriverTask(final CkgDriver driver) throws AdapterException {
		final MockTaskConfig mockConfig = super.findMockTaskConfig(CkgGetMockTask.class.getSimpleName());
		return ResponseMock.responseMock(mockConfig);
	}

}
