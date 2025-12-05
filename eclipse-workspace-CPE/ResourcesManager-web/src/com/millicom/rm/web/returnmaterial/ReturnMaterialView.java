/**
 * 
 */
package com.millicom.rm.web.returnmaterial;

import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import javax.annotation.PostConstruct;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;

import com.millicom.rm.api.lang.MessagesProperties;
import com.millicom.rm.entity.business.ReturnMaterial;
import com.millicom.rm.entity.business.ReturnMaterialDetail;
import com.millicom.rm.interfaces.lookup.HandlerLookupEjb;
import com.millicom.rm.web.mail.EmailSender;
import com.millicom.rm.web.util.FacesMessages;

/**
 * @author jdsoto@stefanini.com
 *
 */

@ManagedBean
@SessionScoped
public class ReturnMaterialView implements Serializable {

    private static final long serialVersionUID = 1L;

    private List<ReturnMaterial> returnMaterialList;

    private ReturnMaterial selectedReturnMaterial;

    private List<ReturnMaterialDetail> selectedReturnMaterialDetail;

    private SimpleDateFormat format = new SimpleDateFormat("dd/MM/yyyy");

    @PostConstruct
    public void init() {
	returnMaterialList = HandlerLookupEjb.getReturnMaterialBean().getReturnMaterialData();
    }

    /**
     * @return the returnMaterial
     */
    public List<ReturnMaterial> getReturnMaterialList() {
	return returnMaterialList;
    }

    /**
     * @param returnMaterial
     *            the returnMaterial to set
     */
    public void setReturnMaterialList(List<ReturnMaterial> returnMaterialList) {
	this.returnMaterialList = returnMaterialList;
    }

    /**
     * @return the selectedReturnMaterial
     */
    public ReturnMaterial getSelectedReturnMaterial() {
	return selectedReturnMaterial;
    }

    /**
     * @param selectedReturnMaterial
     *            the selectedReturnMaterial to set
     */
    public void setSelectedReturnMaterial(ReturnMaterial selectedReturnMaterial) {
	this.selectedReturnMaterial = selectedReturnMaterial;
    }

    /**
     * @return the selectedReturnMaterialDetail
     */
    public List<ReturnMaterialDetail> getSelectedReturnMaterialDetail() {
	return selectedReturnMaterialDetail;
    }

    /**
     * @param selectedReturnMaterialDetail
     *            the selectedReturnMaterialDetail to set
     */
    public void setSelectedReturnMaterialDetail(List<ReturnMaterialDetail> selectedReturnMaterialDetail) {
	this.selectedReturnMaterialDetail = selectedReturnMaterialDetail;
    }

    public void acceptMaterials() {
	HandlerLookupEjb.getReturnMaterialBean().acceptRejectMaterials(selectedReturnMaterialDetail, true);
	FacesMessages.printMessageBundle(null, "message.success.returnMaterials.supervisor",
		FacesMessage.SEVERITY_INFO);
	EmailSender
		.sendAsyncMail(
			MessagesProperties.getProperty("message.subject.accepted.email.supervisor",
				selectedReturnMaterialDetail.get(0).getWarehouseMaterial().getSupervisorOwner()
					.getName()),
			MessagesProperties.getProperty("msg.return.mat.accept.notif.mail.body",
				selectedReturnMaterialDetail.get(0).getWarehouseMaterial().getSupervisorOwner()
					.getName(),
				selectedReturnMaterial.getId(), format.format(new Date())),
			selectedReturnMaterial.getProvider().getEmail());
	init();
    }

    public void rejectMaterials() {
	HandlerLookupEjb.getReturnMaterialBean().acceptRejectMaterials(selectedReturnMaterialDetail, false);
	FacesMessages.printMessageBundle(null, "message.success.materials.rejected", FacesMessage.SEVERITY_INFO);
	EmailSender
		.sendAsyncMail(
			MessagesProperties.getProperty("message.subject.reject.email.supervisor",
				selectedReturnMaterialDetail.get(0).getWarehouseMaterial().getSupervisorOwner()
					.getName()),
			MessagesProperties.getProperty("msg.return.mat.reject.notif.mail.body",
				selectedReturnMaterialDetail.get(0).getWarehouseMaterial().getSupervisorOwner()
					.getName(),
				selectedReturnMaterial.getId(), format.format(new Date())),
			selectedReturnMaterial.getProvider().getEmail());
	init();
    }
}
