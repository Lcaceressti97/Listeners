package hn.com.tigo.amsys.manager.entity;

import hn.com.tigo.amsys.manager.dto.DataDTO;
import hn.com.tigo.amsys.util.AmsysConstantsDriver;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * This Class manages the execution of queries to data base returning a data DTO response.
 *
 * @author Yuny Rene Rodriguez Perez <mailto:yunirene@hotmail.com />
 * @version 1.0.1
 * @see 
 * @since 05-14-2018 10:15:08 AM 2018
 */

public class DataEntity extends EntityBase<DataDTO> {

	/** The _core select. */
	private String _coreSelectWithSchema;
	
	/** Attribute that determine _coreSelectWithNoSchema. */
	private String _coreSelectWithNoSchema;

	/**
	 * Instantiates a new meta data entity.
	 *
	 * @param sessionBase
	 *            the session base
	 * @throws PersistenceException
	 *             the persistence exception
	 */
	public DataEntity(SessionBase sessionBase) throws PersistenceException {
		super(sessionBase);
		_coreSelectWithSchema = "SELECT A.TIPO, A.CONTRATO,A.CLIENTE, A.LISTAPRECIO,A.TIPOVENTA,A.FECHAINI,A.CONTRATOPRINCIPAL,A.VENDEDOR,A.OBSERVACIONES,A.ESTADO, A.DETALLEESTADO, B.CONEXION, "
				+ " (SELECT NVL (SUM (D.SALDO), 0) SALDO FROM FACPENDIENTEV D WHERE     D.CIA = '503' AND D.LINEA IS NOT NULL AND D.SALDO != 0  AND D.ESTADO = 'A'  AND D.CLIENTE = A.CLIENTE) "
				+ " SALDO,G.IDPRODUCTO PAQUETE_DTH, G.CANTIDAD RECARGA_DTH, G.DURACION, G.TIPOCONDICION TIPO_CONDICION_DTH, G.SUBTIPO SUBTIPO_DTH "
				+ " FROM VENCONTRATO A, VENCONEXION B  LEFT JOIN (SELECT E.NUMSERVICIO, "
				+ " E.CONEXION, E.CONTRATO, E.SERVICIO, F.IDPRODUCTO, F.DURACION, F.CANTIDAD, F.TIPOCONDICION, F.SUBTIPO "
				+ " FROM AMSYS.VENCONEXIONSERVICIO E, AMSYS.TELMAPEODTHMOVIL F WHERE E.SERVICIO = '<SERVICIO>' AND F.IDPRODUCTO = '<IDPRODUCTO>') G "
				+ " ON B.CONEXION = G.CONEXION WHERE A.CLIENTE = <CLIENTE> AND B.CONTRATO = A.CONTRATO AND A.ESTADO = 'A' AND A.DETALLEESTADO = 'ACT' ";
		
		_coreSelectWithNoSchema = "SELECT A.TIPO, A.CONTRATO,A.CLIENTE, A.LISTAPRECIO,A.TIPOVENTA,A.FECHAINI,A.CONTRATOPRINCIPAL,A.VENDEDOR,A.OBSERVACIONES,A.ESTADO, A.DETALLEESTADO, B.CONEXION, "
				+ " (SELECT NVL (SUM (D.SALDO), 0) SALDO FROM FACPENDIENTEV D WHERE     D.CIA = '503' AND D.LINEA IS NOT NULL AND D.SALDO != 0  AND D.ESTADO = 'A'  AND D.CLIENTE = A.CLIENTE) "
				+ " SALDO,G.IDPRODUCTO PAQUETE_DTH, G.CANTIDAD RECARGA_DTH, G.DURACION, G.TIPOCONDICION TIPO_CONDICION_DTH, G.SUBTIPO SUBTIPO_DTH "
				+ " FROM VENCONTRATO A, VENCONEXION B  LEFT JOIN (SELECT E.NUMSERVICIO, "
				+ " E.CONEXION, E.CONTRATO, E.SERVICIO, F.IDPRODUCTO, F.DURACION, F.CANTIDAD, F.TIPOCONDICION, F.SUBTIPO "
				+ " FROM VENCONEXIONSERVICIO E, TELMAPEODTHMOVIL F WHERE E.SERVICIO = '<SERVICIO>' AND F.IDPRODUCTO = '<IDPRODUCTO>') G "
				+ " ON B.CONEXION = G.CONEXION WHERE A.CLIENTE = <CLIENTE> AND B.CONTRATO = A.CONTRATO AND A.ESTADO = 'A' AND A.DETALLEESTADO = 'ACT' ";
	}
	
	/* (non-Javadoc)
	 * @see hn.com.tigo.josm.persistence.core.EntityBase#fillList(java.sql.ResultSet)
	 */
	@Override
	protected final ArrayList<DataDTO> fillList(ResultSet result) throws PersistenceException {
		DataDTO dto;
		ArrayList<DataDTO> lista = new ArrayList<DataDTO>();
		try {
			while (result.next()) {
				dto = new DataDTO();
				dto.setContrato(result.getString("contrato"));
				dto.setCliente(result.getString("cliente"));
				dto.setListaprecio(result.getString("listaprecio"));
				dto.setTipoventa(result.getString("tipoventa"));
				dto.setFechaini(result.getString("fechaini"));
				dto.setContratoprincipal(result.getString("contratoprincipal"));
				dto.setVendedor(result.getString("vendedor"));
				dto.setObservaciones(result.getString("observaciones"));
				dto.setEstado(result.getString("estado"));
				dto.setDetalleestado(result.getString("detalleestado"));
				dto.setConexion(result.getString("conexion"));
				dto.setTipo(result.getString("tipo"));
				dto.setSaldo(result.getString("saldo"));
				dto.setPaqueteDth(result.getString("paquete_dth"));
				dto.setRecargaDth(result.getString("recarga_dth"));
				dto.setDuracion(result.getString("duracion"));
				dto.setTipoCondicionDth(result.getString("tipo_condicion_dth"));
				dto.setSubtipoDth(result.getString("subtipo_dth"));
				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}
	}

	/**
	 * GetData.
	 *
	 * @param servicio the servicio
	 * @param idProducto the id producto
	 * @param cliente the cliente
	 * @param withSchema the with schema
	 * @return List<DataDTO>
	 * @throws PersistenceException the persistence exception
	 */
	public final List<DataDTO> getData(final String servicio, final String idProducto, final long cliente, final String withSchema)
			throws PersistenceException {
		String sql = null;
		
		if(withSchema.equalsIgnoreCase("true")) {
			sql = _coreSelectWithSchema;
		} else {
			sql = _coreSelectWithNoSchema;
		}
		
		sql = sql.replace(AmsysConstantsDriver.SERVICIO, servicio);
		sql = sql.replace(AmsysConstantsDriver.IDPRODUCTO, idProducto);
		sql = sql.replace(AmsysConstantsDriver.CLIENTE, String.valueOf(cliente));
		return executeSelectStatement(sql);
	}

}
