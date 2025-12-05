package hn.com.tigo.ocep.entity;

public class ConfigQueue {
    
    private String url;
    private String cf;
    private String dq;
    private String schedule;
    private String priority;
    
    public ConfigQueue(String url, String cf, String dq) {
        this.setUrl(url);
        this.cf = cf;
        this.dq = dq;
    }

    public String getCf() {
        return cf;
    }

    public void setCf(String cf) {
        this.cf = cf;
    }

    public String getDq() {
        return dq;
    }

    public void setDq(String dq) {
        this.dq = dq;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getSchedule() {
        return schedule;
    }

    public void setSchedule(String schedule) {
        this.schedule = schedule;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }
}
