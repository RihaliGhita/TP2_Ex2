package ex2.model;
import java.io.Serializable;
public class ContactBean implements Serializable{
	
	    private String nom;
	    private String email;
	    private String message;

	    // Constructeur vide (OBLIGATOIRE pour un JavaBean)
	    public ContactBean() {
	    }
	 // Getters et Setters
	    public String getNom() {
	        return nom;
	    }

	    public void setNom(String nom) {
	        this.nom = nom;
	    }

	    public String getEmail() {
	        return email;
	    }
	    public void setEmail(String email) {
	        this.email = email;
	    }

	    public String getMessage() {
	        return message;
	    }

	    public void setMessage(String message) {
	        this.message = message;
	    }

}
