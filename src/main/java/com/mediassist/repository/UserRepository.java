
package com.mediassist.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.mediassist.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

    boolean existsByEmail(String email);

}
