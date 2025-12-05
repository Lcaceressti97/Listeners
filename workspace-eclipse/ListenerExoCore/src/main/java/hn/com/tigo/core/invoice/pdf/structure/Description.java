/**
 * Class Description.
 * 
 * @author Leonardo Vijil
 * @since 26/6/2020
 */
package hn.com.tigo.core.invoice.pdf.structure;

public class Description {

    private String descriptionData;
    private String quantityData;
    private String priceData;
    private String subTotalData;
    private String total;
    private String discountData;
    private String type;

    public Description(final String descriptionData, final String quantityData, final String priceData, final String subTotalData,
            final String discountData, final String total, final String type) {

        this.descriptionData = descriptionData;
        this.quantityData = quantityData;
        this.priceData = priceData;
        this.subTotalData = subTotalData;
        this.total = total; 
        this.discountData = discountData;
        this.type = type;
    }

    public String getDescriptionData() {
        return descriptionData;
    }

    public void setDescriptionData(String descriptionData) {
        this.descriptionData = descriptionData;
    }

    public String getQuantityData() {
        return quantityData;
    }

    public void setQuantityData(String quantityData) {
        this.quantityData = quantityData;
    }

    public String getPriceData() {
        return priceData;
    }

    public void setPriceData(String priceData) {
        this.priceData = priceData;
    }

    public String getSubTotalData() {
        return subTotalData;
    }

    public void setSubTotalData(String subTotalData) {
        this.subTotalData = subTotalData;
    }

    public String getTotal() {
        return total;
    }

    public void setTotal(String total) {
        this.total = total;
    }

    public String getDiscountData() {
        return discountData;
    }

    public void setDiscountData(String discountData) {
        this.discountData = discountData;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

}
