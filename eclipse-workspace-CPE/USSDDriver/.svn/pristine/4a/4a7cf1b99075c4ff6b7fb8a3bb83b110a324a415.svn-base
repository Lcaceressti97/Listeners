package hn.com.tigo.josm.orchestrator.adapter.ussd.utils;

import java.util.ArrayList;

public class UserMenu
{
  private ArrayList<UserMenuItem> menuItems;
  private String title = null;
  
  public UserMenu()
  {
    this.menuItems = new ArrayList();
  }
  
  public UserMenuItem get(int index)
  {
    if ((index < 0) || (index >= this.menuItems.size())) {
      return null;
    }
    return (UserMenuItem)this.menuItems.get(index);
  }
  
  public void add(String value, String ordinal, String text)
  {
    this.menuItems.add(new UserMenuItem(value, ordinal, text));
  }
  
  public void add(UserMenuItem item)
  {
    this.menuItems.add(item);
  }
  
  public ArrayList<UserMenuItem> MenuItems()
  {
    return this.menuItems;
  }
  
  public int size()
  {
    return this.menuItems.size();
  }
  
  public String getTitle()
  {
    return this.title;
  }
  
  public void setTitle(String title)
  {
    this.title = title;
  }
  
  public String toXML()
  {
    String menu = "<menu %1>";
    if (getTitle() != null) {
      menu = menu.replace("%1", "title=\"" + getTitle() + "\"");
    } else {
      menu = menu.replace("%1", "");
    }
    for (UserMenuItem item : this.menuItems) {
      menu = menu + item.toXML();
    }
    menu = menu + "</menu>";
    
    return menu;
  }
}
