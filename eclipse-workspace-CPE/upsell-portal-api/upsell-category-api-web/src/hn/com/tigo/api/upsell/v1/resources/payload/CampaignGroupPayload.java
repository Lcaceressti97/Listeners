package hn.com.tigo.api.upsell.v1.resources.payload;

import com.googlecode.jmapper.annotations.JMap;

public class CampaignGroupPayload {

    @JMap
    private Long id;

    @JMap
    private String name;

    @JMap
    private String description;

    private SubcategoryPayload subCategory;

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

    public SubcategoryPayload getSubCategory() {
        return subCategory;
    }

    public void setSubCategory(SubcategoryPayload subCategory) {
        this.subCategory = subCategory;
    }

}
