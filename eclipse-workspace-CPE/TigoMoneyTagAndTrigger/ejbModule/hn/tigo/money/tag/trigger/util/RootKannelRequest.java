package hn.tigo.money.tag.trigger.util;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

import hn.com.tigo.josm.adapter.requesttype.v1.TaskRequestType;

@XmlRootElement
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType
public class RootKannelRequest {

    @XmlElement
    protected TaskRequestType req;

    public TaskRequestType getReq() {
        return req;
    }

    public void setReq(TaskRequestType req) {
        this.req = req;
    }
}
