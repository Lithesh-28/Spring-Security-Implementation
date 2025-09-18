package com.litheshShetty.springSecurityDemo.repo;

import com.litheshShetty.springSecurityDemo.entity.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface userRepo extends JpaRepository<Users,Integer>{

    Users findByUserName(String userName);
}
