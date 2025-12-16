package com.acme.pc2.partnership.domain.model.aggregates;

import com.acme.pc2.partnership.domain.model.valueobjects.LunarisPartnerId;
import com.acme.pc2.shared.domain.model.aggregates.AuditableAbstractAggregateRoot;
import com.acme.pc2.shared.domain.model.valueobjects.EmailAddress;
import com.acme.pc2.shared.domain.model.valueobjects.PersonName;
import com.acme.pc2.shared.domain.model.valueobjects.PhoneNumber;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import lombok.Getter;

/**
 * Represents a Partner in the Lunaris system.
 * This aggregate root manages the lifecycle of a Partner, including their
 * contact information
 * and company details.
 */
@Entity
public class Partner extends AuditableAbstractAggregateRoot<Partner> {

    @Getter
    @Embedded
    @Column(name = "partner_id")
    private LunarisPartnerId partnerId;

    @Embedded
    private PersonName representativeName;

    @Embedded
    private PhoneNumber contactPhone;

    @Embedded
    private EmailAddress contactEmail;

    @Getter
    @Column(name = "company_name", nullable = false)
    private String companyName;

    @Getter
    @Column(name = "city", nullable = false)
    private String city;

    @Getter
    @Column(name = "state_or_province")
    private String stateOrProvince;

    @Getter
    @Column(name = "country", nullable = false)
    private String country;

    public Partner() {
        super();
        this.partnerId = new LunarisPartnerId();
    }

    /**
     * Constructs a new Partner with the provided details.
     *
     * @param representativeName The name of the partner's representative
     * @param contactPhone       The contact phone number
     * @param contactEmail       The contact email address
     * @param companyName        The name of the company
     * @param city               The city where the company is located
     * @param stateOrProvince    The state or province where the company is located
     *                           (optional)
     * @param country            The country where the company is located
     */
    public Partner(PersonName representativeName, PhoneNumber contactPhone,
            EmailAddress contactEmail, String companyName,
            String city, String stateOrProvince, String country) {
        this();
        this.representativeName = representativeName;
        this.contactPhone = contactPhone;
        this.contactEmail = contactEmail;
        this.companyName = companyName != null ? companyName.trim() : null;
        this.city = city != null ? city.trim() : null;
        this.stateOrProvince = stateOrProvince != null ? stateOrProvince.trim() : null;
        this.country = country != null ? country.trim() : null;
    }

    public String getPartnerIdValue() {
        return this.partnerId != null ? this.partnerId.getValue() : null;
    }

    public String getRepresentativeFirstName() {
        return this.representativeName != null ? this.representativeName.getFirstName() : null;
    }

    public String getRepresentativeLastName() {
        return this.representativeName != null ? this.representativeName.getLastName() : null;
    }

    public String getContactPhoneValue() {
        return this.contactPhone != null ? this.contactPhone.getValue() : null;
    }

    public String getContactEmailValue() {
        return this.contactEmail != null ? this.contactEmail.getValue() : null;
    }
}
