package hn.com.tigo.ocep.common.handler;

import hn.com.tigo.ocep.common.controller.EventDBController;
import hn.com.tigo.ocep.common.util.NEConstant;
import hn.com.tigo.ocep.entity.ComponentLog;
import hn.com.tigo.ocep.exception.NotificationEngineException;

import javax.annotation.Resource;
import javax.sql.DataSource;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

public class NEAgentLogHandler extends EventDBController<ComponentLog, Boolean> {

    private static final Log LOGGER = LogFactory.getFactory().getInstance(NEAgentLogHandler.class);
    protected DataSource dataSourceNE_1 = null;
    protected DataSource dataSourceNE_2 = null;
    protected String jndiName;

    public NEAgentLogHandler() {
        super();
        //TODO: Se cambiara a uso del Persistence 
    }
    
    @Resource(name = "ds_NE_1")
    public void setDataSourceNE_1(DataSource ds) {    
        this.dataSourceNE_1 = ds;
    }

    @Resource(name = "ds_NE_2")
    public void setDataSourceNE_2(DataSource ds) {
        this.dataSourceNE_2 = ds;
    }

    private void assignDataSource(String subscriptionID) {

        if (subscriptionID == null) {
            this.dataSourceNE = null;
        }
        final boolean isNumeric = subscriptionID.matches(NEConstant.NUMERIC_EXPRESSION); 
        double flag = isNumeric ? Double.parseDouble(subscriptionID) : -1;
        if (flag % 2 == 0) {
            this.dataSourceNE = dataSourceNE_1;
            this.jndiName = "ds_NE_1";
        } else {
            this.dataSourceNE = dataSourceNE_2;
            this.jndiName = "ds_NE_2";
        }
    }

    @Override
    public Boolean invoke(final ComponentLog input) throws NotificationEngineException {
        ComponentLog log = (ComponentLog) input;
        assignDataSource(log.getSubscriberID());

        if (dataSourceNE == null) {
            LOGGER.warn("DataSource to AGENT LOG is NULL");
            throw new NotificationEngineException("DataSource to AGENT LOG is NULL");
        }

        String responseDesc = log.getResponseDesc() != null ? log.getResponseDesc().replaceAll("'", "\"") : "";
        String dataReq = log.getDataReq() != null ? log.getDataReq().replaceAll("'", "\"") : "";
        String dataRes = log.getDataRes() != null ? log.getDataRes().replaceAll("'", "\"") : "";
        String sourceData = log.getSourceData() != null ? log.getSourceData().replaceAll("'", "\"") : "";

        String sql =
            String.format("Insert into NE_LOG" +
                          " (SUBSCRIBER_ID, COMPONENT_ID, ACTION_ID, RESPONSE_CODE, RESPONSE_DESC, DATA_REQ, DATA_RES, SOURCE, SOURCE_DATA)" +
                          " values ('%s', %d, %d, '%s','%s','%s','%s','%s','%s')", log.getSubscriberID(),
                          log.getComponent(), log.getAction(), log.getResponseCode(), responseDesc, dataReq, dataRes,
                          log.getSource(), sourceData);

        return Boolean.TRUE;
    }
}
