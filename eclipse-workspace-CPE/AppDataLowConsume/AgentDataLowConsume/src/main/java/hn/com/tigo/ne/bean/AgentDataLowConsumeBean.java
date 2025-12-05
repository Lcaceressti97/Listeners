package hn.com.tigo.ne.bean;

import hn.com.tigo.ne.common.jms.JmsWritter;
import hn.com.tigo.ne.common.nevents.CbsOcepEvent;

/**
 * This class AgentDataLowConsumeBean is needed for reading messages obtained from queues.
 *
 * @author Yuny Rene Rodriguez Perez <mailto: yrperez@stefanini.com />
 * @version 1.0.0
 * @see 
 */
public class AgentDataLowConsumeBean extends JmsWritter<CbsOcepEvent> {

	/**
	 * Instantiates a new 80/100 agent bean.
	 */
	public AgentDataLowConsumeBean() {
		setClazz(CbsOcepEvent.class);
	}
}
