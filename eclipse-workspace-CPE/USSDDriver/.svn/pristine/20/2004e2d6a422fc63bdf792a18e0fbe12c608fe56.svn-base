package hn.com.tigo.josm.orchestrator.adapter.ussd.utils;

public class XMLWriter
{
  private String userResponse = null;
  private static String USER_ACKNOWLEDGE = "OK";
  private String responseFlag;
  private UserMenu userMenu = null;
  private String msisdn;
  private String message;
  private String shortcode;
  private String clientFlag;
  private static String XML_TEMPLATE = "<ussdresponse version=\"1\"><acknowledge>" + USER_ACKNOWLEDGE + "</acknowledge><responseflag>%1</responseflag>%2%3</ussdresponse>";
  private static String XML_PUSHTEMPLATE = "<ussdpushrequest>\n           <msisdn>%1</msisdn>\n           <message>%2</message>\n           <shortcode>%3</shortcode>\n           <flag>%4</flag>\n           %5\n       </ussdpushrequest>";
  private static String USERRESPONSE_TEMPLATE = "<userresponse>%1</userresponse>";
  
  public String generate_PUSHRequestXML()
  {
    String request = XML_PUSHTEMPLATE;
    request = request.replace("%1", this.msisdn);
    request = request.replace("%2", this.message);
    request = request.replace("%3", this.shortcode);
    request = request.replace("%4", this.clientFlag);    
    request = request.replace("%5", this.userMenu.toXML());    
    return request;
  }
  
  public void setUserResponse(String value)
  {
    this.userResponse = value;
  }
  
  public void setMSISDN(String value)
  {
    this.msisdn = value;
  }
  
  public void setMessage(String value)
  {
    this.message = value;
  }
  
  public void setShortCode(String value)
  {
    this.shortcode = value;
  }
  
  public void setClientFlag(USSDClientFlags flag)
  {
    this.clientFlag = flag.value();
  }
  
  public void setUserMenu(UserMenu menu)
  {
    this.userMenu = menu;
  }
}
