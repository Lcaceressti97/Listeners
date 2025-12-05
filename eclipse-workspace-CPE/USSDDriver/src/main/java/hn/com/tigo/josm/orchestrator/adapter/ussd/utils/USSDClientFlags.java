package hn.com.tigo.josm.orchestrator.adapter.ussd.utils;

public enum USSDClientFlags
{
  SendMessage("SEND_MESSAGE"),  ShowNotification("SHOW_NOTIFICATION"),  ShowMenu("SHOW_MENU"),  BadRequest("BAD_REQUEST"),  UNKNOWN("UNKNOWN");
  
  private String value;
  
  private USSDClientFlags(String value)
  {
    this.value = value;
  }
  
  public String value()
  {
    return this.value;
  }
}
