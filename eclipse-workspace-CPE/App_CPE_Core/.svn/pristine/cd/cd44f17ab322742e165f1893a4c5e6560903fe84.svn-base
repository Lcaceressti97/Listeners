package hn.com.tigo.ocep.common.controller;

import hn.com.tigo.ocep.common.ContextCache;
import hn.com.tigo.ocep.exception.NotificationEngineException;
import hn.com.tigo.ocep.interfaces.NEController;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

import javax.naming.InitialContext;
import javax.naming.NameClassPair;
import javax.naming.NamingEnumeration;
import javax.naming.NamingException;
import javax.sql.DataSource;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;

public abstract class EventDBController<I,O> implements NEController<I, O>{

	private static final Log LOGGER = LogFactory.getFactory().getInstance(EventDBController.class);
    protected Connection con = null;
    protected Statement stmt = null;
    protected DataSource dataSourceNE = null;
    
    public EventDBController(){
    	// TODO: Se cambiara a uso del Persistence 
    }
    
    public EventDBController(DataSource ds) {
        this.dataSourceNE = ds;
    }

    protected Connection getConnectionPool(final String jndi) throws NotificationEngineException {
              
        Connection con = null;
        
        ContextCache _context = ContextCache.getInstance();
        
        try {
        	InitialContext context = _context.getInitialContext();
			NamingEnumeration<NameClassPair> list = context.list("");
            while (list.hasMore()) {
              LOGGER.info(list.next().getName());
            }
                DataSource ds = (DataSource) context.lookup(jndi);
                con = ds.getConnection();
		} catch (NamingException | SQLException e) {
			LOGGER.error(e.getMessage(), e);
			throw new NotificationEngineException(e.getMessage(), e);
		}
                
        return con;
        
    }
    
	protected void destroy(final Connection con, final Statement stmt) throws SQLException {
		if (stmt != null)
			stmt.close();
		if (con != null)
			con.close();

	}
}