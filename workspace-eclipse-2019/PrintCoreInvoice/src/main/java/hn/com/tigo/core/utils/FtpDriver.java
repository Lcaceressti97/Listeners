package hn.com.tigo.core.utils;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.Calendar;

import org.apache.commons.net.ftp.FTPClient;
import org.apache.commons.net.ftp.FTPSClient;

import com.jcraft.jsch.SftpException;

import hn.com.tigo.core.invoice.utils.InvoiceConstantListener;

public class FtpDriver {
	
	FTPSClient ftpClient = new FTPSClient();
	
	public void conection(final String server,final int port,final String user,final String pass) throws IOException {
		if (!ftpClient.isConnected()) {
			ftpClient.connect(server);
			ftpClient.login(user,pass);
			//ftpClient.enterLocalPassiveMode();
		}
	}
	
	public void disconet() throws IOException {
		if (ftpClient.isConnected()) {
			ftpClient.logout();
			ftpClient.disconnect();
		}
	}
	
	public boolean changeDirectory(final String path) throws IOException {
		ftpClient.changeWorkingDirectory(path);
		if (ftpClient.getReplyCode() == 550) {
			throw new IOException(InvoiceConstantListener.NO_FOUND_DIRECTORY);
		}
		ftpClient.enterLocalPassiveMode();
		return true;
	}
	
	public InputStream readFile(final String nameFile) throws IOException {
		return ftpClient.retrieveFileStream(nameFile);
	}
	
	
	public String[] fileName() throws IOException {
		return ftpClient.listNames();
	}

	public boolean rename(String from, String to) throws IOException {
		boolean success=false;
		success = ftpClient.rename(from, to);
		return success;
	}
	
	public String printWorkingDirectory() throws IOException {
		return ftpClient.printWorkingDirectory();

	}
	
public void saveFile(final byte[] file,final String fileName, final boolean isNormal, final String cycle, final String routeId, final long reProcess) throws IOException, SftpException {
		
		InputStream stream = new ByteArrayInputStream (file);
		String typeInvoice="";
		typeInvoice = (isNormal)?"BillRunNormal":"BillRunResume";
		
		String path="/data";
		if("01".equalsIgnoreCase(routeId)) {
			path="/T1/"+cycle;
		}else if("02".equalsIgnoreCase(routeId)) {
			path="/T2/"+cycle;
		}else if("03".equalsIgnoreCase(routeId)) {
			path="/T3/"+cycle;
		}
		ftpClient.mkd(path);
		if(reProcess == 1) {
			SimpleDateFormat df = new SimpleDateFormat("yyyyMMdd");
			path = path+"/"+df.format(Calendar.getInstance().getTime());
			ftpClient.mkd(path);
		}
		path=path+"/"+typeInvoice;
		ftpClient.mkd(path);
		ftpClient.storeFile(path+"/"+fileName, stream);
		stream.close();
	}
	
}
