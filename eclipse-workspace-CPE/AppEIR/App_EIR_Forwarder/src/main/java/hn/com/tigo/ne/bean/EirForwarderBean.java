package hn.com.tigo.ne.bean;

import hn.com.tigo.ne.common.jms.JmsWritter;
import hn.com.tigo.ne.common.nevents.EirEvent;

/**
 * EirForwarderBean.
 *
 * @author Gary Gonzalez Zepeda <mailto:ggzepeda@stefanini.com />
 * @version
 * @see
 * @since 22/10/2018 01:29:52 PM 2018
 */
public class EirForwarderBean extends JmsWritter<EirEvent> {

	/**
	 * Instantiates a new eir forwarder bean.
	 */
	public EirForwarderBean() {
		setClazz(EirEvent.class);
	}

}
