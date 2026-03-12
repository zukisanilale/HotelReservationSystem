package za.co.shinysneakers.services;

import org.springframework.stereotype.Service;
import za.co.shinysneakers.domain.Promotion;
import za.co.shinysneakers.repositories.PromotionRepository;

import java.util.List;
import java.util.Optional;

@Service // Makes Spring detect this as a bean
public class PromotionService implements IPromotionService {

    private final PromotionRepository repository;

    public PromotionService(PromotionRepository repository) {
        this.repository = repository;
    }

    @Override
    public Promotion create(Promotion promotion) {
        return repository.save(promotion);
    }

    @Override
    public Promotion read(Long promotionId) {
        return repository.findById(promotionId).orElse(null);
    }

    @Override
    public Promotion update(Promotion promotion) {
        if (promotion.getId() != null && repository.existsById(promotion.getId())) {
            return repository.save(promotion);
        }
        return null; // Or throw an exception if preferred
    }

    @Override
    public boolean delete(Long promotionId) {
        if (repository.existsById(promotionId)) {
            repository.deleteById(promotionId);
            return true;
        }
        return false;
    }

    @Override
    public List<Promotion> getAll() {
        return repository.findAll();
    }

    @Override
    public Optional<Promotion> findByCode(String code) {
        return repository.findByCodeIgnoreCase(code);
    }
}
