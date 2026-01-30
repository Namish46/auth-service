package com.webtrak.auth.repository;

import com.webtrak.auth.entity.Role;
import com.webtrak.auth.enums.RoleType;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByName(RoleType name);
}
