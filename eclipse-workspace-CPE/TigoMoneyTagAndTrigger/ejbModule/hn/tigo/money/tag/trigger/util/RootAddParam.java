package hn.tigo.money.tag.trigger.util;

import hn.com.tigo.api.schemas.josm.commons.v1.ArrayOfParameterType;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlRootElement
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType
public class RootAddParam {

    @XmlElement
    protected ArrayOfParameterType array;

    public ArrayOfParameterType getArray() {
        return array;
    }

    public void setArray(ArrayOfParameterType array) {
        this.array = array;
    }

}
