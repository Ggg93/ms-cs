package ru.gl.ms_cs.util;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import ru.gl.ms_cs.config.AdminProperties;
import ru.gl.ms_cs.entity.Config;
import ru.gl.ms_cs.entity.EventConfig;
import ru.gl.ms_cs.entity.Role;
import ru.gl.ms_cs.entity.User;
import ru.gl.ms_cs.enums.ConfigType;
import ru.gl.ms_cs.enums.EventType;
import ru.gl.ms_cs.enums.RoleType;
import ru.gl.ms_cs.exception.InvalidDatabaseStateException;
import ru.gl.ms_cs.repository.ConfigRep;
import ru.gl.ms_cs.repository.EventConfigRep;
import ru.gl.ms_cs.repository.RoleRep;
import ru.gl.ms_cs.repository.UserRep;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Component
public class InitialDataLoader implements CommandLineRunner {
    private final UserRep userRep;
    private final RoleRep roleRep;
    private final ConfigRep configRep;
    private final EventConfigRep eventConfigRep;
    private final AdminProperties adminProperties;

    public InitialDataLoader(UserRep userRep, RoleRep roleRep, ConfigRep configRep, EventConfigRep eventConfigRep, AdminProperties adminProperties) {
        this.userRep = userRep;
        this.roleRep = roleRep;
        this.configRep = configRep;
        this.eventConfigRep = eventConfigRep;
        this.adminProperties = adminProperties;
    }

    @Override
    public void run(String... args) throws Exception {
        // обновляем таблицу configs
        for (ConfigType configType : ConfigType.values()) {
            List<Config> missingConfigs = new ArrayList<>();
            if (!configRep.existsByKey(configType.getKey())) {
                Config config = new Config(
                        null,
                        configType.getKey(),
                        configType.getDefaultValue(),
                        configType.getDescription(),
                        configType.isHidden());
                missingConfigs.add(config);
            }

            if (!missingConfigs.isEmpty()) {
                configRep.saveAll(missingConfigs);
            }
        }

        // обновляем таблицу roles
        for (RoleType roleType : RoleType.values()) {
            List<Role> missingRoles = new ArrayList<>();
            if (!roleRep.existsByName(roleType.name())) {
                Role role = new Role(
                        roleType.name(),
                        roleType.getDescription());
                missingRoles.add(role);
            }

            if (!missingRoles.isEmpty()) {
                roleRep.saveAll(missingRoles);
            }
        }

        // проверяем наличие админа в таблице users
        if (!userRep.existsByLogin(adminProperties.getLogin())) {
            Optional<Role> adminRole = roleRep.findByName(RoleType.ADMIN.name());
            if (adminRole.isEmpty()) throw new InvalidDatabaseStateException("Роль 'ADMIN' отсутствует в БД.");

            User admin = new User(
                    null,
                    adminRole.get(),
                    "Администратор системы",
                    adminProperties.getLogin(),
                    PasswordUtil.encode(adminProperties.getPass()),
                    "",
                    true,
                    false,
                    false,
                    false,
                    false,
                    "",
                    null,
                    null,
                    null,
                    null
            );

            userRep.save(admin);
        }

        // обновляем таблицу event_configs
        for (EventType eventType : EventType.values()) {
            List<EventConfig> missingEventConfigs = new ArrayList<>();
            if (!eventConfigRep.existsByType(eventType)) {
                EventConfig config = new EventConfig(
                        null,
                        eventType,
                        true,
                        true,
                        true,
                        eventType.getFrequency(),
                        eventType.getThresholdValue());
                missingEventConfigs.add(config);
            }

            if (!missingEventConfigs.isEmpty()) {
                eventConfigRep.saveAll(missingEventConfigs);
            }
        }
    }
}
