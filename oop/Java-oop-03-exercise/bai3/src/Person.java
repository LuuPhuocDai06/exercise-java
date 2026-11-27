public abstract class Person {
    private final String id;
    private String name;

    protected Person(String id, String name){
        if (id == null) throw new NullPointerException("id không đc rỗng.");
        if (name == null) throw new NullPointerException("Name không đc rỗng");
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public abstract String getRole();

}
