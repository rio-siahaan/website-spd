package com.sonya.spd.service;

import com.sonya.spd.dto.PelanggaranDto;
import com.sonya.spd.util.TbConstants;
import com.sonya.spd.entity.Role;
import com.sonya.spd.entity.User;
import com.sonya.spd.dto.UserDto;
import com.sonya.spd.repository.RoleRepository;
import com.sonya.spd.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.security.crypto.password.PasswordEncoder;

import static com.sonya.spd.mapper.UserMapper.mapToUserDto;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private PelanggaranService pelanggaranService;

    @Override
    public void saveUser(UserDto userDto) {
        Role role = roleRepository.findByName(TbConstants.Roles.USER);

        if (role == null)
            role = roleRepository.save(new Role(TbConstants.Roles.USER));

        User user;
        user = new User(
                userDto.getNama(),
                userDto.getNim(),
                passwordEncoder.encode(userDto.getPassword()) ,
                Arrays.asList(role)
        );
        userRepository.save(user);

    }

    public List<PelanggaranDto> getPoin(String nim){
        List<PelanggaranDto> poin = new ArrayList<PelanggaranDto>();
        List<PelanggaranDto> pelanggaranDtos = pelanggaranService.getPelanggarans();
        for (PelanggaranDto pelanggaranDto : pelanggaranDtos){
            if (pelanggaranDto.getNim().equals(nim)){
                poin.add(pelanggaranDto);
            }
        }
        return poin;
    }


    @Override
    public List<UserDto> getUsers() {
        List<User> users = userRepository.findAll();
        List<UserDto> userDtos = users.stream()
                .map((user) -> (mapToUserDto(user)))
                .collect(Collectors.toList());
        return userDtos;
    }

    @Override
    public List<UserDto> getUsersUser() {
        List<User> users = userRepository.findAll()
                .stream()
                .filter(user -> user.getRoles().stream()
                        .anyMatch(role -> role.getName().equals(TbConstants.Roles.USER)))
                .collect(Collectors.toList());
        List<UserDto> userDtos = users.stream()
                .map((user) -> (mapToUserDto(user)))
                .collect(Collectors.toList());
        return userDtos;
    }

    @Override
    public int getJmlPoin() {
        return getUsersUser().size();
    }

    @Override
    public User findUserByNim(String nim) {
        return userRepository.findByNim(nim);
    }
    @Override
    public UserDto findUserDtoByNim(String nim) {
        return mapToUserDto(userRepository.findByNim(nim)) ;
    }

    @Override
    public User findUserByNama(String nama) {
        return userRepository.findByNama(nama);
    }
}
