package com.smartirrigation.admin.repository;

import com.smartirrigation.admin.entity.User;
import com.smartirrigation.admin.repository.projection.LabelCountProjection;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Extends the plain Spring Data marker interface (not JpaRepository), so only
 * the methods declared below exist — no deleteAll(), delete(), etc. leak in.
 * Exposes exactly what the admin module needs: list/view users, persist the
 * enable/disable toggle, and read the users-per-month statistic. There is no
 * delete method — user deletion is not an admin feature.
 */
public interface UserRepository extends Repository<User, UUID> {

    List<User> findAll();

    Optional<User> findById(UUID id);

    User save(User user);

    long count();

    long countByActiveTrue();

    @Query(value = """
            SELECT to_char(date_trunc('month', created_at), 'YYYY-MM') AS label, COUNT(*) AS count
            FROM users
            GROUP BY 1
            ORDER BY 1
            """, nativeQuery = true)
    List<LabelCountProjection> countUsersPerMonth();

}
