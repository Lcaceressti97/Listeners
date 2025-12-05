package hn.com.tigo.josm.drivers.as400.entity;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

public class ZipBL1Entity extends EntityBase<ZipBL1Entity>{

	private static final String QUERY = "SELECT ZIMSI FROM GXSERDTA.IZIPBL3 WHERE ZICC = ?";
	
	private String _zicc;
	
	private String _zimsi;
	
	public ZipBL1Entity(){
		super();
	}
	
	public ZipBL1Entity(final SessionBase sessionBase) throws PersistenceException{
		super(sessionBase);
	}
	
	public String getZicc() {
		return _zicc;
	}

	public void setZicc(String zicc) {
		this._zicc = zicc;
	}

	public String getZimsi() {
		return _zimsi;
	}

	public void setZimsi(String zimsi) {
		this._zimsi = zimsi;
	}

	@Override
	protected List<ZipBL1Entity> fillList(ResultSet resultSet)
			throws PersistenceException {
		final List<ZipBL1Entity> result = new ArrayList<ZipBL1Entity>();
		try {
			while(resultSet.next()){
				final ZipBL1Entity entity = new ZipBL1Entity();
				entity.setZimsi(resultSet.getString("ZIMSI"));
				result.add(entity);
			}
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}
		return result;
	}
	
	public List<ZipBL1Entity> selectRows(final String zicc) throws PersistenceException{
		final List<ZipBL1Entity> result = super.executeSelectStatement(QUERY, zicc);
		return result;
	}

}
