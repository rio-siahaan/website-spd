package com.sonya.spd.repository;

import com.sonya.spd.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    User findByNim(String nim);

    User findByNama(String email);
}
