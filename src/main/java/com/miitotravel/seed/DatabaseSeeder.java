package com.miitotravel.seed;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.miitotravel.common.PasswordService;
import com.miitotravel.config.AppProperties;
import com.miitotravel.domain.Country;
import com.miitotravel.domain.TravelType;
import com.miitotravel.domain.User;
import com.miitotravel.repo.CountryRepository;
import com.miitotravel.repo.TravelTypeRepository;
import com.miitotravel.repo.UserRepository;
import java.nio.file.Files;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class DatabaseSeeder implements ApplicationRunner {

    private final UserRepository users;
    private final TravelTypeRepository travelTypes;
    private final CountryRepository countries;
    private final PasswordService passwords;
    private final AppProperties props;
    private final ObjectMapper mapper;

    public DatabaseSeeder(
            UserRepository users,
            TravelTypeRepository travelTypes,
            CountryRepository countries,
            PasswordService passwords,
            AppProperties props,
            ObjectMapper mapper) {
        this.users = users;
        this.travelTypes = travelTypes;
        this.countries = countries;
        this.passwords = passwords;
        this.props = props;
        this.mapper = mapper;
    }

    @Override
    public void run(ApplicationArguments args) throws Exception {
        if (users.count() < 1) {
            User admin = new User();
            admin.firstName = "John";
            admin.lastName = "Doe";
            admin.email = "superadmin@gmail.com";
            admin.password = passwords.hash("admin123!@#");
            admin.plainPassword = "admin123!@#";
            admin.status = true;
            admin.role = "super_admin";
            users.save(admin);
        }
        if (travelTypes.count() < 1) {
            for (String name : new String[] {
                "Ordinary Passport",
                "Travel Document",
                "Travel Certificate",
                "Diplomatic Passport",
                "Service Passport"
            }) {
                TravelType type = new TravelType();
                type.name = name;
                travelTypes.save(type);
            }
        }
        if (countries.count() < 1) {
            JsonNode nodes = mapper.readTree(Files.readAllBytes(props.services().resolve("seedCountries.json")));
            for (JsonNode node : nodes) {
                Country country = new Country();
                country.name = node.path("name").asText();
                country.abbreviation = node.path("abbreviation").asText();
                country.status = node.path("status").asBoolean(true);
                countries.save(country);
            }
        }
    }
}
