
package com.tigo.business.activation.recovery.v1;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;
import com.tigo.business.account.v1.AccountType;
import com.tigo.business.asset_client.schema.v1.ClientType;
import com.tigo.business.product.schema.v1.ProductListType;


/**
 * <p>Clase Java para recovery_type complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="recovery_type"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="CheckPoint" type="{http://www.w3.org/2001/XMLSchema}string" minOccurs="0"/&gt;
 *         &lt;element ref="{http://tigo.com/business/asset_client/schema/v1}AssetClient" minOccurs="0"/&gt;
 *         &lt;element ref="{http://tigo.com/business/account/v1}Account" minOccurs="0"/&gt;
 *         &lt;element ref="{http://tigo.com/business/product/schema/v1}ProductList" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "recovery_type", propOrder = {
    "checkPoint",
    "assetClient",
    "account",
    "productList"
})
public class RecoveryType {

    @XmlElement(name = "CheckPoint", namespace = "")
    protected String checkPoint;
    @XmlElement(name = "AssetClient", namespace = "http://tigo.com/business/asset_client/schema/v1")
    protected ClientType assetClient;
    @XmlElement(name = "Account", namespace = "http://tigo.com/business/account/v1")
    protected AccountType account;
    @XmlElement(name = "ProductList", namespace = "http://tigo.com/business/product/schema/v1")
    protected ProductListType productList;

    /**
     * Obtiene el valor de la propiedad checkPoint.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCheckPoint() {
        return checkPoint;
    }

    /**
     * Define el valor de la propiedad checkPoint.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCheckPoint(String value) {
        this.checkPoint = value;
    }

    /**
     * Obtiene el valor de la propiedad assetClient.
     * 
     * @return
     *     possible object is
     *     {@link ClientType }
     *     
     */
    public ClientType getAssetClient() {
        return assetClient;
    }

    /**
     * Define el valor de la propiedad assetClient.
     * 
     * @param value
     *     allowed object is
     *     {@link ClientType }
     *     
     */
    public void setAssetClient(ClientType value) {
        this.assetClient = value;
    }

    /**
     * Obtiene el valor de la propiedad account.
     * 
     * @return
     *     possible object is
     *     {@link AccountType }
     *     
     */
    public AccountType getAccount() {
        return account;
    }

    /**
     * Define el valor de la propiedad account.
     * 
     * @param value
     *     allowed object is
     *     {@link AccountType }
     *     
     */
    public void setAccount(AccountType value) {
        this.account = value;
    }

    /**
     * Obtiene el valor de la propiedad productList.
     * 
     * @return
     *     possible object is
     *     {@link ProductListType }
     *     
     */
    public ProductListType getProductList() {
        return productList;
    }

    /**
     * Define el valor de la propiedad productList.
     * 
     * @param value
     *     allowed object is
     *     {@link ProductListType }
     *     
     */
    public void setProductList(ProductListType value) {
        this.productList = value;
    }

}
