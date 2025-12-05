package hn.com.tigo.util.jersey.payload;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlRootElement(name = "PageableResponsePayload")
@XmlType(name = "PageableResponsePayload", propOrder = {
        "items",
        "totalCount",
        "totalPages",
        "pageSize",
        "currentPage",
        "hasMore",
        "_links"
})
public class PageableResponsePayload<T> implements InPayload {

    @XmlElement(name = "items")
    private List<T> items;

    @XmlElement(name = "totalCount")
    private Long totalCount;

    @XmlElement(name = "totalPages")
    private Integer totalPages;

    @XmlElement(name = "pageSize")
    private Integer pageSize;

    @XmlElement(name = "currentPage")
    private Integer currentPage;

    @XmlElement(name = "hasMore")
    private Boolean hasMore;

    @XmlElement(name = "_links")
    private Map<String, LinkDto> links = new HashMap<String, LinkDto>();

    public List<T> getItems() {
        return items;
    }

    public void setItems(List<T> items) {
        this.items = items;
    }

    public Long getTotalCount() {
        return totalCount;
    }

    public void setTotalCount(Long totalCount) {
        this.totalCount = totalCount;
    }

    public Integer getTotalPages() {
        return totalPages;
    }

    public void setTotalPages(Integer totalPages) {
        this.totalPages = totalPages;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }

    public Integer getCurrentPage() {
        return currentPage;
    }

    public void setCurrentPage(Integer currentPage) {
        this.currentPage = currentPage;
    }

    public Boolean getHasMore() {
        return hasMore;
    }

    public void setHasMore(Boolean hasMore) {
        this.hasMore = hasMore;
    }

    public Map<String, LinkDto> getLinks() {
        return links;
    }

}
