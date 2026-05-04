package net.javaguides.organizationService.organizationService.repository;

import net.javaguides.organizationService.organizationService.entity.Organization;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrganizationRepository extends JpaRepository<Organization,Long> {

    Organization findByOrganizationCode(String organizationCode);
}
