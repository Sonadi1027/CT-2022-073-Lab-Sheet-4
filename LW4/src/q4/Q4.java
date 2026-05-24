package q4;

import static jdk.nio.zipfs.ZipFileAttributeView.AttrID.owner;

public class Q4 {
    private String ownerName;
    private String phoneNo;

    public void Owner() {
        ownerName = "Unknown";
        phoneNo = "Unknown";
    }

    public void Owner(String name, String phone) {
        ownerName = name;
        phoneNo = phone;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getPhoneNo() {
        return phoneNo;
    }

    public void setOwnerName(String name) {
        ownerName = name;
    }

    public void setPhoneNo(String phone) {
        phoneNo = phone;
    }
}

class Bicycle {

    private Owner owner;

    public Bicycle() {
        owner = new Owner();
    }

    public Bicycle(Owner o) {
        owner = o;
    }

    public Owner getOwner() {
        return owner;
    }

    public void setOwner(Owner o) {
        owner = o;
    }
}

public class QUE4 {

    public static <Owner> void main(String[] args) {

        Owner o1 = new Owner("Kamal", "0712345678");

        Bicycle b1 = new Bicycle(owner);

        System.out.println("Owner Name: "
                + b1.getOwner().getOwnerName());

        System.out.println("Phone Number: "
                + b1.getOwner().getPhoneNo());
    }
}
}
