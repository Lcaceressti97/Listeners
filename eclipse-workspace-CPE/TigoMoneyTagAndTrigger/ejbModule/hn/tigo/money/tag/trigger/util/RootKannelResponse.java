package hn.tigo.money.tag.trigger.util;

import hn.com.tigo.josm.adapter.requesttype.v1.TaskResponseType;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlRootElement
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType
public class RootKannelResponse {

    protected TaskResponseType res;

    public TaskResponseType getRes() {
        return res;
    }

    public void setRes(TaskResponseType res) {
        this.res = res;
    }
}
