package com.acme.pc2.partnership.domain.services;

import com.acme.pc2.partnership.domain.model.aggregates.Partner;
import com.acme.pc2.partnership.domain.model.queries.GetPartnerByIdQuery;
import java.util.Optional;

/**
 * Service interface for handling partner-related queries.
 * Defines operations for retrieving partner information.
 */
public interface PartnerQueryService {
    /**
     * Handles retrieving a partner by its ID.
     *
     * @param query The query containing the partner ID
     * @return Optional containing the Partner if found
     */
    Optional<Partner> handle(GetPartnerByIdQuery query);
}
