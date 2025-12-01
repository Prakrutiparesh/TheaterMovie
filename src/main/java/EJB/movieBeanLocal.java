/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB40/SessionLocal.java to edit this template
 */
package EJB;

import Entity.Movie;
import Entity.Theater;
import jakarta.ejb.Local;
import java.util.Collection;

/**
 *
 * @author PRAKRUTI
 */
@Local
public interface movieBeanLocal {

    public void addMovie(String moviename);

    public void deleteMovie(int id);

    public Collection<Movie> getAllMovies();

    public Collection<Theater> getAllTheater();

    public void addMovieToTheater(int mId, int tId);

    public void deleteMovieToTheater(int mId, int tId);
}
