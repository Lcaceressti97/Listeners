package hn.com.tigo.api.upsell.model;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.UniqueConstraint;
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
@Table(name = "UP_SUBCATEGORY", uniqueConstraints = @UniqueConstraint(columnNames = { "CATEGORY_ID",
        "SUB_CATEGORY_NAME" }))
@NamedQueries(value = {
        @NamedQuery(name = SubCategory.FIND_BY_CATEGORY_ID, query = "SELECT s FROM SubCategory s JOIN s.category c WHERE c.id = :CATEGORY_ID AND s.status = :STATUS")
})
public class SubCategory extends AbstractEntity<Long> {

    private static final long serialVersionUID = -826409105443985745L;

    public static final String FIND_BY_CATEGORY_ID = "SubCategory.findByCategoryId";

    @XmlElement
    @Id
    @Column(name = "SUB_CATEGORY_ID")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_UP_SUBCATEGORY")
    @SequenceGenerator(sequenceName = "SQ_UP_SUBCATEGORY", allocationSize = 1, name = "SEQ_UP_SUBCATEGORY")
    private Long id;

    @XmlElement

    @Column(name = "SUB_CATEGORY_NAME", nullable = false)
    private String name;

    @XmlElement
    @Column(name = "SUB_CATEGORY_DESCRIPTION")
    private String description;

    @XmlTransient
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "CATEGORY_ID")
    private Category category;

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

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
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
        SubCategory other = (SubCategory) obj;
        if (id == null) {
            if (other.id != null)
                return false;
        } else if (!id.equals(other.id))
            return false;
        return true;
    }

    @Override
    public Object clone() {
        throw new UnsupportedOperationException();
    }

}
