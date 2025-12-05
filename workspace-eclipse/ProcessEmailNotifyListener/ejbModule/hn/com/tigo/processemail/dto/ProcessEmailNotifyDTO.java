
package hn.com.tigo.processemail.dto;

import java.sql.Clob;
import java.util.Date;

/**
 *
 * @author Maria Fernanda
 */
public class ProcessEmailNotifyDTO extends DTO{
		private String uuid;
        private Date created;
        private String email;
        private Clob base64 ; 
        private int status;
        private String id;
        private String cycle;
        private int type_;
        private int typeInvoice;

        public String getCycle() {
            return cycle;
        }

        public void setCycle(String cycle) {
            this.cycle = cycle;
        }

	    public String getId() {
	        return id;
	    }
	
	    public void setId(String id) {
	        this.id = id;
	    }
	        
	    public Date getCreated() {
	        return created;
	    }
	
	    public void setCreated(Date created) {
	        this.created = created;
	    }
	
	    public String getEmail() {
	        return email;
	    }
	
	    public void setEmail(String email) {
	        this.email = email;
	    }
	
	    public Clob getBase64() {
	        return base64;
	    }
	
	    public void setBase64(Clob base64) {
	        this.base64 = base64;
	    }
	
	    public int getStatus() {
	        return status;
	    }
	
	    public void setStatus(int status) {
	        this.status = status;
	    }

		public String getUuid() {
			return uuid;
		}

		public void setUuid(String uuid) {
			this.uuid = uuid;
		}

		public int getType_() {
			return type_;
		}

		public void setType_(int type_) {
			this.type_ = type_;
		}

		public int getTypeInvoice() {
			return typeInvoice;
		}

		public void setTypeInvoice(int typeInvoice) {
			this.typeInvoice = typeInvoice;
		}
}
