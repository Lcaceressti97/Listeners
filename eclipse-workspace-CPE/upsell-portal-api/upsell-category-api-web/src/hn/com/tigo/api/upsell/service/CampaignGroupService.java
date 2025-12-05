package hn.com.tigo.api.upsell.service;

import javax.inject.Named;

import hn.com.tigo.api.upsell.model.CampaignGroup;
import hn.com.tigo.util.jpa.AbstractDAOService;

@Named
public class CampaignGroupService extends AbstractDAOService<CampaignGroup, Long> {

    private static final long serialVersionUID = 8723724484785558013L;

    public CampaignGroupService() {
        super(CampaignGroup.class);
    }

}
