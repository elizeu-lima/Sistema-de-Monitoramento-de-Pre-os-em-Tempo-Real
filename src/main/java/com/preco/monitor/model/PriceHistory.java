package com.preco.monitor.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Entity
@Table(name = "price_history")
public class PriceHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "target_id")
    private ProductTarget target;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal observedPrice;

    @Column(nullable = false)
    private OffsetDateTime checkedAt = OffsetDateTime.now();

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public ProductTarget getTarget() { return target; }
    public void setTarget(ProductTarget target) { this.target = target; }
    public BigDecimal getObservedPrice() { return observedPrice; }
    public void setObservedPrice(BigDecimal observedPrice) { this.observedPrice = observedPrice; }
    public OffsetDateTime getCheckedAt() { return checkedAt; }
    public void setCheckedAt(OffsetDateTime checkedAt) { this.checkedAt = checkedAt; }
}
