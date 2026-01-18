package net.backend.billing.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ClientDto {
    private Long clientId;
    private Integer companyId;
    private String name;
    private String address;
    private String gstNumber;
    private String email;
    private String phone;
}
