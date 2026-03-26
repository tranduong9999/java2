import java.time.LocalDate;
import java.util.List;

public class UserService {

    public User updateProfile(User existingUser, UserProfile newProfile, List<User> allUsers) {
        if (newProfile.getBirthDate().isAfter(LocalDate.now())) {
            return null;
        }

        if (allUsers != null) {
            boolean emailExists = allUsers.stream()
                .anyMatch(u -> u.getId() != existingUser.getId() && 
                          u.getProfile().getEmail().equalsIgnoreCase(newProfile.getEmail()));
            
            if (emailExists) {
                return null;
            }
        }

        existingUser.setProfile(newProfile);
        return existingUser;
    }
}