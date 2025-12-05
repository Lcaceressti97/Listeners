package com.millicom.rm.api.util;

import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

import javax.faces.context.FacesContext;
import javax.servlet.http.HttpServletResponse;

import com.millicom.rm.api.enums.EnumAttachmentType;
import com.millicom.rm.api.exceptions.BaseException;
import com.millicom.rm.api.exceptions.TechnicalException;
import com.millicom.rm.api.logger.RMLogger;
import com.millicom.rm.api.logger.RMLoggerFactory;

/**
 * @author gquinones
 * 
 */
public final class FileUtil {

	/**
	 * The logger.
	 */
	private static RMLogger logger = RMLoggerFactory.getLogger(FileUtil.class);

	/**
	 * 
	 */
	private static FileUtil instance;

	/**
	 * Separator character of system folder paths
	 */
	private String fileSeparator = System.getProperty("file.separator");

	/**
	 * Temporary directory of the server where the downloaded files will be stored
	 */
	private String temporalFolder = System.getProperty("java.io.tmpdir") + fileSeparator;

	/**
	 * 
	 */
	private FileUtil() {
	}

	/**
	 * Gets the unique instance of the class
	 * 
	 * @return
	 */
	public static FileUtil getInstance() {
		if (instance == null) {
			instance = new FileUtil();
		}
		return instance;
	}

	/**
	 * Returns the path to the system temporary directory
	 * 
	 * @return
	 */
	public String getTemporalFolder() {
		return temporalFolder;
	}

	/**
	 Returns the separator character of routes
	 * 
	 * @return
	 */
	public String getFileSeparator() {
		return fileSeparator;
	}

	/**
	 * Method that given a full name of a file proceeds to rename
	 * 
	 * @param file
	 * @param fullFileName
	 * @return
	 */
	public File renameFile(File file, String fullFileName) {
		File newFile = new File(file.getParent() + FileUtil.getInstance().getFileSeparator() + fullFileName);
		// checks if the file exists to delete
		if (newFile.exists()) {
			newFile.delete();
		}
		file.renameTo(newFile);
		return newFile;
	}

	/**
	 * Given the name file, return the name without the extension
	 * 
	 * @param fullFileName
	 * @return
	 */
	public String getFileName(String fullFileName) {
		return fullFileName.contains(".") ? fullFileName.substring(0, fullFileName.lastIndexOf('.')) : fullFileName;
	}

	/**
	 * Given the name of a file, returns the extension if this is included
	 * 
	 * @param fullFileName
	 * @return
	 */
	public String getFileExtension(String fullFileName) {
		return fullFileName.contains(".") ? fullFileName.substring(fullFileName.lastIndexOf('.') + 1) : "";
	}

	/**
	 * Given a path and filename checks whether the file exists. If not, create the file
	 * 
	 * @param fileName
	 * @param path
	 * @return
	 * @throws IOException
	 */
	public File getOrCreateFile(String path, String fileName) throws IOException {
		File file = new File(path + fileName);

		if (!file.createNewFile()) {
			String value[] = fileName.split("\\.");
			file = new File(path + value[0] + "." + value[1]);
		}
		return file;
	}

	/**
	 * @param path
	 * @return
	 */
	public Boolean isValidPath(String path) {
		if (path.contains("/")) {
			return Boolean.FALSE;
		}
		for (int i = 0; i < path.length(); i++) {
			if (i > 1 && (i + 1) < path.length()) {
				if (path.charAt(i) == path.charAt(i + 1) && path.charAt(i) == '\\') {
					return Boolean.FALSE;
				}
			}
		}
		return Boolean.TRUE;
	}

	/**
	 * Takes a path and check if it ends in the path separator
	 * 
	 * @param path
	 * @return
	 */
	public String normalizePath(String path) {
		return path.endsWith(fileSeparator) ? path : path + fileSeparator;
	}

	/**
	 * Given a File object, returned as an array of bytes
	 * 
	 * @param file
	 * @return
	 */
	public byte[] getFileBytes(File file) {

		// Variable to save the file content
		byte[] fileContent = null;
		ByteArrayOutputStream baos = new ByteArrayOutputStream();
		FileInputStream fis = null;
		BufferedInputStream bis = null;
		try {
			baos.reset();
			fis = new FileInputStream(file);
			bis = new BufferedInputStream(fis);
			// define the buffer size
			byte[] buffer = new byte[4096];
			int bytesRead;
			while ((bytesRead = bis.read(buffer)) >= 0) {
				baos.write(buffer, 0, bytesRead);
			}
			baos.flush();
			fileContent = baos.toByteArray();
		} catch (IOException e) {
			logger.error("Error loading the file " + file.getName(), e);
		} finally {
			DataStreamUtil.resetByteArrayOutputStream(baos);
			DataStreamUtil.closeByteArrayOutputStream(baos);
			DataStreamUtil.closeFileInputStreamm(fis);
			DataStreamUtil.closeBufferedInputStream(bis);
		}
		return fileContent;
	}

	/**
	 * Write bytes to a file given
	 * 
	 * @param content
	 * @return
	 */
	public void writeBytesIntoFile(byte[] content, File file) {

		OutputStream ops = null;
		ByteArrayInputStream bis = new ByteArrayInputStream(content);
		try {
			int data = 0;
			ops = new FileOutputStream(file);

			while ((data = bis.read()) != -1) {
				ops.write(data);
			}
		} catch (Exception e) {
			logger.error("Error writing bytes into the file", e);
			throw new TechnicalException("Error writing bytes into the file " + file.getName());
		} finally {
			DataStreamUtil.closeOutputStream(ops);
			DataStreamUtil.closeByteArrayInputStream(bis);
		}
	}

	/**
     * @param content
     * @param fileName
     * @param attachmentType
     */
    public void downloadFile(byte[] content, String fileName, EnumAttachmentType attachmentType, Object responseContext){
        try{
            HttpServletResponse response = (HttpServletResponse)responseContext;
            response.setContentType(attachmentType.getMimeType());
            response.setHeader("Content-Disposition", "attachment; filename=\"" + fileName + "." + attachmentType.getExtension() + "\"");
            response.setContentLength(content.length);
            response.getOutputStream().write(content);
            response.getOutputStream().flush();
            response.getOutputStream().close();
            
            FacesContext.getCurrentInstance().responseComplete();
        }catch(Exception ex){
        	logger.error("Ha ocurrido un error enviando el archivo para descarga ",ex);
        }
    }
    
    /**
     * @param file
     * @param fileName
     * @param attachmentType
     */
    public void downloadFile(File file, String fileName, EnumAttachmentType attachmentType, Object responseContext){
    	byte[] fileContent = getFileBytes(file);
    	downloadFile(fileContent, fileName, attachmentType, responseContext);
    }
    
	
	/**
	 * Delete file.
	 *
	 * @param filepath the filepath
	 * @return the boolean
	 * @throws BaseException the base exception
	 */
	public Boolean deleteFile(String filepath) throws BaseException {
		File file = new File(filepath);
		try {
			return file.delete();
		} catch (Exception e) {
			logger.error("Error getting file " + file, e);
			throw new BaseException("Error getting file " + file, e);
		}
	}
}
