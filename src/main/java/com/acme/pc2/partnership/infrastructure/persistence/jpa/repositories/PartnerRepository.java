package com.acme.pc2.partnership.infrastructure.persistence.jpa.repositories;

import com.acme.pc2.partnership.domain.model.aggregates.Partner;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface PartnerRepository extends JpaRepository<Partner, Long> {
        /**
         * Checks if a partner already exists with the same representative name, company
         * name, and country.
         * This ensures the business rule that prevents duplicate partners.
         *
         * @param firstName   Representative's first name
         * @param lastName    Representative's last name
         * @param companyName Company name
         * @param country     Country
         * @return true if a matching partner exists, false otherwise
         */
        @Query("SELECT COUNT(p) > 0 FROM Partner p WHERE " +
                        "p.representativeName.firstName = :firstName AND " +
                        "p.representativeName.lastName = :lastName AND " +
                        "p.companyName = :companyName AND " +
                        "p.country = :country")
        boolean existsByRepresentativeNameAndCompanyNameAndCountry(
                        @Param("firstName") String firstName,
                        @Param("lastName") String lastName,
                        @Param("companyName") String companyName,
                        @Param("country") String country);
}
