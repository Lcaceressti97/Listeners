package hn.com.tigo.api.upsell.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;
import javax.xml.bind.annotation.XmlType;

import hn.com.tigo.util.jpa.model.AbstractEntity;

@XmlRootElement
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(propOrder = {
        "id",
        "name",
        "description"
})
@Entity
@Table(name = "UP_CAMPAIGN_GROUP")
public class CampaignGroup extends AbstractEntity<Long> {

    private static final long serialVersionUID = -1394100582348867320L;

    @XmlElement(name = "id")
    @Id
    @Column(name = "CMPG_GROUP_ID")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_UP_CAMPAIGN_GROUP")
    @SequenceGenerator(sequenceName = "SQ_UP_CAMPAIGN_GROUP", allocationSize = 1, name = "SEQ_UP_CAMPAIGN_GROUP")
    private Long id;

    @XmlElement(name = "name")
    @Column(name = "CMPG_GROUP_NAME")
    private String name;

    @XmlElement(name = "description")
    @Column(name = "CMPG_GROUP_DESCRIPTION")
    private String description;

    @XmlTransient
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "SUB_CATEGORY_ID")
    private SubCategory subCategory;

    @Override
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public SubCategory getSubCategory() {
        return subCategory;
    }

    public void setSubCategory(SubCategory subCategory) {
        this.subCategory = subCategory;
    }

    public void setId(Long id) {
        this.id = id;
    }

    @Override
    public Object clone() {
        throw new UnsupportedOperationException("Clone no soportado para esta entidad");
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = super.hashCode();
        result = prime * result + ((id == null) ? 0 : id.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (!super.equals(obj))
            return false;
        if (getClass() != obj.getClass())
            return false;
        CampaignGroup other = (CampaignGroup) obj;
        if (id == null) {
            if (other.id != null)
                return false;
        } else if (!id.equals(other.id))
            return false;
        return true;
    }

}
