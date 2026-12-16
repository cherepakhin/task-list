package com.wimdeblauwe.examples.laravelintermediatetasklist;

import com.wimdeblauwe.examples.laravelintermediatetasklist.user.UserService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Profile("seed-db")
@Component
public class SeedDatabaseCommandRunner implements CommandLineRunner {
    private final UserService userService;
    private final String seedUserName;
    private final String seedUserEmail;
    private final String seedUserPassword;

    public SeedDatabaseCommandRunner(UserService userService,
                                     @Value("${seed.user.name:User}") String seedUserName,
                                     @Value("${seed.user.email:user}") String seedUserEmail,
                                     @Value("${seed.user.password:pass}") String seedUserPassword) {
        this.userService = userService;
        this.seedUserName = seedUserName;
        this.seedUserEmail = seedUserEmail;
        this.seedUserPassword = seedUserPassword;
    }

    @Override
    public void run(String... args) throws Exception {
        userService.createUser(seedUserName, seedUserEmail, seedUserPassword);
    }
}
