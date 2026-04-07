package spring.service;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import spring.database.repository.CompanyRepository;
import spring.dto.CompanyReadDto;
import spring.listener.AccessType;
import spring.listener.Event;

import java.util.Optional;

@Service
@Transactional // the annotation is implemented through inheritance, so only the public methods will be wrapped into @Transactional
public class CompanyService {
    private CompanyRepository companyRepository;
    private final ApplicationEventPublisher applicationEventPublisher;

    public CompanyService(CompanyRepository companyRepository, ApplicationEventPublisher applicationEventPublisher) {
        this.companyRepository = companyRepository;
        this.applicationEventPublisher = applicationEventPublisher;
    }

    public Optional<CompanyReadDto> findById(Integer id){
        return companyRepository.findById(id).map(entity -> {
            applicationEventPublisher.publishEvent(new Event(entity, AccessType.READ));
            return new CompanyReadDto(entity.getId());
        });
    }
}
