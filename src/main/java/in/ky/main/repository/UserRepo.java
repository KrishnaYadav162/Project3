package in.ky.main.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import in.ky.main.entity.UserEntity;

public interface UserRepo extends JpaRepository<UserEntity,Integer>{
	
	Optional<UserEntity> findByUsername(String username);

}