package hn.com.tigo.ne.bean;

import hn.com.tigo.ne.common.jms.JmsWritter;
import hn.com.tigo.ne.common.nevents.ScratchCardsEvent;


public class TigoSportsAgentBean extends JmsWritter<ScratchCardsEvent> {

	
	public TigoSportsAgentBean() {
		setClazz(ScratchCardsEvent.class);
	}
}
