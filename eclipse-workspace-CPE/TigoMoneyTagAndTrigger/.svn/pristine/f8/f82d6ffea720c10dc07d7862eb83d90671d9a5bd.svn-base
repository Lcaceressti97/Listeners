package hn.tigo.money.tag.trigger.util;

import hn.com.tigo.money.service.dto.ParameterArray;
import hn.com.tigo.money.service.dto.ParameterType;
import hn.tigo.money.tag.trigger.exception.TagAndTriggerException;

import java.math.BigInteger;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Date;
import java.util.HashMap;
import java.util.List;

import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.Parameter;
import javax.persistence.Query;
import javax.sql.DataSource;

public class DataBaseMethods {

    private EntityManager em = null;

    /**
     * Object with queries collection
     */
    private HashMap<String, String> queries = DataBaseQuery.getSQL(
            Constants.QUERY_FILE, this);

    /**
     *
     * @param queryName Name of the query
     * @return Query to use
     */
    private String getQuery(final String queryName) {
        return queries.get(queryName);
    }

    /**
     * Verify if Tag And Trigger Service is activated
     *
     * @return (true)|(false)
     * @throws TagAndTriggerException
     */
    @SuppressWarnings("finally")
    public String isServiceTTActivated() {
        String tigoMoneyActive = Constants.EMPTY;
        try {
            em = JPA.getEntityManager();
            if (em != null) {
                Query qryManager = em
                        .createNativeQuery(getQuery("validateServiceTTActivated"));
                tigoMoneyActive = qryManager.getSingleResult().toString();
                if (!tigoMoneyActive.equals(Constants.TIGOMONEY_ACTIVE)) {
                    tigoMoneyActive = Constants.MESSAGE_ERROR_TIGOMONEY_ACTIVE;
                    return tigoMoneyActive;
                }
            }
        } catch (NoResultException nre) {
            tigoMoneyActive = Constants.MESSAGE_INVALID_TIGOMONEY_ACTIVE;
            return tigoMoneyActive;
        } finally {
            JPA.closeEntityManager(em);
        }

        return tigoMoneyActive;
    }

    /**
     *
     * @param productId
     * @return
     * @throws TagAndTriggerException
     */
    public Object[] extractConfiguration(final long productId) {
        Object[] configuration = null;
        try {
            em = JPA.getEntityManager();
            if (em != null) {
                Query qryManager = em
                        .createNativeQuery(getQuery("extractConfigurationByProductId"));
                qryManager.setParameter(1, productId);
                configuration = (Object[]) qryManager.getSingleResult();
                for (int index = 0; index < configuration.length; index++) {
                    if (configuration[index] == null) {
                        configuration[index] = Constants.ZERO;
                    }
                }
            }
        } catch (NoResultException e) {
            configuration = null;
        } finally {
            JPA.closeEntityManager(em);
        }
        return configuration;
    }

    /**
     *
     * @return
     */
    public String extractNotificationSuccess() {
        String notification = Constants.EMPTY;
        try {
            em = JPA.getEntityManager();
            if (em != null) {
                Query qryManager = em
                        .createNativeQuery(getQuery("validateProceedNotification"));
                notification = qryManager.getSingleResult().toString();
            }
        } catch (NoResultException nre) {
            notification = Constants.EMPTY;
        } finally {
            JPA.closeEntityManager(em);
        }
        return notification;
    }

    /**
     *
     * @return
     */
    public String extractFromValueKannelAdapter() {
        String fromValue = Constants.EMPTY;
        try {
            em = JPA.getEntityManager();
            if (em != null) {
                Query qryManager = em
                        .createNativeQuery(getQuery("valueFromKannelAdapter"));
                fromValue = qryManager.getSingleResult().toString();
            }
        } catch (NoResultException nre) {
            fromValue = Constants.EMPTY;
        } finally {
            JPA.closeEntityManager(em);
        }
        return fromValue;
    }

