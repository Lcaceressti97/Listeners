package hn.com.tigo.triggerserverproxy;	

import java.io.*;
import java.net.*;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Hashtable;
import java.util.logging.Level;
import java.util.logging.Logger;

import javax.jms.Connection;
import javax.jms.JMSException;
import javax.jms.MessageConsumer;
import javax.jms.Queue;
import javax.jms.QueueConnectionFactory;
import javax.jms.Session;
import javax.jms.TextMessage;
import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;

public class TriggersProcessor extends Thread {

    Logger log = Logger.getLogger("TriggersProcessor");
	DataOutputStream outToServer;
	Socket clientSocket;
	
    Queue _queue;
    Connection _queueConn;
    MessageConsumer _consumer;
	
	public void run() {
		if(!startUp()) {
			log.log(Level.SEVERE, Constants.CANCELCONNECTION);
			return;
		}
		
		while(true) {
			readFromQueue();
			try {
				Thread.sleep(Constants.THREAD_SLEEP_TIMEOUT);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
			while(!startUp()) {
				log.log(Level.INFO, "Reattempting connection to servers...");
				try {
					Thread.sleep(Constants.THREAD_SLEEP_TIMEOUT);
				} catch (InterruptedException e) {
					e.printStackTrace();
				}
			}
		}
	}
	
	private boolean startUp() {				
		if(!startupQueueConnection()) {
			log.log(Level.SEVERE, Constants.SUCCESSCONNECTION);
			return false;
		}
		
		return true;
	}
	
	
	private void readFromQueue() {
		Session session = null;
		TextMessage message;

		try {
			session = _queueConn.createSession(false, Session.AUTO_ACKNOWLEDGE);
			_consumer = session.createConsumer(_queue);
		} catch (JMSException e) {
			log.log(Level.SEVERE, Constants.ERRORREADQUEUE);
			e.printStackTrace();
			return;
		}
		try {
			while(true) {			
				message = (TextMessage) _consumer.receive();
				Gson json = new Gson();
				EventDetailRecord edr;
				try {
					edr = json.fromJson(message.getText(), EventDetailRecord.class);
				} catch (JsonSyntaxException e) {
					log.log(Level.WARNING, Constants.ERRORMSJFORMAT, message.getText());
					continue;
				}
				edr.updateParametersHash();
				String subscriber = edr.getsubscriberNumber();
				String trama = null;	
				
				if(subscriber ==  null){
					subscriber = edr.getSubscriberId();
				}
				
				if(subscriber ==  null){
					subscriber = edr.getMsisdn();
					if(edr.getConsumo()!=null){
						SimpleDateFormat format = new SimpleDateFormat(Constants.DATEFORMAR);
						Date date = new Date();
						trama = "|" + format.format(date) + "|" + Constants.FINPAQUETE + "|" + null + "|" + "|" + null+ "|" + null + "|" + subscriber + "|" + Constants.DATOSVALUE  ;
						try {
							if(trama!=null){								
								callSocket(trama);
							}
						} catch (Exception e) {
							System.out.println(subscriber  + " : " + e.getMessage());
						}
					}
				}else{					
									
					String subaccount_1_expiryDate=null;
					String subaccount_2_expiryDate=null;					
					String event = edr.getEventType();
					
					if(event ==null){
						event="";
					}
					
					if(event.equalsIgnoreCase(Constants.SUBACCOUNTEXPIRY)){
						subaccount_1_expiryDate = edr.getParameterValue(Constants.EFFECTIVETIME);
						subaccount_2_expiryDate = edr.getParameterValue(Constants.EXPIRATIONTIME);					
						subaccount_2_expiryDate = getDate(subaccount_2_expiryDate, edr);
						String accont = edr.getParameterValue(Constants.FREERESOURCECODE);
						
						if(accont==null){
							accont = edr.getParameterValue(Constants.SUBACCOUNTCODE);
						}else{
							if(Constants.SMS.contains(accont)){
								 accont = Constants.SMSVALUE;
							 }else if(Constants.VOZ.contains(accont)){
								 accont = Constants.VOZVALUE;
							 }else{
								 accont = Constants.DATOSVALUE;
							 }
						}					
						trama = "|" + subaccount_1_expiryDate + "|" + event + "|" + null + "|" + "|" + null+ "|" + subaccount_2_expiryDate + "|" +subscriber  + "|" + accont;
					}else if(event.equalsIgnoreCase(Constants.INSUFICIENTE)){	
						subaccount_2_expiryDate = Calendar.getInstance().getTime().toString();
						trama = "|" + null + "|" + event + "|" + null + "|" + "|" + null + "|" + subaccount_2_expiryDate + "|" +subscriber ;				
					}else if(event.equalsIgnoreCase(Constants.LOWFIVE)){
						subaccount_2_expiryDate = Calendar.getInstance().getTime().toString();
						trama = "|" + null + "|" + event + "|" + null + "|" + "|" + null + "|" +subaccount_2_expiryDate+ "|" +subscriber ;
					}else{					
						try {
							String RechargeAmount = edr.getParameterValue(Constants.RECHARGEAMOUNT);
							subaccount_1_expiryDate = edr.getParameterValue(Constants.SUBACCOUNT_1_EXPIRYDATE);
							String userdefinedstring1 = edr.getParameterValue(Constants.USERDEFINEDSTRING1);
							subaccount_2_expiryDate = edr.getParameterValue(Constants.SUBACCOUNT_2_EXPIRYDATE);
							int amount = Integer.parseInt(RechargeAmount);
							if(amount> 10000){
								amount = amount/1000000;
							}					
							subaccount_2_expiryDate = getDate(subaccount_2_expiryDate, edr);								
							if(userdefinedstring1==null || userdefinedstring1.equalsIgnoreCase("") ){
								userdefinedstring1 = Constants.T4;
							}					
							trama = "|" + subaccount_1_expiryDate + "|" + Constants.RECHARGE + "|" + amount + "|" + "|" + userdefinedstring1+ "|" +subaccount_2_expiryDate+ "|" +subscriber ;
						} catch (Exception e) {
							e.printStackTrace();
						}
						
					}
					try {
						if(trama!=null){
							callSocket(trama);
						}
					} catch (Exception e) {
						System.out.println(subscriber  + " : " + e.getMessage());
					}
				}
				
			
				
				
			}  
		} catch (JMSException e) {
			log.log(Level.SEVERE, Constants.ERRORJMS);
			e.printStackTrace();
		}
		finally {
			if(_consumer != null)
				try {
					_consumer.close();
				} catch (JMSException e1) {
					log.log(Level.WARNING, Constants.ERRORJMS);
					e1.printStackTrace();
				}
			if(session != null)
				try {
					session.close();
				} catch (JMSException e) {
					log.log(Level.WARNING, Constants.ERRORJMS);
					e.printStackTrace();
				}
		}
	}
	
	
	private String getDate(String subaccount_2_expiryDate, EventDetailRecord edr  ){	
		SimpleDateFormat format = new SimpleDateFormat(Constants.DATEFORMAR);
		if(subaccount_2_expiryDate==null || subaccount_2_expiryDate.equalsIgnoreCase("") ){
			subaccount_2_expiryDate = edr.getParameterValue(Constants.C2S_DATETIME);
		}else{
			
			try {
				subaccount_2_expiryDate = String.valueOf(format.parse(subaccount_2_expiryDate));
			} catch (Exception e) {
				subaccount_2_expiryDate = Calendar.getInstance().getTime().toString();
			}
		}		
		if(subaccount_2_expiryDate==null || subaccount_2_expiryDate.equalsIgnoreCase("") ){
			subaccount_2_expiryDate = edr.getParameterValue(Constants.FREERESOURCE_1_EXPIRYDATE);
			try {
				subaccount_2_expiryDate = String.valueOf(format.parse(subaccount_2_expiryDate));
			} catch (Exception e) {
				subaccount_2_expiryDate = Calendar.getInstance().getTime().toString();
			}
		}		
		return subaccount_2_expiryDate;
	}
	
	private void callSocket(String trama) {
	     	Socket smtpSocket = null;  
	        DataOutputStream os = null;
	        DataInputStream is = null;
	        try {
	            smtpSocket = new Socket (Constants.socketUrl, Constants.socetPort);
	            os = new DataOutputStream(smtpSocket.getOutputStream());
	            is = new DataInputStream(smtpSocket.getInputStream());
	            if (smtpSocket != null && os != null && is != null) {
	    		        os.writeBytes(trama + Constants.QUEUEFINAL);    	        
	    		        String responseLine;
	    		        while ((responseLine = is.readLine()) != null) {
	    		            System.out.println("Server: " + responseLine + "||" + trama);
	    		            break;
	    		        }
	    	    }
	        } catch (IOException e) {
	            System.err.println(Constants.ERRORSOCKET + e.getMessage());
	            e.printStackTrace();
	        }finally{
	        	if(os != null){
	        		try {
						os.close();
					} catch (IOException e) {
						e.printStackTrace();
					}
	        	}	        	
	        	if(is != null){
	        		try {
	        			is.close();
					} catch (IOException e) {
						e.printStackTrace();
					}
	        	}
	        	
	        	if(smtpSocket != null){
	        		try {
	        			smtpSocket.close();
					} catch (IOException e) {
						e.printStackTrace();
					}
	        	}
	        }
	}

	private boolean startupQueueConnection()  {
		if(_queueConn != null) {
			try {
				_queueConn.close();
				_queueConn = null;
			} catch (JMSException e) {
				e.printStackTrace();
			}
		}		
		
		InitialContext ctx = null;
        QueueConnectionFactory qcf = null;
        Hashtable<String, String> properties = new Hashtable<String, String>();
        properties.put(Context.INITIAL_CONTEXT_FACTORY, "weblogic.jndi.WLInitialContextFactory");
        properties.put(Context.PROVIDER_URL, Constants.urlColas);

        try {
            ctx = new InitialContext(properties);
            qcf = (QueueConnectionFactory) ctx.lookup(Constants.connectionFactory);
            _queue = (Queue) ctx.lookup(Constants.queueName);
            _queueConn = qcf.createQueueConnection();
            _queueConn.start();
            log.log(Level.INFO, "Queue connection successful!");
            ctx.close();
    		return true;            
        } catch (NamingException e) {
			e.printStackTrace();
			return false;
		} catch (JMSException e) {
			e.printStackTrace();
			return false;
		} 
	}
	
}
