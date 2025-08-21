package com.myfirstwebapp.myimdb.Repository;

import com.myfirstwebapp.myimdb.model.MyMoviesDetails;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MovieRepository extends JpaRepository<MyMoviesDetails, Long> {
}