    /**
     *
     * @return
     */
    public String validateDeleteSpaceFNAME() {
        String fromValue = Constants.EMPTY;
        try {
            em = JPA.getEntityManager();
            if (em != null) {
                Query qryManager = em
                        .createNativeQuery(getQuery("validateDeleteSpaceFNAME"));
                fromValue = qryManager.getSingleResult().toString();
            }
        } catch (NoResultException nre) {
            fromValue = Constants.EMPTY;
        } finally {
            JPA.closeEntityManager(em);
        }
        return fromValue;
    }

    /**
     *
     * @return
     */
    public String validateDeleteSpaceLNAME() {
        String fromValue = Constants.EMPTY;
        try {
            em = JPA.getEntityManager();
            if (em != null) {
                Query qryManager = em
                        .createNativeQuery(getQuery("validateDeleteSpaceLNAME"));
                fromValue = qryManager.getSingleResult().toString();
            }
        } catch (NoResultException nre) {
            fromValue = Constants.EMPTY;
        } finally {
            JPA.closeEntityManager(em);
        }
        return fromValue;
    }

    /**
     *
     * @return
     */
    public String validateChageFormarDOB() {
        String fromValue = Constants.EMPTY;
        try {
            em = JPA.getEntityManager();
            if (em != null) {
                Query qryManager = em
                        .createNativeQuery(getQuery("validateChangeFormatDOB"));
                fromValue = qryManager.getSingleResult().toString();
            }
        } catch (NoResultException nre) {
            fromValue = Constants.EMPTY;
        } finally {
            JPA.closeEntityManager(em);
        }
        return fromValue;
    }

    /**
     *
     * @return
     */
    public String extractCashInResult() {
        String result = Constants.EMPTY;
        try {
            em = JPA.getEntityManager();

            if (em != null) {
                Query qryManager = em
                        .createNativeQuery(getQuery("validateCashInResult"));
                result = qryManager.getSingleResult().toString();
            }
        } catch (NoResultException nre) {
            result = Constants.MESSAGE_INVALID_CASH_IN_RESULT;
        } finally {
            JPA.closeEntityManager(em);
        }
        return result;
    }

    /**
     *
     * @return
     */
    public String extractCheckError() {
        String result = Constants.EMPTY;
        try {
            em = JPA.getEntityManager();

            if (em != null) {
                Query qryManager = em
                        .createNativeQuery(getQuery("validateCheckError"));
                result = qryManager.getSingleResult().toString();
            }
        } catch (NoResultException nre) {
            result = Constants.MESSAGE_INVALID_CHECK_ERROR;
        } finally {
            JPA.closeEntityManager(em);
        }
        return result;
    }

    /**
     *
     * @return @throws TagAndTriggerException
     */
    @SuppressWarnings("unchecked")
    public HashMap<String, String> extractTigoMoneyParameters()
            throws TagAndTriggerException {
        HashMap<String, String> parameters = new HashMap<String, String>();
        try {
            em = JPA.getEntityManager();
            if (em != null) {
                Query qryManager = em
                        .createNativeQuery(getQuery("extractTigoMoneyParameters"));
                List<Object[]> params = (List<Object[]>) qryManager.getResultList();
                for (Object[] o : params) {
                    parameters.put(o[1].toString(), o[2].toString());
                }
            }
        } catch (Exception e) {
            throw new TagAndTriggerException(24,
                    "ERROR: Can not load Tag And Trigger Parameters");
        } finally {
            JPA.closeEntityManager(em);
        }
        return parameters;
    }

    /**
     *
     * @param configurationId Configuration ID used to retrieve associated rules
     * @return
     */
    @SuppressWarnings("unchecked")
    public List<Object[]> extractAssociatedRules(long configurationId) {
        List<Object[]> activesQueries = null;
        try {
            em = JPA.getEntityManager();
            if (em != null) {
                Query qryManager = em
                        .createNativeQuery(getQuery("validateAsociatedRules"));
                qryManager.setParameter(1, configurationId);
                activesQueries = (List<Object[]>) qryManager.getResultList();
                for (Object[] o : activesQueries) {
                    for (int index = 0; index < o.length; index++) {
                        if (o[index] == null) {
                            o[index] = Constants.ZERO;
                        }
                    }
                }
            }
        } catch (Exception e) {
            activesQueries = null;
        } finally {
            JPA.closeEntityManager(em);
        }
        return activesQueries;
    }

