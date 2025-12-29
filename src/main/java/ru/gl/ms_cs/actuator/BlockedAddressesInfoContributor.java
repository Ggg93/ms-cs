package ru.gl.ms_cs.actuator;

import org.springframework.boot.actuate.info.Info;
import org.springframework.boot.actuate.info.InfoContributor;
import org.springframework.stereotype.Component;
import ru.gl.ms_cs.repository.BlockedIpRep;

import java.util.HashMap;
import java.util.Map;

@Component
public class BlockedAddressesInfoContributor implements InfoContributor {

    private final BlockedIpRep repo;

    public BlockedAddressesInfoContributor(BlockedIpRep repo) {
        this.repo = repo;
    }

    @Override
    public void contribute(Info.Builder builder) {
        long blockedAddresses = repo.count();
        Map<String, Object> map = new HashMap<>();
        map.put("ttl", blockedAddresses);
        builder.withDetail("blocked-addresses", map);
    }
}
