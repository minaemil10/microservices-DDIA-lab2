// indicates that this class is a database
// @ -> annotation tells it not to treat it like normal code
package com.example.ratingsservice.models;
import javax.persistence.*;
import com.example.ratingsservice.models.RatingClass;

@Entity
// indicates it's a table with its name
@Table(name = "ratings")
public class RatingClass {

    // primary key
    @Id
    // auto increment
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    // adds a column in database with name user_id
    @Column(name = "user_id")
    // the variable we use in java
    private String userId;

    @Column(name = "movie_id")
    private String movieId;

    @Column(name = "rating")
    private int rating;


    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getMovieId() { return movieId; }
    public void setMovieId(String movieId) { this.movieId = movieId; }

    public int getRating() { return rating; }
    public void setRating(int rating) { this.rating = rating; }
}

//connects to Mysql on the machine port 3306 to the database movie_ratings
// spring.datasource.url=jdbc:mysql://localhost:3306/movie_ratings 
//authentification for my sql 
// spring.datasource.username=root 
// spring.datasource.password=YOUR_PASSWORD 
//makes the hibernation to sql code possible 
// spring.jpa.hibernate.ddl-auto=update 