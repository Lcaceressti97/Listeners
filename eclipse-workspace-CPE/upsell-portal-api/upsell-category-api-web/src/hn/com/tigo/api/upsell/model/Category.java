package hn.com.tigo.api.upsell.model;

import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

import hn.com.tigo.util.jpa.model.AbstractEntity;

@XmlRootElement
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(propOrder = {
        "id",
        "name",
        "description",
        "subCategories"
})
@Entity
@Table(name = "UP_CATEGORY")
public class Category extends AbstractEntity<Long> {

    private static final long serialVersionUID = 2810374711163053757L;

    @XmlElement
    @Id
    @Column(name = "CATEGORY_ID")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_UP_CATEGORY")
    @SequenceGenerator(sequenceName = "SQ_UP_CATEGORY", allocationSize = 1, name = "SEQ_UP_CATEGORY")
    private Long id;

    @XmlElement
    @Column(name = "CATEGORY_NAME", unique = true, nullable = false)
    private String name;

    @XmlElement
    @Column(name = "CATEGORY_DESCRIPTION")
    private String description;

    @XmlElement
    @OneToMany(fetch = FetchType.EAGER, mappedBy = "category")
    private Set<SubCategory> subCategories;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public Set<SubCategory> getSubCategories() {
        return subCategories;
    }

    public void setSubCategories(Set<SubCategory> subCategories) {
        this.subCategories = subCategories;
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
        Category other = (Category) obj;
        if (id == null) {
            if (other.id != null)
                return false;
        } else if (!id.equals(other.id))
            return false;
        return true;
    }

    @Override
    public Object clone() {
        throw new UnsupportedOperationException("Clone no soportado para esta entidad");
    }

}