    /**
     *
     * @param eventName
     * @return
     */
    public Object[] extractEvent(String eventName) {
        Object[] event = null;
        try {
            em = JPA.getEntityManager();
            if (em != null) {
                Query qryManager = em.createNativeQuery(getQuery("selectEvent"));
                qryManager.setParameter(1, eventName);
                event = (Object[]) qryManager.getSingleResult();
                for (int index = 0; index < event.length; index++) {
                    if (event[index] == null) {
                        event[index] = Constants.ZERO;
                    }
                }
            }
        } catch (NoResultException nre) {
            event = null;
        } finally {
            JPA.closeEntityManager(em);
        }
        return event;
    }

    /**
     *
     * @return
     */
    public String extractGender() {
        String gender = Constants.EMPTY;
        try {
            em = JPA.getEntityManager();
            if (em != null) {
                Query qryManager = em.createNativeQuery(getQuery("selectGender"));
                gender = qryManager.getSingleResult().toString();
            }
        } catch (NoResultException nre) {
            gender = Constants.MESSAGE_INVALID_GENDER;
        } finally {
            JPA.closeEntityManager(em);
        }
        return gender;
    }

    public String extractMobiquityCel() {
        String mobiquityBaseNumbe = Constants.EMPTY;
        try {
            em = JPA.getEntityManager();
            if (em != null) {
                Query qryManager = em.createNativeQuery(getQuery("getMobiquityCel"));
                mobiquityBaseNumbe = qryManager.getSingleResult().toString();
            }
        } catch (NoResultException nre) {
            mobiquityBaseNumbe = Constants.MESSAGE_INVALID_MSISDN2;
        } finally {
            JPA.closeEntityManager(em);
        }
        return mobiquityBaseNumbe;
    }

    public String extractREGEXAs400() {
        String RegexAs400 = Constants.EMPTY;
        try {
            em = JPA.getEntityManager();
            if (em != null) {
                Query qryManager = em.createNativeQuery(getQuery("selectRegexAs400"));
                RegexAs400 = qryManager.getSingleResult().toString();
            }
        } catch (NoResultException nre) {
            RegexAs400 = Constants.REGEX_DEFAULT;
        } finally {
            JPA.closeEntityManager(em);
        }
        return RegexAs400;
    }

    /**
     *
     * @param simpleClass
     * @return
     */
    public String extractEndPointServices(String simpleClass) {
        String endPoint = Constants.EMPTY;
        try {
            em = JPA.getEntityManager();
            if (em != null) {
                Query qryManager = null;
                switch (simpleClass) {
                    case Constants.SERVICE_CASH_IN:
                        qryManager = em.createNativeQuery(getQuery("selectEndPointMobiquityCashIn"));
                        break;
                    case Constants.SERVICE_CUS_REG:
                        qryManager = em.createNativeQuery(getQuery("selectEndPointMobiquityCusReg"));
                        break;
                    case Constants.SERVICE_TIGO_API:
                        qryManager = em.createNativeQuery(getQuery("selectEndPointMobiquityTigoApi"));
                        break;
                    case Constants.SERVICE_AS400:
                        qryManager = em.createNativeQuery(getQuery("selectEndPointAs400"));
                        break;
                    case Constants.SERVICE_KANNEL:
                        qryManager = em.createNativeQuery(getQuery("selectEndPointKannel"));
                        break;
                    case Constants.SERVICE_ON_THE_FLY:
                        qryManager = em.createNativeQuery(getQuery("selectEndPointOnTheFly"));
                        break;
                    case Constants.SERVICE_RULES_TRIGGER:
                        qryManager = em.createNativeQuery(getQuery("selectEndPointRuleTrigger"));
                        break;
                    default:
                        break;
                }
                endPoint = qryManager != null ? qryManager.getSingleResult().toString() : "";
            }
        } catch (NoResultException nre) {
            switch (simpleClass) {
                case Constants.SERVICE_CASH_IN:
                    endPoint = Constants.MESSAGE_INVALID_MOBIQUITY_CASHIN;
                    break;
                case Constants.SERVICE_CUS_REG:
                    endPoint = Constants.MESSAGE_INVALID_MOBIQUITY_CUSREG;
                    break;
                case Constants.SERVICE_TIGO_API:
                    endPoint = Constants.MESSAGE_INVALID_MOBIQUITY_TIGOAPI;
                    break;
                case Constants.SERVICE_AS400:
                    endPoint = Constants.MESSAGE_INVALID_AS400;
                    break;
                case Constants.SERVICE_KANNEL:
                    endPoint = Constants.MESSAGE_INVALID_KANNEL;
                    break;
                case Constants.SERVICE_ON_THE_FLY:
                    endPoint = Constants.MESSAGE_INVALID_URL_ON_THE_FLY;
                    break;
                case Constants.SERVICE_RULES_TRIGGER:
                    endPoint = Constants.MESSAGE_INVALID_URL_RULE_TRIGGER;
                    break;
                default:
                    break;
            }

        } finally {
            JPA.closeEntityManager(em);
        }
        return endPoint;
    }

