
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB40/StatelessEjbClass.java to edit this template
 */
package EJB;

import Entity.Movie;
import Entity.Theater;
import jakarta.ejb.Stateless;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.Collection;

/**
 *
 * @author PRAKRUTI
 */
@Stateless
public class movieBean implements movieBeanLocal {

    @PersistenceContext(unitName = "MYJPA")
    EntityManager em;

    @Override
    public void addMovie(String moviename) {
        Movie m = new Movie();
        m.setMoviename(moviename);
        em.persist(m);
    }

    @Override
    public void deleteMovie(int id) {
        Movie m = em.find(Movie.class, id);
        em.remove(m);
    }

    @Override
    public Collection<Movie> getAllMovies() {
        return em.createNamedQuery("Movie.findAll").getResultList();
    }

    @Override
    public Collection<Theater> getAllTheater() {
        return em.createNamedQuery("Theater.findAll").getResultList();
    }

    @Override
    public void addMovieToTheater(int mId, int tId) {
        Movie m = em.find(Movie.class, mId);
        Theater t = em.find(Theater.class, tId);
        if (!t.getMovie().contains(m)) {
            Collection<Movie> movies = t.getMovie();
            movies.add(m);
            t.setMovie(movies);
            Collection<Theater> theaters = m.getTheaterCollection();
            theaters.add(t);
            m.setTheaterCollection(theaters);
            em.merge(m);
            em.flush();
        }
    }

    @Override
    public void deleteMovieToTheater(int mId, int tId) {
        Movie m = em.find(Movie.class, mId);
        Theater t = em.find(Theater.class, tId);
        if (t.getMovie().contains(m)) {
            Collection<Movie> movies = t.getMovie();
            movies.remove(m);
            t.setMovie(movies);
            Collection<Theater> theaters = m.getTheaterCollection();
            theaters.remove(t);
            m.setTheaterCollection(theaters);
            em.merge(m);
            em.flush();
        }
    }

}
