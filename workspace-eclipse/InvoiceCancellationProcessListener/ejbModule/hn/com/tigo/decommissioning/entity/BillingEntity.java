package hn.com.tigo.decommissioning.entity;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import hn.com.tigo.decommissioning.dto.BillingDTO;
import hn.com.tigo.decommissioning.dto.InvoiceDetailDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;

/**
 * This class provides the entity for the BillingDTO object, it contains a
 * series of SQL queries.
 *
 * @author Laurent G. Caceres
 * @version 1.0.0
 * @since 29/01/2024
 */
public class BillingEntity extends EntityBase<BillingDTO> {

	/** The core select. */
	private String _coreSelect;
	private String _coreUpdateStatus;

	/**
	 * Instantiates a new billing entity.
	 *
	 * @param sessionBase the session base
	 * @throws PersistenceException the persistence exception
	 */
	public BillingEntity(final SessionBase sessionBase) throws PersistenceException {
		super(sessionBase);
		 _coreSelect = "SELECT * FROM MEA_BILLING WHERE STATUS = 0 OR STATUS = 1";
		_coreUpdateStatus = "UPDATE MEA_BILLING SET STATUS = ? WHERE ID = ?";

	}

	/**
	 * Fill list.
	 *
	 * @param result the result
	 * @return the array list
	 * @throws PersistenceException the persistence exception
	 */
	@Override
	protected final ArrayList<BillingDTO> fillList(ResultSet result) throws PersistenceException {
		BillingDTO dto;
		ArrayList<BillingDTO> lista = new ArrayList<>();
		try {
			while (result.next()) {
				dto = new BillingDTO();
				dto.setId(result.getLong("ID"));
				dto.setInvoiceNo(result.getString("INVOICE_NO"));
				dto.setInvoiceType(result.getString("INVOICE_TYPE"));
				dto.setIdReference(result.getLong("ID_REFERENCE"));
				dto.setAcctCode(result.getString("ACCTCODE"));
				dto.setPrimaryIdentity(result.getString("PRIMARY_IDENTITY"));
				dto.setDocumentNo(result.getString("DOCUMENT_NO"));
				dto.setDiplomaticCardNo(result.getString("DIPLOMATIC_CARD_NO"));
				dto.setCorrelativeOrdenExemptNo(result.getString("CORRELATIVE_ORDEN_EXEMPT_NO"));
				dto.setCorrelativeCertificateExoNo(result.getString("CORRELATIVE_CERTIFICATE_EXO_NO"));
				dto.setXml(result.getString("XML"));
				dto.setCai(result.getString("CAI"));
				dto.setCustomer(result.getString("CUSTOMER"));
				dto.setSeller(result.getString("SELLER"));
				dto.setCashierName(result.getString("CASHIER_NAME"));
				dto.setWarehouse(result.getString("WAREHOUSE"));
				dto.setAgency(result.getString("AGENCY"));
				dto.setDueDate(result.getDate("DUE_DATE"));
				dto.setInitialRank(result.getString("INITIAL_RANK"));
				dto.setFinalRank(result.getString("FINAL_RANK"));
				dto.setSubtotal(result.getDouble("SUBTOTAL"));
				dto.setExchangeRate(result.getDouble("EXCHANGE_RATE"));
				dto.setDiscount(result.getDouble("DISCOUNT"));
				dto.setDiscountPercentage(result.getDouble("DISCOUNT_PERCENTAGE"));
				dto.setTax(result.getDouble("TAX"));
				dto.setAmountTax(result.getDouble("AMOUNT_TAX"));
				dto.setAmountExo(result.getDouble("AMOUNT_EXO"));
				dto.setAmountTotal(result.getDouble("AMOUNT_TOTAL"));
				dto.setAuthorizingUser(result.getString("AUTHORIZING_USER"));
				dto.setAuthorizationDate(result.getDate("AUTHORIZATION_DATE"));
				dto.setUserIssued(result.getString("USER_ISSUED"));
				dto.setDateOfIssue(result.getDate("DATE_OF_ISSUE"));
				dto.setExonerationStatus(result.getLong("EXONERATION_STATUS"));
				dto.setStatus(result.getLong("STATUS"));
				dto.setCreated(result.getDate("CREATED"));
				dto.setIdBranchOffices(result.getLong("ID_BRANCH_OFFICES"));
				dto.setChannel(result.getLong("CHANNEL"));
				// Obtener los detalles de la factura
				List<InvoiceDetailDTO> invoiceDetails = getInvoiceDetailsByBillingId(dto.getId());
				dto.setInvoiceDetails(invoiceDetails);
				lista.add(dto);
			}
			return lista;
		} catch (SQLException e) {
			throw new PersistenceException(PersistenceError.SQL, e);
		}
	}

    /**
     * Método para obtener los detalles de la factura a partir del ID de la factura.
     *
     * @param billingId el ID de la factura
     * @return la lista de detalles de la factura
     * @throws PersistenceException la excepción de persistencia
     */
	private List<InvoiceDetailDTO> getInvoiceDetailsByBillingId(Long billingId) throws PersistenceException {
	    List<InvoiceDetailDTO> details = new ArrayList<>();

	    String query = "SELECT * FROM MEA_INVOICE_DETAIL WHERE ID_PREFECTURE = ?";
	    try (PreparedStatement stmt = getConnection().prepareStatement(query)) {
	        stmt.setLong(1, billingId);
	        ResultSet rs = stmt.executeQuery();
	        while (rs.next()) {
	            InvoiceDetailDTO detail = new InvoiceDetailDTO();
	            detail.setId(rs.getLong("ID"));
	            //detail.setBilling(getBillingById(billingId));
	            detail.setModel(rs.getString("MODEL"));
	            detail.setDescription(rs.getString("DESCRIPTION"));
	            detail.setQuantity(rs.getDouble("QUANTITY"));
	            detail.setUnitPrice(rs.getDouble("UNIT_PRICE"));
	            detail.setSubtotal(rs.getDouble("SUBTOTAL"));
	            detail.setDiscount(rs.getDouble("DISCOUNT"));
	            detail.setTax(rs.getDouble("TAX"));
	            detail.setAmountTotal(rs.getDouble("AMOUNT_TOTAL"));
	            detail.setSerieOrBoxNumber(rs.getString("SERIE_OR_BOX_NUMBER"));
	            detail.setStatus(rs.getLong("STATUS"));
	            detail.setCreated(rs.getDate("CREATED"));
	            details.add(detail);
	        }
	    } catch (SQLException e) {
	        throw new PersistenceException(PersistenceError.SQL, e);
	    }
	    return details;
	}

	public final List<BillingDTO> getUnissuedInvoices() throws PersistenceException {
		return executeSelectStatement(_coreSelect);
	}

	public final void updateStatusInvoice(final long status, final long id) throws PersistenceException {
		executeUpdateStatement(_coreUpdateStatus, status, id);
	}
}
