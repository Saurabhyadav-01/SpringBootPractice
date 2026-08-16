package in.saurabh_yadav.oauthDemo.repository;

import in.saurabh_yadav.oauthDemo.entity.User;
import org.springframework.boot.webmvc.autoconfigure.WebMvcProperties;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByProviderAndProviderSubject(String provider,
                                                    String providerSubject);
}
