package hn.com.tigo.josm.rule;

import static javax.ejb.ConcurrencyManagementType.BEAN;
import hn.com.tigo.josm.common.exceptions.RuleEngineFault;
import hn.com.tigo.josm.common.interfaces.RuleCacheManagerMXBean;
import hn.com.tigo.josm.persistence.core.ServiceSession;
import hn.com.tigo.josm.persistence.core.SessionBase;
import hn.com.tigo.josm.persistence.exception.PersistenceException;
import hn.com.tigo.josm.rule.constants.RuleEngineConstants;
import hn.com.tigo.josm.rule.dto.RuleEngineException;
import hn.com.tigo.josm.rule.dto.VerifyResponse;
import hn.com.tigo.josm.rule.entity.RuleFile;

import java.lang.management.ManagementFactory;
import java.util.Calendar;
import java.util.Hashtable;
import java.util.List;
import java.util.Map;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;
import javax.annotation.Resource;
import javax.ejb.ConcurrencyManagement;
import javax.ejb.EJB;
import javax.ejb.EJBContext;
import javax.ejb.LocalBean;
import javax.ejb.Singleton;
import javax.management.InstanceAlreadyExistsException;
import javax.management.InstanceNotFoundException;
import javax.management.MBeanRegistrationException;
import javax.management.MBeanServer;
import javax.management.MalformedObjectNameException;
import javax.management.NotCompliantMBeanException;
import javax.management.ObjectName;

import org.apache.log4j.Logger;
import org.kie.api.KieServices;
import org.kie.api.builder.KieBuilder;
import org.kie.api.builder.KieFileSystem;
import org.kie.api.builder.Message;
import org.kie.api.runtime.KieContainer;
import org.kie.api.runtime.KieSession;

/**
 * RuleSessionFactory is used to create knowledge containers and validate drool elements.
 *
 * @author Andres Felipe Hinestroza <mailto:afhinestroza@stefanini.com />
 * @version 1.0.0
 * @since 8/06/2016 03:49:47
 */
@Singleton
@ConcurrencyManagement(BEAN)
@LocalBean
public class RuleSessionFactory implements RuleCacheManagerMXBean {
	
	/** Attribute that determine a Constant of MISSING_SESSION_MSG. */
	private static final String MISSING_SESSION_MSG = "Missing session id: %s";
	
	/** Attribute that determine a Constant of SEPARATOR_MSG. */
	private static final String SEPARATOR_MSG = ". ";
	
	/** Attribute that determine a Constant of SEPARATOR_LOG. */
	private static final String SEPARATOR_LOG = " ::: ";
	
	/** Attribute that determine a Constant of LOGGER. */
	private static final Logger LOGGER = Logger.getLogger(RuleSessionFactory.class);
	
	/** Attribute that determine a Constant of CONFIG_TIME. */
	private static final int CACHE_TIME = 60 * 60 * 24 * 7;
	
	/** Attribute that determine a Constant of ERROR_CODE. */
	private static final int ERROR_CODE = 100;
	
	/** Attribute that determine FILE_SEPARATOR. */
	private static final String FILE_SEPARATOR = "/";
	
	/** Attribute that determine PACKAGE_PATH. */
	private static final String PACKAGE_PATH = "src/main/resources";
	
	/** Attribute that determine a Constant of PartitionName. */
	private static String PARTITION_NAME = "RuleEngine";
	
	/** Attribute that inject ServiceSession bean. */
	@EJB
	private ServiceSession _serviceSession;
	
	/** Attribute that determine cacheExpiration. */
	private Calendar cacheExpiration = Calendar.getInstance();
	
	/** Attribute that determine platformMBeanServer. */
	private MBeanServer _platformMBeanServer;
	
	/** Contains the objectName for jmx. */
	private ObjectName _objectName;
	
	/** Attribute that determine kieSessionMap. */
	private Map<String, KieContainer> kieContainerMap = new Hashtable<String, KieContainer>();
	
	/** The kie container test map. */
	private Map<String, KieContainer> kieContainerTestMap = new Hashtable<String, KieContainer>();
	
	/** Attribute that determine kieSessionErrorMap. */
	private Map<String, String> kieSessionErrorMap = new Hashtable<String, String>();
	
	@Resource
	protected EJBContext _context;
	
