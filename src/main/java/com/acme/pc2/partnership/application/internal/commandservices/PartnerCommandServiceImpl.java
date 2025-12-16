package com.acme.pc2.partnership.application.internal.commandservices;

import com.acme.pc2.partnership.domain.exceptions.*;
import com.acme.pc2.partnership.domain.model.aggregates.Partner;
import com.acme.pc2.partnership.domain.model.commands.CreatePartnerCommand;
import com.acme.pc2.partnership.domain.services.PartnerCommandService;
import com.acme.pc2.partnership.infrastructure.persistence.jpa.repositories.PartnerRepository;
import com.acme.pc2.shared.domain.model.valueobjects.EmailAddress;
import com.acme.pc2.shared.domain.model.valueobjects.PersonName;
import com.acme.pc2.shared.domain.model.valueobjects.PhoneNumber;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * Implementation of the {@link PartnerCommandService} interface.
 * Handles the business logic for creating and managing partners, including
 * duplicate checks.
 */
@Service
public class PartnerCommandServiceImpl implements PartnerCommandService {
    private final PartnerRepository partnerRepository;

    public PartnerCommandServiceImpl(PartnerRepository partnerRepository) {
        this.partnerRepository = partnerRepository;
    }

    @Override
    public Optional<Partner> handle(CreatePartnerCommand command) {

        if (partnerRepository.existsByRepresentativeNameAndCompanyNameAndCountry(
                command.firstName(), command.lastName(), command.companyName(), command.country())) {
            throw new PartnerAlreadyExistsException("partner.already.exists");
        }

        PersonName representativeName;
        PhoneNumber contactPhone;
        EmailAddress contactEmail;

        try {
            representativeName = new PersonName(command.firstName(), command.lastName());
        } catch (IllegalArgumentException e) {
            throw new InvalidPersonNameException("value.invalid.name");
        }

        try {
            contactPhone = new PhoneNumber(command.contactPhone());
        } catch (IllegalArgumentException e) {
            throw new InvalidPhoneNumberException("value.invalid.phone");
        }

        try {
            contactEmail = new EmailAddress(command.contactEmail());
        } catch (IllegalArgumentException e) {
            throw new InvalidEmailAddressException("value.invalid.email");
        }

        if (command.companyName() == null || command.companyName().trim().isEmpty()) {
            throw new ValidationException("company.name.required");
        }
        if (command.city() == null || command.city().trim().isEmpty()) {
            throw new ValidationException("city.required");
        }
        if (command.country() == null || command.country().trim().isEmpty()) {
            throw new ValidationException("country.required");
        }

        try {
            Partner partner = new Partner(
                    representativeName,
                    contactPhone,
                    contactEmail,
                    command.companyName(),
                    command.city(),
                    command.stateOrProvince(),
                    command.country());
            Partner savedPartner = partnerRepository.save(partner);
            return Optional.of(savedPartner);
        } catch (Exception e) {
            throw new ValidationException("error.saving.partner");
        }
    }
}
