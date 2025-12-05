package hn.com.tigo.core.exo.invoice.entity;

import hn.com.tigo.core.exo.invoice.dto.ToCbsFeeDetailsdDTO;
import hn.com.tigo.josm.persistence.core.EntityBase;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceError;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

public class ToCbsFeeDetailsdEntity extends EntityBase<ToCbsFeeDetailsdDTO> {

    private String _coreSelect;

    public ToCbsFeeDetailsdEntity(final SessionBase sessionBase) throws PersistenceException {
        super(sessionBase);
        _coreSelect = "SELECT * FROM T_O_CBS_FEEDETAILS_D WHERE SUBSTR(ENTRY_DATE,0,8) = ? and product_id in ('1641274372','1641274621','1641274676','1741274732','544269417','1144269498','344269711','144270055','344270153','1644270418','1544270480','344270541','1344270591','1244270638','1844270726','544270762','1844270859','344271271','1944271313','944271445','1144271553','1644271613','344271655','1044271697','1644271737','1645740978','1745741142','9002226','1623597766','1623597893','9002230','1623598361','1423598409','1823598455','1223598500','9003586','9003587','1738270844','138270959','1738271069','938271246','1792823211','1792823563','992823871','1392824579','1423948582','733339594','1623948906','523948831','1313462663','1410441993','931512058')";
    }

    @Override
    protected final ArrayList<ToCbsFeeDetailsdDTO> fillList(ResultSet result) throws PersistenceException {
        ToCbsFeeDetailsdDTO dto;
        ArrayList<ToCbsFeeDetailsdDTO> lista = new ArrayList<ToCbsFeeDetailsdDTO>();
        try {
            while (result.next()) {
                dto = new ToCbsFeeDetailsdDTO();
                dto.setPriIdentOfSubsc(result.getString("PRI_IDENT_OF_SUBSC"));
                dto.setBillCycleId(result.getString("BILL_CYCLE_ID"));
                dto.setChargeCodeType(result.getString("CHARGE_CODE_TYPE"));
                dto.setFeeItemAmount(result.getString("FEE_ITEM_AMOUNT"));
                dto.setDiscountedAmount(result.getString("DISCOUNTED_AMOUNT"));
                dto.setExtAttribute(result.getString("EXT_ATTRIBUTE"));
                dto.setProductId(result.getString("PRODUCT_ID"));
                SimpleDateFormat df = new SimpleDateFormat("yyyyMMddhhmmss");
                SimpleDateFormat df2 = new SimpleDateFormat("yyyyMMdd");
                dto.setDataDate(df2.format(df.parse(result.getString("ENTRY_DATE"))));
                lista.add(dto);
            }
            return lista;
        } catch (SQLException | ParseException e) {
            throw new PersistenceException(PersistenceError.SQL, e);
        }
    }

    public final List<ToCbsFeeDetailsdDTO> selectToCbsFeeDetails(final String date) throws PersistenceException {
        return executeSelectStatement(_coreSelect, date);
    }

}