package com.acme.pc2.partnership.domain.model.commands;

public record CreatePartnerCommand(
        String firstName,
        String lastName,
        String contactPhone,
        String contactEmail,
        String companyName,
        String city,
        String stateOrProvince,
        String country
) {}
