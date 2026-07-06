package com.example.user_service.service;


import com.example.user_service.model.User;
import com.example.user_service.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepository;

//    Get or Automatically Initialize user profile by email
    public User getProfileByEmail(String email){
        return userRepository.findByEmail(email)
                .orElseGet(()->{
//            If User logged in but profile row doesn't exist yet , initialize it
                    User newProfile = new User();
                    newProfile.setEmail(email);
                    newProfile.setFirstName("New");
                    newProfile.setLastName("User");

                    return userRepository.save(newProfile);
                });
    }

//    Update the User Profile
    public User updateUserProfile(String email , User updateDetails){
        User existingUser = userRepository.findByEmail(email)
                .orElseThrow(()-> new RuntimeException("The User Does Not Exist with this Email : "+email));


        existingUser.setFirstName(updateDetails.getFirstName());
        existingUser.setLastName(updateDetails.getLastName());
        existingUser.setPhoneNumber(updateDetails.getPhoneNumber());
        existingUser.setProfilePicUrl(updateDetails.getProfilePicUrl());

        return userRepository.save(existingUser);

    }
}
