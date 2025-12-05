package hn.com.tigo.core.utils;


import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Vector;

import com.jcraft.jsch.Channel;
import com.jcraft.jsch.ChannelSftp;
import com.jcraft.jsch.ChannelSftp.LsEntry;
import com.jcraft.jsch.JSch;
import com.jcraft.jsch.JSchException;
import com.jcraft.jsch.Session;
import com.jcraft.jsch.SftpATTRS;
import com.jcraft.jsch.SftpException;

public class SFtpDriverPrint {
	
	ChannelSftp sftpChannel = null;
	Session session = null;
	
	public boolean conection(final String server,final int port,final String user,final String pass) throws IOException {
		JSch jsch = new JSch();
        try {
            session = jsch.getSession(user, server, port);
            session.setConfig("StrictHostKeyChecking", "no");
            session.setPassword(pass);
            session.connect();

            Channel channel = session.openChannel("sftp");
            channel.connect();
            sftpChannel = (ChannelSftp) channel;
            return true;
        } catch (JSchException e) {
            e.printStackTrace();  
            return false;
        }
	}
	
	public void disconet() throws IOException {
		if(sftpChannel!=null) {
			if (sftpChannel.isConnected()) {
				sftpChannel.exit();
				sftpChannel.disconnect();
	            session.disconnect();
			}
		}
	}
	
	public boolean changeDirectory(final String path) throws SftpException {
		sftpChannel.cd(path);
		return true;
	}
	
	public InputStream readFile(final String pathFile) throws IOException, SftpException {
		InputStream stream = sftpChannel.get(pathFile);
		return stream;
	}
	
	public boolean saveFile1(final String dir) {
		
		return false;
	}
	
	public void createDir(final String path) throws SftpException {
		SftpATTRS attrs=null; 
		try { 
		    attrs = sftpChannel.stat(path); 
		} catch (Exception e) { 
		    System.out.println(path+" not found"); 
		} 

		if (attrs != null) { 
		    System.out.println("Directory exists IsDir="+attrs.isDir()); 
		} else { 
		    System.out.println("Creating dir "+path); 
		    sftpChannel.mkdir(path); 
		} 
	}
	
	public void saveFile(final byte[] file,final String fileName, final boolean isNormal, final String cycle, final String routeId, final long reProcess, final String accountCategory) throws IOException, SftpException {
		
		InputStream stream = new ByteArrayInputStream (file);
		String typeInvoice="";
		typeInvoice = (isNormal)?"BillRunNormal":"BillRunResume";
		String path="/data";
		if(routeId.contains("01")) {
			path=path+"/T1/"+cycle;
		}else if(routeId.contains("02")) {
			path=path+"/T2/"+cycle;
		}else if(routeId.contains("03")) {
			path=path+"/T3/"+cycle;
		}
		this.createDir(path);
		if(reProcess == 1) {
			SimpleDateFormat df = new SimpleDateFormat("yyyyMMdd");
			path = path+"/"+df.format(Calendar.getInstance().getTime());
			this.createDir(path);
		}
		path=path+"/"+typeInvoice;
		this.createDir(path);
		if(accountCategory!=null) {
			path=path+"/"+accountCategory;
			this.createDir(path);
		}
		sftpChannel.put(stream, path+"/"+fileName);	
		stream.close();
	}
	
public void saveFileCanceled(final byte[] file,final String fileName, final boolean isNormal, final String cycle, final String routeId, final long reProcess, final String accountCategory) throws IOException, SftpException {
		
		InputStream stream = new ByteArrayInputStream (file);
		String typeInvoice="";
		typeInvoice = (isNormal)?"BillRunNormal":"BillRunResume";
		String path="/data";
		if(routeId.contains("01")) {
			path=path+"/T1/"+cycle+"_canceled";
		}else if(routeId.contains("02")) {
			path=path+"/T2/"+cycle+"_canceled";
		}else if(routeId.contains("03")) {
			path=path+"/T3/"+cycle+"_canceled";
		}
		this.createDir(path);
		if(reProcess == 1) {
			SimpleDateFormat df = new SimpleDateFormat("yyyyMMdd");
			path = path+"/"+df.format(Calendar.getInstance().getTime());
			this.createDir(path);
		}
		path=path+"/"+typeInvoice;
		this.createDir(path);
		if(accountCategory!=null) {
			path=path+"/"+accountCategory;
			this.createDir(path);
		}
		sftpChannel.put(stream, path+"/"+fileName);	
		stream.close();
	}
	
public void saveFileEcoFactura(final byte[] file,final String fileName, final boolean isNormal, final String cycle, final String routeId, final long reProcess) throws IOException, SftpException {
		
		InputStream stream = new ByteArrayInputStream (file);
		String typeInvoice="";
		typeInvoice = (isNormal)?"BillRunNormal":"BillRunResume";
		String path="/data";
		if(routeId!=null) {
			if(routeId.contains("01")) {
				path=path+"/T1/"+cycle;
			}else if(routeId.contains("02")) {
				path=path+"/T2/"+cycle;
			}else if(routeId.contains("03")) {
				path=path+"/T3/"+cycle;
			}
		}else {
			path=path+"/T1/"+cycle;
		}
		this.createDir(path);
		if(reProcess == 1) {
			SimpleDateFormat df = new SimpleDateFormat("yyyyMMdd");
			path = path+"/"+df.format(Calendar.getInstance().getTime());
			this.createDir(path);
		}
		path=path+"/"+typeInvoice;
		this.createDir(path);
		sftpChannel.put(stream, path+"/"+fileName);	
		stream.close();
	}
	
	@SuppressWarnings({ "unchecked" })
	public String[] fileName(final String path) {
		try {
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
		}catch (SftpException e) {
			return null;
		}
		
	}
	
	public static <T> Object[] convertVectorToArray(Vector<T> vector) { 
        Object[] array = vector.toArray(); 
        return array; 
    } 
	
}
