package hn.com.tigo.core.cassandra;

public class Query {
	
	public static final String FTP_SELECT = "SELECT paths,status,company,idprocess,month,date,hour,directory FROM filesToProcess WHERE month=? and date=? and hour=?;";
	public static final String FTP_CREDENTIALS = "SELECT * FROM credentialsFtp where id=1;";	
	public static final String INSERT_LOG = "INSERT INTO logProcess(xmlname,month,date,company,error,idprocess,xml,directory,startprocess,endprocess,paths,status) VALUES(?,?,?,?,?,?,?,?,?,?,?,?);";	
	public static final String PREFACT_XML = "INSERT INTO invoice(uuid,date,company,cycle,idprocess,xml,xmlname,invoicebase64,billingcycleid,billingtype,custcode,custid,custtype,emailaddr,exchangerate,smsaddr,jsonstr) VALUES(uuid(),?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?);";
	public static final String FTP_UPDATE = "UPDATE filesToProcess set status=?,error=? where month=? and date=? and hour=? and idprocess=?;";
	public static final String UPDATE_LOG = "UPDATE logProcess set status=?,xml=?,startprocess=?,endprocess=?,error=? where xmlname=?;";
}
