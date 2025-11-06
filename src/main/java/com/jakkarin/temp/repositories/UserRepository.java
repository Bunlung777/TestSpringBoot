    package com.jakkarin.temp.repositories;

    import org.springframework.data.jpa.repository.JpaRepository;
    import org.springframework.stereotype.Repository;

    import com.jakkarin.temp.models.UserModel;

    @Repository
    public interface UserRepository extends JpaRepository<UserModel, String> {


    }
