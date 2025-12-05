package hn.com.tigo.ne.jmx;

import com.bea.wlevs.ede.api.ActivatableBean;

import com.bea.wlevs.ede.api.SuspendableBean;

import java.lang.management.ManagementFactory;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import static java.util.concurrent.TimeUnit.SECONDS;

import javax.management.InstanceAlreadyExistsException;
import javax.management.InstanceNotFoundException;
import javax.management.MBeanRegistrationException;
import javax.management.MBeanServer;
import javax.management.MalformedObjectNameException;
import javax.management.NotCompliantMBeanException;
import javax.management.ObjectName;


public class MBeanRegister implements ActivatableBean, SuspendableBean {

    /** Constructor */
    public MBeanRegister() {
        super();

    }

    /** Object of a MBean class */
    protected MBeanAbstractClass mbean;

    public void setMbean(MBeanAbstractClass mbean) {
        this.mbean = mbean;
    }

    public MBeanAbstractClass getMbean() {
        return mbean;
    }

    /** Attribute that determine platformMBeanServer. */
    private MBeanServer _platformMBeanServer;

    /** Contains the objectName for jmx. */
    private ObjectName _objectName;

    /** Thread schedule */
    private final ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);

    /** Contains time in milli seconds per transaction */
    private long _timeInit;

    private Boolean _register = false;

    /**
     * This postconstruct method initializes the plaform Mbean server.
     */
    @SuppressWarnings("oracle.jdeveloper.java.insufficient-catch-block")
    public void registerInJMX(final Boolean retry) throws ClassNotFoundException, MalformedObjectNameException,
                                                          InstanceAlreadyExistsException, MBeanRegistrationException,
                                                          NotCompliantMBeanException, InstantiationException,
                                                          IllegalAccessException {

        try {

            _objectName = new ObjectName(mbean.getClass().getPackage().getName() + ":type=" + mbean.getName());
            _platformMBeanServer = ManagementFactory.getPlatformMBeanServer();
            _platformMBeanServer.registerMBean(mbean, _objectName);


        } catch (InstanceAlreadyExistsException e) {
            unregisterFromJMX();
            if (retry == true) {
                registerInJMX(false);
            }
        } catch (MalformedObjectNameException | MBeanRegistrationException | NotCompliantMBeanException e) {
        }

    }

    /**
     * Unregister of MBean Server when monitoring ends.
     */
    public void unregisterFromJMX() {

        try {
            _platformMBeanServer.unregisterMBean(this._objectName);
        } catch (MBeanRegistrationException | InstanceNotFoundException e) {
            throw new IllegalStateException("Problem during unregistration of monitoring into JMX ", e);
        }

    }

    /**
     * Validates if the Mbean is registered
     */
    public boolean isRegistered() {
        return _platformMBeanServer.isRegistered(this._objectName);
    }

    /**
     * Triggers the schedule that calculates TPS every 60 seconds if the MBean is registered
     */
    public void scheduleTPS() {
        if (isRegistered() == true && _register == true) {
            final Runnable metric = new Runnable() {
                public void run() {
                    mbean.calculateTPS();                    
                }
            };

            final ScheduledFuture<?> metricHandle = scheduler.scheduleAtFixedRate(metric, 1, 1, SECONDS);

            scheduler.schedule(new Runnable() {
                public void run() {
                    metricHandle.cancel(true);
                    scheduleTPS();
                }
            }, 60, SECONDS);

        } else {
            if (!scheduler.isShutdown()) {
                scheduler.shutdown();
            }
            _register = false;
        }

    }

    public void initTransaction() {
        _timeInit = System.currentTimeMillis();
        if (isRegistered() == true) {
            if (_register == false) {
                _register = true;
                scheduleTPS();
            }
        }
    }

    public void endTransaction(final Boolean response) {
        if (isRegistered() == true && _register == true) {
            if (response == true) {
                mbean.incrementInboundMessages();
            } else {
                mbean.incrementFailedMessages();
            }
            mbean.setLastTransactionTimeMillis((System.currentTimeMillis() - _timeInit));
        } else {
            _register = false;
        }
    }

    public boolean validateThroughput(int tputApp) {
        
        return ((tputApp == -1) || (tputApp > mbean.getTPS()) );
         /* 
        if (tputApp == -1) {
            return true;
        } else {
            if (tputApp < mbean.getTPS()) {
                return false;
            } else {
                return true;
            }
        }*/

    }

    /**
     * @throws Exception
     */
    @Override

    public void afterConfigurationActive() throws Exception {
        registerInJMX(true);

    }

    @Override
    public void suspend() throws Exception {
        // TODO Implement this method
        if (!scheduler.isShutdown()) {
            scheduler.shutdown();
        }
    }
}
