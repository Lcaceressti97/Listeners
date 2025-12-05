package hn.com.tigo.ne.bean;

import hn.com.tigo.ne.common.jms.JmsWritter;
import hn.com.tigo.ne.common.nevents.EirEvent;

/**
 * EirAgentBean.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version 
 * @see 
 * @since 22/10/2018 03:08:42 PM 2018
 */
public class EirAgentBean extends JmsWritter<EirEvent> {

	/**
	 * Instantiates a new eir forwarder bean.
	 */
	public EirAgentBean() {
		setClazz(EirEvent.class);
	}
}
