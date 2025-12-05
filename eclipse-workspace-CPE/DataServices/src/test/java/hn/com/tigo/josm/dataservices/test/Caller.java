package hn.com.tigo.josm.dataservices.test;

import java.util.concurrent.Callable;

public interface Caller {
	public <V> V call(Callable<V> callable) throws Exception;
}
