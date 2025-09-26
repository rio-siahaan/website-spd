package com.sonya.spd.service;

import java.util.List;

import com.sonya.spd.dto.PelanggaranDto;
import com.sonya.spd.dto.UserDto;
import com.sonya.spd.entity.User;

public interface UserService {
        void saveUser(UserDto userDto);
        List<PelanggaranDto> getPoin(String nim);

        User findUserByNama(String email);
        UserDto findUserDtoByNim(String nim);

        User findUserByNim(String nim);
        public List<UserDto> getUsers();
        public List<UserDto> getUsersUser();
        int getJmlPoin();
}
