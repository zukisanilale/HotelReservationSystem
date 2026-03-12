package za.co.shinysneakers.services;

import za.co.shinysneakers.domain.Promotion;
import java.util.List;
import java.util.Optional;

public interface IPromotionService {

    Promotion create(Promotion promotion);

    Promotion read(Long promotionId);

    Promotion update(Promotion promotion);

    boolean delete(Long promotionId);

    List<Promotion> getAll();

    Optional<Promotion> findByCode(String code);
}
