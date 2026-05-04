public class trgilim {
    private String name;
    private int id;
    private String address;
    private double weight;
    private double height;
    private String birthday;
    private String email;
    private String profession;
    private String marry;
    private long phonenumber;

    public void setName(String name) {
        this.name = name;

    }

    public void setId(int id) {
        this.id = id;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public void setHeight(double height) {
        this.height = height;
    }

    public void setBirthday(String birthday) {
        this.birthday = birthday;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setProfession(String profession) {
        this.profession = profession;
    }

    public void setMarry(String marry) {
        this.marry = marry;
    }

    public void setPhonenumber(long phonenumber) {
        this.phonenumber = phonenumber;

    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public String getAddress() {
        return address;

    }

    public double getWeight() {
        return weight;
    }

    public double getHeight() {
        return height;
    }

    public String getBirthday() {
        return birthday;
    }

    public String getMarry() {
        return marry;
    }

    public long getPhonenumber() {
        return phonenumber;
    }

    public String getProfession() {
        return profession;
    }

    public String getEmail() {
        return email;
    }

    public trgilim(){
        setName("mohcxtt");
        setAddress("husis");
        setBirthday("20/12/2006");
        setEmail("bchjbc");
        setId(0000);
        setHeight(124);
        setWeight(22);
        setMarry("no");
        setPhonenumber(01234);
        setProfession("uiop");


    }
public String toString(){
        return ("name"+getName()+"id"+getId()+"email"+
                getEmail()+"height"+getHeight()+"whieght"+
                getWeight()+"adress"+getAddress()+"birth"+
                getBirthday()+"mary"+getMarry()+"phone"
                +getPhonenumber()+
                "profession"+getProfession());
}
}