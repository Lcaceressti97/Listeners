/*
 * Copyright 2017 (C) Tigo Honduras
 */
package hn.com.tigo.cpe.cassandra.dao;

import java.io.Serializable;

/**
 * The Class TimePage.
 *
 * @author Leonardo Vijil
 * @since 16-12-2021 04:26:14 PM
 */
public class TimePage extends Page implements Serializable {

	private static final long serialVersionUID = -8926665973736770809L;

	private final Long startTime;

	private final Long endTime;

	private final boolean asc;

	public TimePage(final int limit, final long startTime, final  long endTime, final boolean asc) {
		super(limit, null);
		this.startTime = startTime;
		this.endTime = endTime;
		this.asc = asc;
	}

	public Long getStartTime() {
		return startTime;
	}

	public Long getEndTime() {
		return endTime;
	}

	public boolean isAsc() {
		return asc;
	}

}
