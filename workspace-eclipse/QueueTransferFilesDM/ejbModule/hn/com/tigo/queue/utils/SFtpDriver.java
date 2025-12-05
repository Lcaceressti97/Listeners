package hn.com.tigo.queue.utils;


import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Vector;

import org.apache.commons.io.IOUtils;

import com.jcraft.jsch.Channel;
import com.jcraft.jsch.ChannelSftp;
import com.jcraft.jsch.ChannelSftp.LsEntry;
import com.jcraft.jsch.JSch;
import com.jcraft.jsch.JSchException;
import com.jcraft.jsch.Session;
import com.jcraft.jsch.SftpATTRS;
import com.jcraft.jsch.SftpException;

public class SFtpDriver {
	
	ChannelSftp sftpChannel = null;
	Session session = null;
	
	public boolean conection(final String server,final int port,final String user,final String pass) throws IOException {
		JSch jsch = new JSch();
        try {
            session = jsch.getSession(user, server, port);
            jsch.addIdentity(pass);
            session.setConfig("StrictHostKeyChecking", "no");            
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
	
	public String readFile(final String pathFile) throws IOException, SftpException {
		InputStream stream = sftpChannel.get(pathFile);
		return IOUtils.toString(stream, StandardCharsets.UTF_8);
	}
	
	public void moveFile(final String oldPath, final String newPath, final String fileName) throws SftpException {
		sftpChannel.cd(newPath);
		sftpChannel.rename(oldPath + fileName ,newPath + fileName);
		sftpChannel.cd(oldPath);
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
	
	public void saveFile(final byte[] file,final String fileName, final String path) throws IOException, SftpException {
		InputStream stream = new ByteArrayInputStream (file);
		sftpChannel.put(stream, path+"/"+fileName);	
		stream.close();
	}
	
	public boolean exitsDirectory(final String path) throws SftpException {
		try {
			sftpChannel.ls(path);
			return true;
		} catch (Exception e) {
            return false;
        }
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
