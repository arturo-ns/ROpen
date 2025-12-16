package com.acme.pc2.partnership.interfaces.rest.transform;

import com.acme.pc2.partnership.domain.model.aggregates.Partner;
import com.acme.pc2.partnership.interfaces.rest.resources.PartnerResource;

public class PartnerResourceFromEntityAssembler {
    public static PartnerResource toResourceFromEntity(Partner partner) {
        return new PartnerResource(
                partner.getId(),
                partner.getPartnerIdValue(),
                partner.getRepresentativeFirstName(),
                partner.getRepresentativeLastName(),
                partner.getContactEmailValue(),
                partner.getContactPhoneValue(),
                partner.getCompanyName(),
                partner.getCity(),
                partner.getStateOrProvince(),
                partner.getCountry()
        );
    }
}
