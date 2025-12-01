/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSF/JSFManagedBean.java to edit this template
 */
package CDI;

import EJB.movieBeanLocal;
import Entity.Movie;
import Entity.Theater;
import jakarta.ejb.EJB;
import jakarta.inject.Named;
import jakarta.enterprise.context.SessionScoped;
import java.io.Serializable;
import java.util.Collection;

/**
 *
 * @author PRAKRUTI
 */
@Named(value = "homeBean")
@SessionScoped
public class HomeBean implements Serializable {

    @EJB
    movieBeanLocal mbl;

    //Movie Operation
    private Collection<Movie> movies; //store movie 
    private String mName; //user inputed movie name  variable
    private String mMovie;

    //Movie opeation
    private Collection<Theater> theaters;
    private int mId;//for id add,delete purpose
    private int tId; // for id add,delete purpose

    public String addMovie() {
        mbl.addMovie(mName);
        return "AllMovie.jsf";
    }

    public void deleteMovie(int mId) {
        mbl.deleteMovie(mId);
        getMovies();
    }

    public String addMovieToTheater() {
        mbl.addMovieToTheater(mId, tId);
        return "index.jsf";
    }

    public void deletMovieFromTheater(int mId, int tId) {
        mbl.deleteMovieToTheater(mId, tId);
        movies = getMovies();
    }

    public Collection<Movie> getMovies() {
        movies = mbl.getAllMovies();
        return movies;
    }

    public void setMovies(Collection<Movie> movies) {
        this.movies = movies;
    }

    public String getmName() {
        return mName;
    }

    public void setmName(String mName) {
        this.mName = mName;
    }

    public String getmMovie() {
        return mMovie;
    }

    public void setmMovie(String mMovie) {
        this.mMovie = mMovie;
    }

    public Collection<Theater> getTheaters() {
        theaters = mbl.getAllTheater();
        return theaters;
    }

    public void setTheaters(Collection<Theater> theaters) {
        this.theaters = theaters;
    }

    public int getmId() {
        return mId;
    }

    public void setmId(int mId) {
        this.mId = mId;
    }

    public int gettId() {
        return tId;
    }

    public void settId(int tId) {
        this.tId = tId;
    }

    public HomeBean() {
    }

}
