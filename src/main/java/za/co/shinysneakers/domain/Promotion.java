package za.co.shinysneakers.domain;


import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "promotions")
public class Promotion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "promotion_id")
    private Long promotionId;

    @Column(name = "code", nullable = false, unique = true)
    private String code;

    @Column(name = "description")
    private String description;

    @Column(name = "discount_percentage")
    private Double discountPercentage;

    @Column(name = "start_date")
    private LocalDate startDate;

    @Column(name = "end_date")
    private LocalDate endDate;

    protected Promotion() {}

    private Promotion(Builder builder) {
        this.promotionId = builder.promotionId;
        this.code = builder.code;
        this.description = builder.description;
        this.discountPercentage = builder.discountPercentage;
        this.startDate = builder.startDate;
        this.endDate = builder.endDate;
    }

    public Long getPromotionId() { return promotionId; }
    public String getCode() { return code; }
    public String getDescription() { return description; }
    public Double getDiscountPercentage() { return discountPercentage; }
    public LocalDate getStartDate() { return startDate; }
    public LocalDate getEndDate() { return endDate; }

    @Override
    public String toString() {
        return "Promotion{" +
                "promotionId=" + promotionId +
                ", code='" + code + '\'' +
                ", discount=" + discountPercentage +
                '}';
    }

    public Long getId() {
        return promotionId;
    }

    public static class Builder {
        private Long promotionId;
        private String code;
        private String description;
        private Double discountPercentage;
        private LocalDate startDate;
        private LocalDate endDate;

        public Builder setPromotionId(Long promotionId) { this.promotionId = promotionId; return this; }
        public Builder setCode(String code) { this.code = code; return this; }
        public Builder setDescription(String description) { this.description = description; return this; }
        public Builder setDiscountPercentage(Double discountPercentage) { this.discountPercentage = discountPercentage; return this; }
        public Builder setStartDate(LocalDate startDate) { this.startDate = startDate; return this; }
        public Builder setEndDate(LocalDate endDate) { this.endDate = endDate; return this; }

        public Builder copy(Promotion promotion) {
            this.promotionId = promotion.promotionId;
            this.code = promotion.code;
            this.description = promotion.description;
            this.discountPercentage = promotion.discountPercentage;
            this.startDate = promotion.startDate;
            this.endDate = promotion.endDate;
            return this;
        }

        public Promotion build() { return new Promotion(this); }
    }
}