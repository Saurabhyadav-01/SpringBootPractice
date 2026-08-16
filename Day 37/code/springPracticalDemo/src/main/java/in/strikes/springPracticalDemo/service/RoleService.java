package in.saurabh_yadav.springPracticalDemo.service;

import in.saurabh_yadav.springPracticalDemo.entity.Role;
import in.saurabh_yadav.springPracticalDemo.repository.RoleRepository;
import lombok.Setter;
import org.springframework.stereotype.Service;

@Service
public class RoleService {

    private RoleRepository roleRepository;

    public RoleService(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    public void addRole(Role role) {
        roleRepository.save(role);
    }
}