	/**
	 * Instantiates a new rule session factory.
	 */
	public RuleSessionFactory() {
		
	}
	
	/**
	 * This postconstruct method initializes the plaform Mbean server.
	 */
	@PostConstruct
	public void registerInJMX() {
		try {
			_objectName = new ObjectName("hn.com.tigo.josm.CacheManager:type=RuleEngineCache");
			_platformMBeanServer = ManagementFactory.getPlatformMBeanServer();
			_platformMBeanServer.registerMBean(this, _objectName);
		} catch (MalformedObjectNameException | InstanceAlreadyExistsException | MBeanRegistrationException | NotCompliantMBeanException e) {
			LOGGER.error("Failed to register the debugger bean in the JMX", e);
		}
		
	}
	
	/**
	 * This method load and start the rules of the file system.
	 *
	 * @param sessionName
	 *            the session name
	 * @throws RuleEngineFault
	 *             the rule engine fault
	 */
	public synchronized void startRules(final String sessionName) throws RuleEngineFault {
		
		final RuleFile ruleFile = getRuleFileRequest(sessionName);
		createKeyCointainer(ruleFile, true);
		
		final Calendar current = Calendar.getInstance();
		current.add(Calendar.SECOND, CACHE_TIME);
		cacheExpiration = current;
	}
	
	/**
	 * Creates a new RuleSession object wi.
	 *
	 * @param ruleFile
	 *            the rule file
	 * @param isAddToMap
	 *            the is add to map
	 * @return the verify response
	 */
	public VerifyResponse createKeyCointainer(final RuleFile ruleFile, final Boolean isAddToMap) {
		
		final KieServices kservices = KieServices.Factory.get();
		final String session = ruleFile.getKieSession();
		final String rulePackage = ruleFile.getRulePackage();
		final String ruleName = ruleFile.getName();
		final String definition = ruleFile.getDefinition();
		
		final KieBuilder kieBuilder = verifyRuleDefinition(kservices, definition, session, rulePackage, ruleName);
		return verifyRuleMessageResponse(kservices, session, kieBuilder, isAddToMap);
	}
	
	/**
	 * Gets the rule file request.
	 *
	 * @param sessionName
	 *            the session name
	 * @return the rule file request
	 * @throws RuleEngineFault
	 *             the rule engine fault
	 */
	private RuleFile getRuleFileRequest(final String sessionName) throws RuleEngineFault {
		final List<RuleFile> ruleFileList = getRuleFiles(sessionName);
		
		if (ruleFileList.isEmpty()) {
			throwRuleEngineException(MISSING_SESSION_MSG, sessionName);
		}
		return ruleFileList.get(0);
	}
	
	/**
	 * Verify rule message response.
	 *
	 * @param kservices
	 *            the kservices
	 * @param session
	 *            the session
	 * @param kieBuilder
	 *            the kie builder
	 * @param isAddToMap
	 *            the is add to map
	 * @return the string
	 */
	private VerifyResponse verifyRuleMessageResponse(final KieServices kservices, final String session, final KieBuilder kieBuilder, final Boolean isAddToMap) {
		
		final StringBuilder errors = new StringBuilder();
		final VerifyResponse verifyResponse = new VerifyResponse();
		String error = "";
		
		final List<Message> warnMessage = kieBuilder.getResults().getMessages(Message.Level.ERROR);
		final List<Message> errorMessage = kieBuilder.getResults().getMessages(Message.Level.ERROR);
		
		for (Message message : warnMessage) {
			LOGGER.warn(message.getPath() + SEPARATOR_LOG + message.getText());
		}
		
		if (!errorMessage.isEmpty()) {
			errors.append("Error's in rule configuration: ");
			int i = 1;
			for (Message message : errorMessage) {
				LOGGER.error(message.getPath() + SEPARATOR_LOG + message.getText());
				errors.append((i++) + SEPARATOR_MSG + message.getPath() + SEPARATOR_LOG + message.getText() + SEPARATOR_MSG);
			}
			error = errors.toString();
			if (isAddToMap) {
				kieSessionErrorMap.put(session, errors.toString());
			}
		} else {
			final KieContainer kContainer = kservices.newKieContainer(kservices.getRepository().getDefaultReleaseId());
			verifyResponse.setkContainer(kContainer);
			if (isAddToMap) {
				kieContainerMap.put(session, kContainer);
			} else {
				kieContainerTestMap.put(session, kContainer);
			}
		}
		
		verifyResponse.setMessage(error);
		
		return verifyResponse;
	}
	
