
package com.tigo.business.account.v1;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;
import com.tigo.entity.account.info.v1.AccountInformationType;


/**
 * <p>Clase Java para account_type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="account_type"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element ref="{http://tigo.com/entity/account/info/v1}AccountInformation"/&gt;
 *         &lt;element name="AddressList" type="{http://tigo.com/business/account/v1}address_list_type" minOccurs="0"/&gt;
 *         &lt;element name="ContactList" type="{http://tigo.com/business/account/v1}contact_list_type" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "account_type", propOrder = {
    "accountInformation",
    "addressList",
    "contactList"
})
public class AccountType {

    @XmlElement(name = "AccountInformation", namespace = "http://tigo.com/entity/account/info/v1", required = true)
    protected AccountInformationType accountInformation;
    @XmlElement(name = "AddressList")
    protected AddressListType addressList;
    @XmlElement(name = "ContactList")
    protected ContactListType contactList;

    /**
     * Obtiene el valor de la propiedad accountInformation.
     * 
     * @return
     *     possible object is
     *     {@link AccountInformationType }
     *     
     */
    public AccountInformationType getAccountInformation() {
        return accountInformation;
    }

    /**
     * Define el valor de la propiedad accountInformation.
     * 
     * @param value
     *     allowed object is
     *     {@link AccountInformationType }
     *     
     */
    public void setAccountInformation(AccountInformationType value) {
        this.accountInformation = value;
    }

    /**
     * Obtiene el valor de la propiedad addressList.
     * 
     * @return
     *     possible object is
     *     {@link AddressListType }
     *     
     */
    public AddressListType getAddressList() {
        return addressList;
    }

    /**
     * Define el valor de la propiedad addressList.
     * 
     * @param value
     *     allowed object is
     *     {@link AddressListType }
     *     
     */
    public void setAddressList(AddressListType value) {
        this.addressList = value;
    }

    /**
     * Obtiene el valor de la propiedad contactList.
     * 
     * @return
     *     possible object is
     *     {@link ContactListType }
     *     
     */
    public ContactListType getContactList() {
        return contactList;
    }

    /**
     * Define el valor de la propiedad contactList.
     * 
     * @param value
     *     allowed object is
     *     {@link ContactListType }
     *     
     */
    public void setContactList(ContactListType value) {
        this.contactList = value;
    }

}
