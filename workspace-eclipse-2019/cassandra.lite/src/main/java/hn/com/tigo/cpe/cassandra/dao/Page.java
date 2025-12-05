/*
 * Copyright 2017 (C) Tigo Honduras
 */
package hn.com.tigo.cpe.cassandra.dao;

import java.util.UUID;

/**
 * The Class Page.
 *
 * @author Leonardo Vijil
 * @since 16-12-2021 04:26:14 PM
 */
public class Page {
	
	protected final int limit;
	
	protected final UUID idOffset;

	public Page(int limit, String idOffset) {
		this.limit = limit;
		this.idOffset = idOffset != null && !idOffset.isEmpty() ? UUID.fromString(idOffset) : null;
	}

	public int getLimit() {
		return limit;
	}

	public UUID getIdOffset() {
		return idOffset;
	}

}
