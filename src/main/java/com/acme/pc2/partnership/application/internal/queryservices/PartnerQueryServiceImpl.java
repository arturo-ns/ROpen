package com.acme.pc2.partnership.application.internal.queryservices;

import com.acme.pc2.partnership.domain.model.aggregates.Partner;
import com.acme.pc2.partnership.domain.model.queries.GetPartnerByIdQuery;
import com.acme.pc2.partnership.domain.services.PartnerQueryService;
import com.acme.pc2.partnership.infrastructure.persistence.jpa.repositories.PartnerRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * Implementation of the {@link PartnerQueryService} interface.
 * Handles the business logic for retrieving partner information.
 */
@Service
public class PartnerQueryServiceImpl implements PartnerQueryService {
    private final PartnerRepository partnerRepository;

    public PartnerQueryServiceImpl(PartnerRepository partnerRepository) {
        this.partnerRepository = partnerRepository;
    }

    @Override
    public Optional<Partner> handle(GetPartnerByIdQuery query) {
        return partnerRepository.findById(query.partnerId());
    }
}
