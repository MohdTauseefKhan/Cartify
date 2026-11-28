package in.mtk.cartify.service;

import in.mtk.cartify.entity.Role;
import in.mtk.cartify.repository.RoleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RoleService {
    private final RoleRepository roleRepository;

    public Role getRoleById(Long id){
        return roleRepository.findById(id).orElseThrow();
    }
}