	/**
	 * Verify rule definition.
	 *
	 * @param kservices
	 *            the kservices
	 * @param definition
	 *            the definition
	 * @param session
	 *            the session
	 * @param rulePackage
	 *            the rule package
	 * @param ruleName
	 *            the rule name
	 * @return the kie builder
	 */
	private KieBuilder verifyRuleDefinition(final KieServices kservices, final String definition, final String session, final String rulePackage,
			final String ruleName) {
		final KieFileSystem fileSystem = kservices.newKieFileSystem();
		final String kbase = createKBase(session, rulePackage);
		
		final String kmodule = String.format(RuleEngineConstants.KMODULE_BASE, kbase);
		final String ruleDefinition = definition.replace(RuleEngineConstants.SOURCE_CHAR, RuleEngineConstants.REPLACE_CHAR);
		
		fileSystem.writeKModuleXML(kmodule.getBytes());
		
		final String path = createRulePath(rulePackage, ruleName);
		fileSystem.write(path, ruleDefinition.getBytes());
		
		return kservices.newKieBuilder(fileSystem).buildAll();
	}
	
	/**
	 * Method responsible to gets the session.
	 *
	 * @param session
	 *            the session
	 * @return the session
	 * @throws RuleEngineFault
	 *             the rule engine fault
	 */
	public KieSession getSession(final String session) throws RuleEngineFault {
		
		if (cacheExpiration.before(Calendar.getInstance())) {
			resetCache();
			startRules(session);
		}
		
		if (kieContainerMap.get(session) == null) {
			startRules(session);
		}
		
		final String error = kieSessionErrorMap.get(session);
		
		if (error != null) {
			throwRuleEngineException("The DRL file contains errors: %s", error);
		}
		
		final KieContainer kcontainer = kieContainerMap.get(session);
		final KieSession ksession = kcontainer.newKieSession(session);
		if (ksession == null) {
			throwRuleEngineException(MISSING_SESSION_MSG, session);
		}
		
		return ksession;
	}
	
	/**
	 * Insert rule in the table RULE
	 */
	public void executeInsertRule(Object[] params) throws RuleEngineFault {
		List<SessionBase> sessionBaseList = null;
		
		try {
			sessionBaseList = _serviceSession.getSessionBaseList(PARTITION_NAME);
			boolean isFirst = true;
			Long ruleId = 0L;
			
			for (SessionBase sessionBase : sessionBaseList) {
				final RuleFile ruleFile = new RuleFile(sessionBase);
				if (isFirst) {
					ruleId = Long.valueOf(ruleFile.executeInsert(params, false).get(0).toString());
					isFirst = false;
				} else {
					Object[] paramsWithId = { ruleId, params[0], params[1], params[2], params[3], params[4] };
					ruleFile.executeInsert(paramsWithId, true);
				}
			}
			
		} catch (PersistenceException e) {
			_context.setRollbackOnly();
			LOGGER.error(e);
			throw throwRuleEngine(e.getErrorCode(), e.getMessage());
		} finally {
			verifyCloseSessionList(sessionBaseList);
		}
		
	}
	
	/**
	 * Update rule in the table RULE
	 * 
	 * @throws RuleEngineFault
	 */
	public boolean executeUpdateRule(Object[] params, String keySession) throws RuleEngineFault {
		boolean success = true;
		List<SessionBase> sessionBaseList = null;
		
		try {
			sessionBaseList = _serviceSession.getSessionBaseList(PARTITION_NAME);
			
			for (SessionBase sessionBase : sessionBaseList) {
				
				List<RuleFile> rule = getRuleFiles(keySession, sessionBase);
				if (rule.isEmpty() && !_context.getRollbackOnly()) {
					success = false;
					_context.setRollbackOnly();
				}
				
				final RuleFile ruleFile = new RuleFile(sessionBase);
				ruleFile.executeUpdate(params);
			}
		} catch (PersistenceException e) {
			success = false;
			_context.setRollbackOnly();
			LOGGER.error(e);
			throw throwRuleEngine(e.getErrorCode(), e.getMessage());
		} finally {
			verifyCloseSessionList(sessionBaseList);
		}
		
		return success;
	}
	
