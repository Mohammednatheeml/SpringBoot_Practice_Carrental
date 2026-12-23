package carrentalpackage.Carrental.Entity;


import jakarta.persistence.*;

@Entity //Table Creation
@Table(name ="Admin Table")
public class AdminEntity {

    @Id //Primary Key
    @GeneratedValue(strategy = GenerationType.IDENTITY) //IDENTITY => AutoIncrement Colomn Feauture
    private int serialno;
    @Column(unique = true,name = "admin id_info")
    private String adminid;
    @Column(name = "admin role")
    private String role;
    @Column(nullable = false,name = "password")
    private String password;

    public AdminEntity() {
    }

    public AdminEntity(int serialno, String adminid, String role, String password) {
        this.serialno = serialno;
        this.adminid = adminid;
        this.role = role;
        this.password = password;
    }
    public AdminEntity( String adminid, String role, String password) {
        this.serialno = serialno;
        this.adminid = adminid;
        this.role = role;
        this.password = password;
    }

    public int getSerialno() {
        return serialno;
    }

    public void setSerialno(int serialno) {
        this.serialno = serialno;
    }

    public String getAdminid() {
        return adminid;
    }

    public void setAdminid(String adminid) {
        this.adminid = adminid;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
