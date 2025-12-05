package hn.com.tigo.api.upsell.service;

import java.util.List;

import javax.inject.Named;

import hn.com.tigo.api.upsell.model.SubCategory;
import hn.com.tigo.util.jpa.AbstractDAOService;
import hn.com.tigo.util.jpa.model.Status;

@Named
public class SubcategoryService extends AbstractDAOService<SubCategory, Long> {

    private static final long serialVersionUID = -1629768937675214742L;

    public SubcategoryService() {
        super(SubCategory.class);
    }

    @SuppressWarnings("unchecked")
    public List<SubCategory> findByCategory(Long categoryId) {
        return em
                .createNamedQuery(SubCategory.FIND_BY_CATEGORY_ID)
                .setParameter("CATEGORY_ID", categoryId)
                .setParameter("STATUS", Status.ACTIVO)
                .getResultList();
    }

}
