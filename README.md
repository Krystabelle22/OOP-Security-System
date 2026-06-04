# OOP-Security-System
package model;

public class User {
    
    //Attributes of the User
    
    private final int id;
    private String username;
    private String role;
    private String password;
    
    //Constructor
    public User(int id, String username,String role, String password){
        this.id= id;
        this.username= username;
        this.role= role;
        this.password= password;
        
}
    //Getters
    public int getid(){
    return id;
    }
    
    public String getUsername(){
        return username;
    }
    
    public String getRole(){
        return role;
    }
    
    public String getPassword(){
        return password;
    }
    
    //Setters
    public void setUsername(String username){
        this.username= username;
    }
    
    public void setPassword(String password){
        this.password= password;
    }
    
public void setRole(String role){
        this.role= role;
}
}
