package ru.gl.ms_cs.mapper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import ru.gl.ms_cs.dto.customer.CustomerDto;
import ru.gl.ms_cs.dto.server.ServerDto;
import ru.gl.ms_cs.entity.Customer;
import ru.gl.ms_cs.entity.Server;

@Component
public class ServerMapper {

    private final CustomerMapper customerMapper;

    @Autowired
    public ServerMapper(CustomerMapper customerMapper) {
        this.customerMapper = customerMapper;
    }

    public ServerDto toDto(Server server) {
        CustomerDto customer = new CustomerDto(
                server.getCustomer().getId(),
                server.getCustomer().getName(),
                server.getCustomer().getActive(),
                server.getCustomer().getCreated()
        );

        return new ServerDto(
                server.getId(),
                customer,
                server.getIp(),
                server.getHostname(),
                server.getPort(),
                server.getName(),
                server.isActive());
    }

    public Server toEntity(ServerDto server) {
        Customer customer = customerMapper.toEntity(server.getCustomer());

        return new Server(
                server.getId(),
                customer,
                server.getIp(),
                server.getHostname(),
                server.getPort(),
                server.getName(),
                server.isActive());
    }
}
