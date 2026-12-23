package carrentalpackage.Carrental.Entity;

import jakarta.persistence.*;

@Entity
@Table(name="Carrental table")
public class CarrentalEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int carrentalid;
    private String carname;
    @Column(name = "car rental price")
    private double carrentalprime;
    private String distance;
    private String location;
    private String seatsize;
    private String consumername;
    private long phoneno;
    private String acornonac;
    private String perssonalid;

    public CarrentalEntity() {
    }

    public CarrentalEntity(String carname, double carrentalprime, String distance, String location, String seatsize, String consumername, long phoneno, String acornonac, String perssonalid) {
        this.carname = carname;
        this.carrentalprime = carrentalprime;
        this.distance = distance;
        this.location = location;
        this.seatsize = seatsize;
        this.consumername = consumername;
        this.phoneno = phoneno;
        this.acornonac = acornonac;
        this.perssonalid = perssonalid;
    }

    public int getCarrentalid() {
        return carrentalid;
    }

    public void setCarrentalid(int carrentalid) {
        this.carrentalid = carrentalid;
    }

    public String getCarname() {
        return carname;
    }

    public void setCarname(String carname) {
        this.carname = carname;
    }

    public double getCarrentalprime() {
        return carrentalprime;
    }

    public void setCarrentalprime(double carrentalprime) {
        this.carrentalprime = carrentalprime;
    }

    public String getDistance() {
        return distance;
    }

    public void setDistance(String distance) {
        this.distance = distance;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getSeatsize() {
        return seatsize;
    }

    public void setSeatsize(String seatsize) {
        this.seatsize = seatsize;
    }

    public String getConsumername() {
        return consumername;
    }

    public void setConsumername(String consumername) {
        this.consumername = consumername;
    }

    public long getPhoneno() {
        return phoneno;
    }

    public void setPhoneno(long phoneno) {
        this.phoneno = phoneno;
    }

    public String getAcornonac() {
        return acornonac;
    }

    public void setAcornonac(String acornonac) {
        this.acornonac = acornonac;
    }

    public String getPerssonalid() {
        return perssonalid;
    }

    public void setPerssonalid(String perssonalid) {
        this.perssonalid = perssonalid;
    }
}