package com.example.flight.service.impl;

import com.example.flight.model.Role;
import com.example.flight.repository.RoleRepository;
import com.example.flight.service.RoleService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class RoleServiceImpl implements RoleService {

    private final RoleRepository roleRepository;

    public RoleServiceImpl(RoleRepository roleRepository) {
        this.roleRepository = roleRepository;
    }

    @Override
    public List<Role> findAll() { return roleRepository.findAll(); }

    @Override
    public Optional<Role> findById(Long id) { return roleRepository.findById(id); }

    @Override
    public Optional<Role> findByName(String name) { return roleRepository.findByName(name); }

    @Override
    public Role save(Role role) { return roleRepository.save(role); }

    @Override
    public void deleteById(Long id) { roleRepository.deleteById(id); }
}
