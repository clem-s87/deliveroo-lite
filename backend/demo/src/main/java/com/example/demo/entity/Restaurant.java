private String name;
private String address;
private String type;
private double rating;

public Restaurant(String name, String address, String type, double rating) {
    this.name = name;
    this.address = address;
    this.type = type;
    this.rating = rating;
}

public String getName(){
    return name;
}

public String getAddress(){
    return address;
}

public String getType(){
    return type;
}

public double getRating(){
    return rating;
}