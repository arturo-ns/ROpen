package com.acme.pc2.partnership.domain.services;

import com.acme.pc2.partnership.domain.model.aggregates.Partner;
import com.acme.pc2.partnership.domain.model.commands.CreatePartnerCommand;
import java.util.Optional;

/**
 * Service interface for handling partner-related commands.
 * Defines operations for creating and managing partners.
 */
public interface PartnerCommandService {
    /**
     * Handles the creation of a new partner.
     *
     * @param command The command containing partner details
     * @return Optional containing the created Partner if successful
     */
    Optional<Partner> handle(CreatePartnerCommand command);
}
