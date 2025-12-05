package hn.com.tigo.josm.mobiquity.core;



import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

import com.comviva.mfs.eig.sample.webservices.CashIN;


/**
 * The class RootRequest contains the request to consume Cashin for MobiquityDriver project.
 *
 * @author Laura Urrego, Hsabillon <mailto:hsabillon@stefaninicolombia.com/>
 * @version 1.0.0
 * @since 08-jul-2015
 */
@XmlRootElement
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType
public class RootRequest {

	/** The req. */
	@XmlElement
	 protected CashIN req;

	 /**
 	 * Gets the req.
 	 *
 	 * @return the req
 	 */
 	public CashIN getReq() {
	  return req;
	 }

	 /**
 	 * Sets the req.
 	 *
 	 * @param req the new req
 	 */
 	public void setReq(CashIN req) {
	  this.req = req;
	 }
}
