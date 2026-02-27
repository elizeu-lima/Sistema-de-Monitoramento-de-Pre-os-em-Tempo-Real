package com.preco.monitor.repository;

import com.preco.monitor.model.ProductTarget;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductTargetRepository extends JpaRepository<ProductTarget, Long> {
    List<ProductTarget> findByActiveTrue();
}
