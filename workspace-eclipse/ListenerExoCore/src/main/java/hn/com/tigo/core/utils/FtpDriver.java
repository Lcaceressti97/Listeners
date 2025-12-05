package hn.com.tigo.core.utils;

import java.io.IOException;
import java.io.InputStream;

import org.apache.commons.net.ftp.FTPClient;

import hn.com.tigo.core.invoice.utils.InvoiceConstantListener;

public class FtpDriver {
	
	FTPClient ftpClient = new FTPClient();
	
	public void conection(final String server,final int port,final String user,final String pass) throws IOException {
		if (!ftpClient.isConnected()) {
			ftpClient.connect(server, port);
			ftpClient.login(user,pass);
			ftpClient.enterLocalPassiveMode();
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
	
}
