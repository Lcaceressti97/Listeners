package hn.com.tigo.ne.jmx;

import java.util.concurrent.atomic.AtomicLong;

public class MBeanAbstractClass implements MBeanAbstractMXBean {
    protected static final long INIT_VALUE = 0L;

    /** Contains inboundMessages metric value. */
    private final AtomicLong _inboundMessages;

    /** Contains lastInboundMessages metric value. */
    private final AtomicLong _lastInboundMessages;

    /** Contains failedMessages metric value. */
    private final AtomicLong _failedMessages;

    /** Contains lastTransactionTimeMillis metric value. */
    private final AtomicLong _lastTransactionTimeMillis;

    /** Contains tps metric value. */
    private AtomicLong _tps;
    
    /** Contains max value tps metric value. */
    private final AtomicLong _maxTPS;

    /** Contains the name of the bean */
    protected String _name;


    /**
     * Instantiates a new JOSM monitoring.
     */
    public MBeanAbstractClass(String _name) {
        setName(_name);
        _inboundMessages = new AtomicLong(INIT_VALUE);
        _failedMessages = new AtomicLong(INIT_VALUE);
        _lastTransactionTimeMillis = new AtomicLong(INIT_VALUE);
        _lastInboundMessages = new AtomicLong(INIT_VALUE);
        _tps = new AtomicLong(INIT_VALUE);
        _maxTPS = new AtomicLong(INIT_VALUE);
    }

    @Override
    public void setName(String _name) {
        this._name = _name;
    }

    @Override
    public String getName() {
        return _name;
    }

    @Override
    public long getInboundMessages() {
        return _inboundMessages.longValue();
    }


    @Override
    public long getFailedMessages() {
        return _failedMessages.longValue();
    }

    @Override
    public long getSucessMessages() {
        return _inboundMessages.longValue() - _failedMessages.longValue();
    }


    @Override
    public void incrementInboundMessages() {
        this._inboundMessages.getAndIncrement();
    }


    @Override
    public void incrementFailedMessages() {
        this._failedMessages.getAndIncrement();
        this._inboundMessages.getAndIncrement();

    }

    @Override
    public long getLastTransactionTimeMillis() {
        return _lastTransactionTimeMillis.longValue();
    }

    @Override
    public void setLastTransactionTimeMillis(long lastTransactionTimeMillis) {
        this._lastTransactionTimeMillis.set(lastTransactionTimeMillis);
    }

    @Override
    public long getTPS() {
        return _tps.longValue();
    }


    @Override
    public void calculateTPS() {
        _tps.set(_inboundMessages.longValue() - _lastInboundMessages.longValue());
        _lastInboundMessages.set(_inboundMessages.intValue());
        calculateMaxTPS(_tps.get());
    }

    @Override
    public void reset() {
        _inboundMessages.set(INIT_VALUE);
        _failedMessages.set(INIT_VALUE);
        _lastTransactionTimeMillis.set(INIT_VALUE);
        _lastInboundMessages.set(INIT_VALUE);
        _tps.set(INIT_VALUE);
        _maxTPS.set(INIT_VALUE);
    }

    @Override
    public void calculateMaxTPS(long tps) {
        // TODO Implement this method
        if(tps > getMaxTPS()){
                setMaxTPS(tps);
            }
    }

    @Override
    public void setMaxTPS(long _maxTPS) {
        // TODO Implement this method
        this._maxTPS.set(_maxTPS);
    }


    @Override
    public long getMaxTPS() {
        // TODO Implement this method
        return this._maxTPS.longValue();
    }
}
