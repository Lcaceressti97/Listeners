package hn.com.tigo.util.jersey.payload;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "_link", propOrder = {
        "href",
        "rel",
        "title",
        "type"
})
public class LinkDto {

    public static final String NEXT = "next";
    public static final String PREVIOUS = "previous";
    public static final String FIRST = "first";
    public static final String LAST = "last";
    public static final String SELF = "self";

    @XmlElement(name = "_rel")
    private String rel;

    @XmlElement(name = "_href")
    private String href;

    @XmlElement(name = "_title")
    private String title;

    @XmlElement(name = "_type")
    private String type;

    public LinkDto(String rel, String href) {
        this(rel, href, null, null);
    }

    public LinkDto(String rel, String href, String title, String type) {
        super();
        this.rel = rel;
        this.href = href;
        this.title = title;
        this.type = type;
    }

    public String getRel() {
        return rel;
    }

    public void setRel(String rel) {
        this.rel = rel;
    }

    public String getHref() {
        return href;
    }

    public void setHref(String href) {
        this.href = href;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

}
