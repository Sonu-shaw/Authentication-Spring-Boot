package com.example.authenticationPrac.schedulers;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.example.authenticationPrac.entity.User;
import com.example.authenticationPrac.repository.IUserRepository;

//@org.springframework.stereotype.Component
@Component
public class UserUnlockScheduler {
  
  @Autowired
  private IUserRepository userRepository;
  
  @Scheduled(fixedDelay = 30000)
  public void unlockUsers() {
    List<User> lockedUsers = userRepository.findByAccountLockedAtIsNotNullAndAccountLockedAtBefore(new Date());
    lockedUsers.forEach(user -> {
    	user.setAccountLocked(false);
    	user.setCheckLogin(0);
      user.setAccountLockedAt(null);
      userRepository.save(user);
    });
  }
}