    /**
     *
     * @return
     */
    public String extractSendCash() {
        String sendCash = Constants.EMPTY;
        try {
            em = JPA.getEntityManager();
            if (em != null) {
                Query qryManager = em.createNativeQuery(getQuery("selectSendCash"));
                sendCash = qryManager.getSingleResult().toString();
            }
        } catch (NoResultException nre) {
            sendCash = Constants.MESSAGE_INVALID_SENDCASH;
        } finally {
            JPA.closeEntityManager(em);
        }
        return sendCash;
    }

    /**
     *
     * @param msisdn Subscriber who received the promotion
     * @param promotion Promotion received
     */
    public void insertSubscriberPromotion(long msisdn, long promotion) {
        try {
            em = JPA.getEntityManager();
            if (em != null) {
                em.getTransaction().begin();
                em.createNativeQuery(getQuery("insertSubscriberPromotion"))
                        .setParameter(1, msisdn).setParameter(2, promotion)
                        .setParameter(3, new Date()).executeUpdate();
                em.getTransaction().commit();
            }
        } catch (Exception e) {
            em.getTransaction().rollback();
        } finally {
            JPA.closeEntityManager(em);
        }
    }

    /**
     *
     * @return
     */
    public Object[] extractMoquityError(final long error) {
        Object[] mobiquityError = null;
        try {
            em = JPA.getEntityManager();
            if (em != null) {
                Query qryManager = em
                        .createNativeQuery(getQuery("extractMobiquityError"));
                qryManager.setParameter(1, error);
                mobiquityError = (Object[]) qryManager.getSingleResult();
                for (int index = 0; index < mobiquityError.length; index++) {
                    if (mobiquityError[index] == null) {
                        mobiquityError[index] = Constants.ZERO;
                    }
                }
            }
        } catch (NoResultException nre) {
            return null;
        } finally {
            JPA.closeEntityManager(em);
        }
        return mobiquityError;
    }

