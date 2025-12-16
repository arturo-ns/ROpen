package com.acme.pc2.partnership.interfaces.rest.transform;

import com.acme.pc2.partnership.domain.model.commands.CreatePartnerCommand;
import com.acme.pc2.partnership.interfaces.rest.resources.CreatePartnerResource;

public class CreatePartnerCommandFromResourceAssembler {
    public static CreatePartnerCommand toCommandFromResource(CreatePartnerResource resource) {
        return new CreatePartnerCommand(
                resource.firstName(),
                resource.lastName(),
                resource.contactPhone(),
                resource.contactEmail(),
                resource.companyName(),
                resource.city(),
                resource.stateOrProvince(),
                resource.country()
        );
    }
}
