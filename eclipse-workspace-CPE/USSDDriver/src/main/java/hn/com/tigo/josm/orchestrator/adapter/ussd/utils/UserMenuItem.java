package hn.com.tigo.josm.orchestrator.adapter.ussd.utils;

public class UserMenuItem
{
  private String value;
  private String ordinal;
  private String text;
  
  public UserMenuItem(String value, String ordinal, String text)
  {
    setValue(value);
    setOrdinal(ordinal);
    setText(text);
  }
  
  public String getValue()
  {
    return this.value;
  }
  
  private void setValue(String value)
  {
    this.value = value;
  }
  
  public String getOrdinal()
  {
    return this.ordinal;
  }
  
  private void setOrdinal(String ordinal)
  {
    this.ordinal = ordinal;
  }
  
  public String getText()
  {
    return this.text;
  }
  
  private void setText(String text)
  {
    this.text = text;
  }
  
  public String toXML()
  {
    return "<menuitem value=\"" + getValue() + "\" ordinal=\"" + getOrdinal() + "\">" + getText() + "</menuitem>";
  }
}
