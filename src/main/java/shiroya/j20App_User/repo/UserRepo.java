package shiroya.j20App_User.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import shiroya.j20App_User.entities.UserEntity;

@Repository
public interface UserRepo extends JpaRepository<UserEntity, Long>
{

    @Query("SELECT u FROM UserEntity u WHERE u.userId = :userId")
    UserEntity findUserByUserId(@Param("userId") String userId);

    UserEntity getByUserId(String userId);

    boolean existsByPhoneNumber(String phoneNumber);
}
