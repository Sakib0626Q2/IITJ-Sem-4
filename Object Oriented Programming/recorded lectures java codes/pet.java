class pet {
    private String name;
    public String getName() {
        return name;
    }
    public void setName(String petname) {
        name = petname;
    }
    public String.speak() {
        return "I am your cuddly little pet";
    }
}

pet myPet = new pet();
system.out.println(myPet.speak());