	/**
	 * Delete rule in the table RULE
	 * 
	 * @throws RuleEngineFault
	 */
	public boolean executeDeleteRule(Object[] params, final String keySession) throws RuleEngineFault {
		boolean success = true;
		List<SessionBase> sessionBaseList = null;
		
		try {
			sessionBaseList = _serviceSession.getSessionBaseList(PARTITION_NAME);
			
			for (SessionBase sessionBase : sessionBaseList) {
				
				List<RuleFile> rule = getRuleFiles(keySession, sessionBase);
				if (rule.isEmpty() && !_context.getRollbackOnly()) {
					success = false;
					_context.setRollbackOnly();
				}
				
				final RuleFile ruleFile = new RuleFile(sessionBase);
				ruleFile.executeDelete(params);
			}
		} catch (PersistenceException e) {
			success = false;
			_context.setRollbackOnly();
			LOGGER.error(e);
			throw throwRuleEngine(e.getErrorCode(), e.getMessage());
		} finally {
			verifyCloseSessionList(sessionBaseList);
		}
		
		return success;
	}
	
	/**
	 * Methods that verify the session obtained in the parameter.
	 *
	 * @param session
	 *            the session
	 * @return the session verify
	 * @throws RuleEngineFault
	 *             the rule engine fault
	 */
	public KieSession getSessionVerify(final String session) throws RuleEngineFault {
		
		final KieContainer kcontainer = kieContainerTestMap.get(session);
		final KieSession ksession = kcontainer.newKieSession(session);
		if (ksession == null) {
			throwRuleEngineException(MISSING_SESSION_MSG, session);
		}
		return ksession;
	}
	
	/**
	 * Method responsible to creates the path of rule.
	 *
	 * @param pack
	 *            the pack
	 * @param name
	 *            the name
	 * @return the string
	 */
	private String createRulePath(final String pack, final String name) {
		final StringBuilder path = new StringBuilder();
		path.append(PACKAGE_PATH);
		path.append(FILE_SEPARATOR);
		path.append(pack);
		path.append(FILE_SEPARATOR);
		path.append(name);
		
		return path.toString();
	}
	
	/**
	 * Method responsible to gets the rule files in database.
	 *
	 * @param kieSessionName
	 *            the kie session name
	 * @return the rule files
	 * @throws RuleEngineFault
	 */
	private List<RuleFile> getRuleFiles(final String kieSessionName) throws RuleEngineFault {
		List<RuleFile> ruleFileList = null;
		SessionBase sessionBase = null;
		
		try {
			sessionBase = _serviceSession.getSessionBase(PARTITION_NAME);
			final RuleFile ruleFile = new RuleFile(sessionBase);
			ruleFileList = ruleFile.executeSelect(kieSessionName);
		} catch (PersistenceException e) {
			LOGGER.error(e);
			throw throwRuleEngine(e.getErrorCode(), e.getMessage());
		} finally {
			verifyCloseSession(sessionBase);
		}
		
		return ruleFileList;
	}
	
	/**
	 * Method responsible to gets the rule files in database.
	 *
	 * @param kieSessionName
	 *            the kie session name
	 * @return the rule files
	 * @throws RuleEngineFault
	 */
	private List<RuleFile> getRuleFiles(final String kieSessionName, final SessionBase sessionBase) throws RuleEngineFault {
		List<RuleFile> ruleFileList = null;
		
		try {
			final RuleFile ruleFile = new RuleFile(sessionBase);
			ruleFileList = ruleFile.executeSelect(kieSessionName);
		} catch (PersistenceException e) {
			LOGGER.error(e);
			throw throwRuleEngine(e.getErrorCode(), e.getMessage());
		} finally {
			verifyCloseSession(sessionBase);
		}
		
		return ruleFileList;
	}
	
	/**
	 * Method responsible to gets the rule files in database.
	 * 
	 * @param kieSessionName
	 * @param nameRule
	 * @return
	 * @throws RuleEngineFault
	 */
	public List<RuleFile> getRules(final String kSession, final String nameRule) throws RuleEngineFault {
		List<RuleFile> ruleFileList = null;
		SessionBase sessionBase = null;
		
		try {
			sessionBase = _serviceSession.getSessionBase(PARTITION_NAME);
			final RuleFile ruleFile = new RuleFile(sessionBase);
			ruleFileList = ruleFile.executeSelectRules(kSession, nameRule);
		} catch (PersistenceException e) {
			LOGGER.error(e);
			throw throwRuleEngine(e.getErrorCode(), e.getMessage());
		} finally {
			verifyCloseSession(sessionBase);
		}
		
		return ruleFileList;
	}
	
