/*
Abstract class: User.java

Purpose:
- Represents a user in the online shopping system
- Provide common attributes, login/logout, and abstract method: product search
*/

import java.util.HashMap;

public abstract class User {
  private final String userID;
  private String name;
  private String phoneNumber;
  private String address;
  private String password;
  private boolean loggedIn;

  // Constructor
  public User(String userID, String name, String phoneNumber, String address, String password) {
    this.userID = userID;
    this.name = name;
    this.phoneNumber = phoneNumber;
    this.address = address;
    this.password = password;
  }

  // Getters and setters
  public String getUserID() {
    return userID;
  }

  public String getName() {
    return name;
  }

  public String getPhoneNumber() {
    return phoneNumber;
  }

  public String getAddress() {
    return address;
  }

  public void setPhoneNumber(String newPhoneNumber) {
    if (newPhoneNumber.length() != 10) {
      System.out.println("Phone number must be 10 digits long.");
    }
    this.phoneNumber = newPhoneNumber;
  }

  public void setAddress(String newAddress) {
    if (newAddress.length() < 5) {
      System.out.println("Address must be at least 5 characters long.");
    }
    this.address = newAddress;
  }

  public void setName(String newName) {
    if (newName.length() < 2) {
      System.out.println("Name must be at least 2 characters long.");
    }
    this.name = newName;
  }

  public void setUserID(String userID) {
    if (userID.length() < 5) {
      System.out.println("User ID must be at least 5 characters long.");
    }
    this.userID = userID;
  }

  public void setPassword(String password) {
    if (PasswordStrengthTest(password)) {
      this.password = password;
    }
    else {
      System.out.println("Password is not strong enough.");
    }
  }

  public boolean isLoggedIn() {
    return loggedIn;
  }

  // Login/logout-related methods
  public boolean PasswordStrengthTest(String password) {
    if (password.length() < 10) {
      System.out.println("Password must be at least 10 characters long.");
      return false;
    }
    if (password.contains(" ")) {
      System.out.println("Password must not contain spaces.");
      return false;
    }
    if (!password.matches(".*[0-9].*")) {
      System.out.println("Password must contain at least one number.");
      return false;
    }
    if (!password.matches(".*[a-z].*")) {
      System.out.println("Password must contain at least one lowercase letter.");
      return false;
    }
    if (!password.matches(".*[A-Z].*")) {
      System.out.println("Password must contain at least one uppercase letter.");
      return false;
    }
    if (!password.matches(".*[!@#$%^&*()].*")) {
      System.out.println("Password must contain at least one special character.");
      return false;
    }
    return true;
  }

  public boolean login(String userID, String password) {
    if (this.userID.equals(userID) && this.password.equals(password)) {
      loggedIn = true;
    }
    return loggedIn;
  }

  public void logout() {
    if (loggedIn) {
      System.out.println("User " + userID + " logged out.");
      loggedIn = false;
    }
    else {
      System.out.println("User " + userID + " is not logged in.");
    }
  }

  // Abstract method: searchProducts
  public abstract HashMap<String, Product> searchProducts(
      String category,
      double minPrice,
      double maxPrice,
      boolean isAvailable,
      boolean discountAvailable);
}
