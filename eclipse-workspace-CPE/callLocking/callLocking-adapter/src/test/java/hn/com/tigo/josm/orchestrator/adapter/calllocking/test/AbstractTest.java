package hn.com.tigo.josm.orchestrator.adapter.calllocking.test;

import javax.ejb.embeddable.EJBContainer;

import hn.com.tigo.josm.common.adapter.dto.ParameterType;
import hn.com.tigo.josm.common.adapter.dto.TaskResponseType;

public class AbstractTest {

	/** The container. */
	protected static EJBContainer container;

	/**
	 * Instantiates a new abstract test.
	 *
	 * @throws Exception
	 *             the exception
	 */
	public AbstractTest() throws Exception {
		container = EjbContainerContext.INSTANCE.getContainer();
	}

	protected void imprimir(TaskResponseType response, String component) {
		System.out.println("\n" + component);
		System.out.println(response.getResponseCode());
		System.out.println(response.getResponseDescription());
		System.out.println(response.getParameters().getParameter().get(0).getName());
		System.out.println(response.getParameters().getParameter().get(0).getValue());
		System.out.println(response.getParameters().getParameter().get(1).getName());
		System.out.println(response.getParameters().getParameter().get(1).getValue());

	}

	protected ParameterType setParameterType(String name, String value) {
		ParameterType parameter = new ParameterType();
		parameter.setName(name);
		parameter.setValue(value);
		return parameter;
	}
}