    /**
     *
     * @param msisdn
     * @param productId
     * @param configurationId
     * @param mobiquityResult
     * @param finalResult
     * @param state
     * @param parameterArray 
     */
    public void insertTagTriggerLog(long msisdn, long productId,
            long configurationId, String mobiquityResult, String finalResult,
            String state, final Double amount, final String serviceType, final String transIdResponse, final String transIdRequest, final int channelId, final String jsonRequest, final ParameterArray parameterArray, final String pdv  ) {
        try {
        	long logid;
            em = JPA.getEntityManager();
            if (em != null) {
            	Query qryManager = em.createNativeQuery(getQuery("invokeSequenceLog"));
                String seq = qryManager.getSingleResult().toString();
            	logid=Long.parseLong(seq);
                em.getTransaction().begin();
                em.createNativeQuery(getQuery("insertTagTriggerLog"))
                		.setParameter(1, logid)
                        .setParameter(2, msisdn)
                        .setParameter(3, new Date())
                        .setParameter(4, productId)
                        .setParameter(5, configurationId)
                        .setParameter(6, mobiquityResult)
                        .setParameter(7, finalResult)
                        .setParameter(8, state)
                        .setParameter(9, amount)
                        .setParameter(10, serviceType)
                        .setParameter(11, transIdResponse)
                        .setParameter(12, transIdRequest)
                        .setParameter(13, channelId)
                        .setParameter(14, jsonRequest)
                        .setParameter(15, pdv).executeUpdate();
                em.getTransaction().commit();
              if (parameterArray!=null && parameterArray.getParameter()!=null){
            	  HashMap<String, String> paramWhitelist = extractTigoMoneyWhitelistParameters();
            	  for (ParameterType parameter : parameterArray.getParameter()) {
            		  if(paramWhitelist.get(productId + "#" + parameter.getName()) != null){
	                      em.getTransaction().begin();
	                  	  em.createNativeQuery(getQuery("insertTagTriggerLogParam"))
	                  	  .setParameter(1, logid)
	                      .setParameter(2, parameter.getName())
	                  	  .setParameter(3, parameter.getValue())
	                  	  .setParameter(4, new Date())
	                  	  .executeUpdate();
	                  	  em.getTransaction().commit();
            		  }
    				} 
              }
            }
        } catch (Exception e) {
            em.getTransaction().rollback();
        } finally {
            JPA.closeEntityManager(em);
        }
    }
    
    /**
    *
    * @return @throws TagAndTriggerException
    */
   @SuppressWarnings("unchecked")
   public HashMap<String, String> extractTigoMoneyWhitelistParameters()
           throws TagAndTriggerException {
       HashMap<String, String> parameters = new HashMap<String, String>();
       try {
           em = JPA.getEntityManager();
           if (em != null) {
               Query qryManager = em
                       .createNativeQuery(getQuery("extractTigoMoneyWhitelistParameters"));
               List<Object[]> params = (List<Object[]>) qryManager.getResultList();
               for (Object[] o : params) {
                   parameters.put(o[1].toString(), o[2].toString());
               }
           }
       } catch (Exception e) {
           throw new TagAndTriggerException(24,
                   "ERROR: Can not load Tag And Trigger Whitelist Parameters");
       } finally {
           JPA.closeEntityManager(em);
       }
       return parameters;
   }

	/**
     *
     * @return
     */
    public String subscriberNotFoundParameter() {
        String subscriberNotFound = Constants.EMPTY;
        try {
            em = JPA.getEntityManager();
            if (em != null) {
                Query qryManager = em
                        .createNativeQuery(getQuery("validateSubscriber"));
                subscriberNotFound = qryManager.getSingleResult().toString();
            }
        } catch (NoResultException nre) {
            subscriberNotFound = Constants.MESSAGE_INVALID_SUBSCRIBER_NOT_FOUND;
        } finally {
            JPA.closeEntityManager(em);
        }
        return subscriberNotFound;
    }

    /**
     *
     * @param query Query to execute
     * @param dataSource Datasource used to execute the query
     * @param msisdn Parameter if necessary to replace tokens MSISDN into the
     * query
     * @return
     */
    public String executeQuery(final String query, final String dataSource) {
        InitialContext context = null;
        DataSource data;
        Connection connection = null;
        Statement statement = null;
        ResultSet resultSet = null;
        String result = Constants.EMPTY;
        try {
            context = new InitialContext();
            data = (DataSource) context.lookup(dataSource);
            connection = data.getConnection();
            statement = connection.createStatement();
            resultSet = statement.executeQuery(query);
            while (resultSet.next()) {
                result = resultSet.getString(1);
            }
            resultSet.close();
            statement.close();
            connection.close();
        } catch (SQLException | NamingException sqle) {
            return Constants.EMPTY;
        } finally {
            if (resultSet != null) {
                try {
                    if (!resultSet.isClosed()){
                        resultSet.close();
                    }
                } catch (Exception ex) {
                }
                resultSet = null;
            }
            if (statement != null) {
                try {
                    if (!statement.isClosed()){
                        statement.close();
                    }
                } catch (Exception ex) {
                }
                statement = null;
            }
            if (connection != null) {
                try {
                    if (!connection.isClosed()) {
                        connection.close();
                    }
                } catch (Exception ex) {
                }
            }
            if (context != null) {
                try {
                    context.close();
                } catch (Exception ex) {
                }
            }
        }
        return result;
    }