	/**
	 * Method responsible to throws rule engine exception.
	 *
	 * @param message
	 *            the message
	 * @param param
	 *            the param
	 * @throws RuleEngineFault
	 *             the rule engine fault
	 */
	private void throwRuleEngineException(final String message, final String param) throws RuleEngineFault {
		final String msg = String.format(message, param);
		LOGGER.error(msg);
		final RuleEngineException ex = createRuleException(ERROR_CODE, msg);
		throw new RuleEngineFault(msg, ex);
	}
	
	/**
	 * Method responsible to throws rule engine exception.
	 *
	 * @param message
	 *            the message
	 * @param param
	 *            the param
	 * @throws RuleEngineFault
	 *             the rule engine fault
	 */
	private RuleEngineFault throwRuleEngine(int code, String msg) {
		LOGGER.error(msg);
		final RuleEngineException ex = createRuleException(code, msg);
		return new RuleEngineFault(msg, ex);
	}
	
	/**
	 * Unregister of MBean Server when monitoring ends.
	 */
	@PreDestroy
	public void unregisterFromJMX() {
		try {
			_platformMBeanServer.unregisterMBean(this._objectName);
		} catch (MBeanRegistrationException | InstanceNotFoundException e) {
			throw new IllegalStateException("Problem during unregistration of monitoring into JMX ", e);
		}
		
	}
	
	/*
	 * (non-Javadoc)
	 * 
	 * @see hn.com.tigo.josm.common.interfaces.GeneralCacheManagerMXBean#resetCache()
	 */
	@Override
	public void resetCache() {
		cacheExpiration = Calendar.getInstance();
		kieContainerMap = new Hashtable<String, KieContainer>();
		kieSessionErrorMap = new Hashtable<String, String>();
		
	}
	
	/**
	 * Method responsible to creates a new RuleEngineException object.
	 *
	 * @param code
	 *            the code
	 * @param message
	 *            the message
	 * @return the rule engine exception
	 */
	private RuleEngineException createRuleException(final int code, final String message) {
		final RuleEngineException ex = new RuleEngineException();
		ex.setError(code);
		ex.setDescription(message);
		return ex;
	}
	
	/**
	 * Method responsible to creates a new Knowledge base definition.
	 *
	 * @param ksession
	 *            the ksession
	 * @param pack
	 *            the pack
	 * @return the string
	 */
	private String createKBase(final String ksession, final String pack) {
		
		final String kbaseName = ksession.replace("KS", "KB");
		final String packName = pack.replace(FILE_SEPARATOR, ".");
		return String.format(RuleEngineConstants.KBASE, kbaseName, packName, ksession);
		
	}
	
	/**
	 * Check if sessionBaseList closed session
	 * 
	 * @param sessionBaseList
	 * @throws RuleEngineFault
	 */
	private void verifyCloseSessionList(List<SessionBase> sessionBaseList) throws RuleEngineFault {
		try {
			for (SessionBase sessionBase : sessionBaseList) {
				if (sessionBase != null) {
					sessionBase.close();
				}
			}
		} catch (PersistenceException e) {
			LOGGER.error(e);
			throw throwRuleEngine(e.getErrorCode(), e.getMessage());
		}
	}
	
	/**
	 * Verify if session was closed
	 * 
	 * @param sessionBase
	 * @throws RuleEngineFault
	 */
	private void verifyCloseSession(SessionBase sessionBase) throws RuleEngineFault {
		try {
			if (sessionBase != null) {
				sessionBase.close();
			}
		} catch (PersistenceException e) {
			LOGGER.error(e);
			throw throwRuleEngine(e.getErrorCode(), e.getMessage());
		}
	}
	
	@Override
	public void resetKSessionCache(final String ksession) {
		
		if (ksession != null) {
			LOGGER.info("Removing KSession: ".concat(ksession).concat(" from the rules map."));
			this.kieContainerMap.remove(ksession);
			this.kieContainerTestMap.remove(ksession);
			this.kieSessionErrorMap.remove(ksession);
		}
		
	}
	
}
