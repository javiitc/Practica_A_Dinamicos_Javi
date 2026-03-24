package Ej6;

public class Post {

    String nombrePost;
    String autor;
    String foto;

    public Post(String nombrePost, String autor, String foto) {
        this.nombrePost = nombrePost;
        this.autor = autor;
        this.foto = foto;
    }

    @Override
    public String toString() {
        return "{\"nombrePost\":\"" + nombrePost + "\",\"autor\":\"" + autor + "\",\"foto\":\"" + foto + "\"}";
    }
}
