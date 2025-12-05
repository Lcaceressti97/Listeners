package hn.com.tigo.ne.bean;

import hn.com.tigo.ne.common.jms.JmsWritter;
import hn.com.tigo.ne.common.nevents.TigoSportsEvent;


public class TigoSportsForwarderBean extends JmsWritter<TigoSportsEvent> {

	public TigoSportsForwarderBean() {
		setClazz(TigoSportsEvent.class);
	}

}
