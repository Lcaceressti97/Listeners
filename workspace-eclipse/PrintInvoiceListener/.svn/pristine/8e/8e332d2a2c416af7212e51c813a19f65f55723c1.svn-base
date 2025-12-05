package hn.com.tigo.printInvoice.utils;


import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.UUID;
import java.util.Vector;

import com.jcraft.jsch.Channel;
import com.jcraft.jsch.ChannelSftp;
import com.jcraft.jsch.ChannelSftp.LsEntry;
import com.jcraft.jsch.JSch;
import com.jcraft.jsch.JSchException;
import com.jcraft.jsch.Session;
import com.jcraft.jsch.SftpException;

public class SFtpDriver {
	
	ChannelSftp sftpChannel = null;
	Session session = null;
	
	public void conection(final String server,final int port,final String user,final String pass) throws IOException {
		JSch jsch = new JSch();
        try {
            session = jsch.getSession(user, server, port);
            session.setConfig("StrictHostKeyChecking", "no");
            session.setPassword(pass);
            session.connect();

            Channel channel = session.openChannel("sftp");
            channel.connect();
            sftpChannel = (ChannelSftp) channel;
        } catch (JSchException e) {
            e.printStackTrace();  
        }
	}
	
	public void disconet() throws IOException {
		if (sftpChannel.isConnected()) {
			sftpChannel.exit();
            session.disconnect();
		}
	}
	
	public boolean mkdir(String dir) throws SftpException {
		sftpChannel.mkdir(dir);
	    return true;
	}
	
	public boolean existFolder() {
		return true;
	}
	
	public boolean changeDirectory(final String path) throws SftpException {
		sftpChannel.cd(path);
		return true;
	}

	@SuppressWarnings({ "unchecked" })
	public void findCycleInDirectory(final String path,final String cycle) throws SftpException {
		Vector<LsEntry> list = sftpChannel.ls(path);
		String[] array = new String[list.size() - 2];
		int index = 0; 
		for (LsEntry file : list) {
			if(".".equalsIgnoreCase(file.getFilename())) {
				continue;
			}else if("..".equalsIgnoreCase(file.getFilename())){
				continue;
			}else {
				array[index++] = "<"+index+"> "+file.getFilename();
				System.out.println ("PDF_REAL_BILL_20200416".equalsIgnoreCase(file.getFilename()));
			}
		}
	}
	
	public InputStream readFile(final String pathFile) throws IOException, SftpException {
		//BufferedReader br = null;
		InputStream stream = sftpChannel.get(pathFile);
            //br = new BufferedReader(new InputStreamReader(stream));
            //String line;
            //while ((line = br.readLine()) != null) {
            //    System.out.println(line);
            //}
		return stream;
	}
	
	public void saveFile(final byte[] file,final String fileName) throws IOException, SftpException {
		InputStream stream = new ByteArrayInputStream (file);
		sftpChannel.put (stream, "/onip/bmbill_mount/bill_nfs/billgen/out/101/0/XML/1/printInvoice/"+fileName);
		//sftpChannel.cd("/onip/bmbill_mount/bill_nfs/billgen/out/101/0/XML/1/printInvoice/");
		//sftpChannel.put(new FileInputStream(f), f.getName());
	}
	
	public InputStream dowloadFile(final String path) throws SftpException {
		return sftpChannel.get(path);
	}
	
	@SuppressWarnings({ "unchecked" })
	public String[] fileName(final String path) throws SftpException {
		Vector<LsEntry> list = sftpChannel.ls(path);
		String[] array = new String[list.size() - 2];
		int index = 0; 
		for (LsEntry file : list) {
			if(".".equalsIgnoreCase(file.getFilename())) {
				continue;
			}else if("..".equalsIgnoreCase(file.getFilename())){
				continue;
			}else {
				array[index++] = file.getFilename();
			}
		}
		return array;
	}
	
	public static <T> Object[] convertVectorToArray(Vector<T> vector) { 
        Object[] array = vector.toArray(); 
        return array; 
    } 
	
}
