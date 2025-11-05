package com.kainmvc.second_hand_be.initializer;

import com.kainmvc.second_hand_be.entity.Role;
import com.kainmvc.second_hand_be.repository.IRoleRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;


@Component
public class DataInitializer implements CommandLineRunner {
    private final IRoleRepository roleRepository;

    public DataInitializer(IRoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if(roleRepository.findByRoleName("ROLE_USER").isEmpty()){
            roleRepository.save(new Role(null, "ROLE_USER"));
        }
        if(roleRepository.findByRoleName("ROLE_ADMIN").isEmpty()){
            roleRepository.save(new Role(null,"ROLE_ADMIN"));
        }
        if(roleRepository.findByRoleName("ROLE_SELLER").isEmpty()){
            roleRepository.save(new Role(null,"ROLE_SELLER"));
        }
    }
}
