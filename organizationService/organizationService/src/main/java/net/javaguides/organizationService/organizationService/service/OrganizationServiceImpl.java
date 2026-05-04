package net.javaguides.organizationService.organizationService.service;

import lombok.AllArgsConstructor;
import net.javaguides.organizationService.organizationService.dto.OrganizationDto;
import net.javaguides.organizationService.organizationService.entity.Organization;
import net.javaguides.organizationService.organizationService.repository.OrganizationRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class OrganizationServiceImpl implements OrganizationService{

    private OrganizationRepository organizationRepository;
    private ModelMapper modelMapper;


    @Override
    public OrganizationDto saveOrganization(OrganizationDto organizationDto) {

        Organization organization=modelMapper.map(organizationDto,Organization.class);
        Organization savedOrganization=organizationRepository.save(organization);

        return  modelMapper.map(savedOrganization,OrganizationDto.class);

    }

    @Override
    public OrganizationDto getOrganizationByCode(String organizationCode) {
        Organization organization=organizationRepository.findByOrganizationCode(organizationCode);
        return modelMapper.map(organization,OrganizationDto.class);
    }
}