    /**
     *
     */
    public void updateServiceTT() {
        try {
            em = JPA.getEntityManager();
            if (em != null) {
                em.getTransaction().begin();
                em.createNativeQuery(getQuery("updateServiceTT")).executeUpdate();
                em.getTransaction().commit();
            }
        } catch (Exception e) {
            em.getTransaction().rollback();
        } finally {
            JPA.closeEntityManager(em);
        }
    }

    /**
     *
     * @param configurationId
     */
    public void updateConfiguration(final long configurationId) {
        try {
            if (em != null) {
                em.getTransaction().begin();
                em.createNativeQuery(getQuery("updateConfiguration"))
                        .setParameter(1, configurationId).executeUpdate();
                em.getTransaction().commit();
            }
        } catch (Exception e) {
            em.getTransaction().rollback();
        } finally {
            JPA.closeEntityManager(em);
        }
    }

    /**
     *
     * @return
     */
    public HashMap<Integer, String> extractNotificationErrorMessage() {
        HashMap<Integer, String> notificationNumbers = new HashMap<Integer, String>();
        try {
            String result = Constants.EMPTY;
            em = JPA.getEntityManager();
            if (em != null) {
                Query qryManager = em
                        .createNativeQuery(getQuery("extractNotificationErrorMessage"));
                result = qryManager.getSingleResult().toString();
                String[] numbers = result.split(",");
                for (int index = 0; index < numbers.length; index++) {
                    notificationNumbers.put(index, numbers[index]);
                }
            }
        } catch (NoResultException nre) {
            return null;
        } finally {
            JPA.closeEntityManager(em);
        }
        return notificationNumbers;
    }

    public String extractMessageErrorGeneral() {
        String result = Constants.EMPTY;
        try {
            em = JPA.getEntityManager();
            if (em != null) {
                Query qryManager = em
                        .createNativeQuery(getQuery("extractMessageErrorGeneral"));
                result = qryManager.getSingleResult().toString();
            }
        } catch (NoResultException nre) {
            result = Constants.EMPTY;
        } finally {
            JPA.closeEntityManager(em);
        }
        return result;
    }

    public String extractMessageErrorConfiguration() {
        String result = Constants.EMPTY;
        try {
            em = JPA.getEntityManager();
            if (em != null) {
                Query qryManager = em
                        .createNativeQuery(getQuery("extractMessageErrorConfiguration"));
                result = qryManager.getSingleResult().toString();
            }
        } catch (NoResultException nre) {
            result = Constants.EMPTY;
        } finally {
            JPA.closeEntityManager(em);
        }
        return result;
    }

    /**
     * Invoke the sequence TIGO_MONEY.SEQ_MOBIQUITY
     *
     * @return next value of the sequence
     */
    public long invokeSequence() {
        String seq = Constants.EMPTY;
        try {
            em = JPA.getEntityManager();
            if (em != null) {
                Query qryManager = em.createNativeQuery(getQuery("invokeSequence"));
                seq = qryManager.getSingleResult().toString();

            }
        } catch (NoResultException e) {
            seq = Integer.toString(Constants.ZERO);
        } finally {
            JPA.closeEntityManager(em);
        }
        return Long.valueOf(seq);
    }

    /**
     * reset the sequence TIGO_MONEY.SEQ_MOBIQUITY
     */
    public void resetSequence() {
        try {
            em = JPA.getEntityManager();
            if (em != null) {
                em.getTransaction().begin();
                em.createNativeQuery(getQuery("resetSequence"))
                        .setParameter(1, Constants.SEQUENCE_MOBIQUITY)
                        .executeUpdate();
                em.getTransaction().commit();
            }
        } catch (Exception e) {
            em.getTransaction().rollback();
        } finally {
            JPA.closeEntityManager(em);
        }
    }
}
