package za.co.shinysneakers.services;

import org.springframework.beans.factory.annotation.Autowired;
import za.co.shinysneakers.domain.Service;
import za.co.shinysneakers.repositories.HotelServiceRepository;

import java.util.List;

@org.springframework.stereotype.Service
public class HotelService implements IHotelService {

    private final HotelServiceRepository repository;

    @Autowired
    public HotelService(HotelServiceRepository repository) {
        this.repository = repository;
    }

    @Override
    public Service create(Service service) {
        return repository.save(service);
    }

    @Override
    public Service read(Long serviceId) {
        return repository.findById(serviceId).orElse(null);
    }

    @Override
    public Service update(Service service) {
        if (repository.existsById(service.getId())) {
            return repository.save(service);
        }
        return null;
    }

    @Override
    public boolean delete(Long serviceId) {
        if (repository.existsById(serviceId)) {
            repository.deleteById(serviceId);
            return true;
        }
        return false;
    }

    @Override
    public List<Service> getAll() {
        return repository.findAll();
    }
}
