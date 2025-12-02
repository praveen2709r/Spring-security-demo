package com.application.Security.Sample_Security_Implementation.Repository;

import com.application.Security.Sample_Security_Implementation.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {
    User findByUserName(String userName);
}
