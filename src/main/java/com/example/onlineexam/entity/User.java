package com.example.onlineexam.entity;

import jakarta.persistence.*;


@Entity
@Table(name = "users")
//@Getter @Setter @NoArgsConstructor @AllArgsConstructor s
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String username;

    @Column(nullable = false)
    private String passwordHash; // store BCrypt hash

    private String fullName;
    private String email;
    private String contact;

    private boolean enabled = true;
    
    public User() {}
    
    

	public User(Long id, String username, String passwordHash, String fullName, String email, String contact,
			boolean enabled) {
		super();
		this.id = id;
		this.username = username;
		this.passwordHash = passwordHash;
		this.fullName = fullName;
		this.email = email;
		this.contact = contact;
		this.enabled = enabled;
	}



	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPasswordHash() {
		return passwordHash;
	}

	public void setPasswordHash(String passwordHash) {
		this.passwordHash = passwordHash;
	}

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getContact() {
		return contact;
	}

	public void setContact(String contact) {
		this.contact = contact;
	}

	public boolean isEnabled() {
		return enabled;
	}

	public void setEnabled(boolean enabled) {
		this.enabled = enabled;
	};
    
	public static class Builder {
        private String username;
        private String passwordHash;
        private String fullName;
        private String email;
        private boolean enabled;

        public Builder username(String username) { this.username = username; return this; }
        public Builder passwordHash(String passwordHash) { this.passwordHash = passwordHash; return this; }
        public Builder fullName(String fullName) { this.fullName = fullName; return this; }
        public Builder email(String email) { this.email = email; return this; }
        public Builder enabled(boolean enabled) { this.enabled = enabled; return this; }

        public User build() {
            User user = new User();
            user.username = this.username;
            user.passwordHash = this.passwordHash;
            user.fullName = this.fullName;
            user.email = this.email;
            user.enabled = this.enabled;
            return user;
        }
    }

    public static Builder builder() {
        return new Builder();
    }
	
	
}

