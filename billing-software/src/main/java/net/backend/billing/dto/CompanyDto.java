package net.backend.billing.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CompanyDto {
    private Long companyId;
    private Integer userId;
    private String name;
    private String address;
    private String gstNumber;
    private String phone;
    private String email;
}