package hn.com.tigo.josm.drivers.as400.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

public class TCNTELEntity extends EntityBase<TCNTELEntity> {
	
	private String tcntel;
	
	public TCNTELEntity() {
		
	}

	public TCNTELEntity(final SessionBase sessionBase) throws PersistenceException {
		super(sessionBase);
	}

	@Override
	protected List<TCNTELEntity> fillList(final ResultSet resultSet) throws PersistenceException {
		
		final List<TCNTELEntity> tcntelList = new ArrayList<>();

		try {
			while (resultSet.next()) {
				final TCNTELEntity tcntelValue = new TCNTELEntity();
				tcntelValue.setTcntel(resultSet.getString("TCNTEL").trim());
				tcntelList.add(tcntelValue);
			}
		} catch (SQLException e) {
			throw new PersistenceException(e.getMessage(), e);
		}

		return tcntelList;
	}

	public String getTcntel() {
		return tcntel;
	}

	public void setTcntel(final String tcntel) {
		this.tcntel = tcntel;
	}

}
