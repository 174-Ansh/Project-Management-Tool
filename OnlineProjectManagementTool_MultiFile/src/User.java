public class User {
    public int id;
    public String name;
    public String email;
    public String role;

    public User(int id, String name, String email, String role) {
        this.id=id; this.name=name; this.email=email; this.role=role;
    }

    @Override
    public String toString(){
        return "[ID:"+id+", Name:"+name+", Email:"+email+", Role:"+role+"]";
    }
}
