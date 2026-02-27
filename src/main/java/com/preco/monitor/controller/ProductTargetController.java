package com.preco.monitor.controller;

import com.preco.monitor.dto.ProductTargetRequest;
import com.preco.monitor.model.PriceHistory;
import com.preco.monitor.model.ProductTarget;
import com.preco.monitor.repository.PriceHistoryRepository;
import com.preco.monitor.service.PriceMonitorService;
import com.preco.monitor.service.ProductTargetService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/targets")
public class ProductTargetController {

    private final ProductTargetService targetService;
    private final PriceMonitorService monitorService;
    private final PriceHistoryRepository historyRepository;

    public ProductTargetController(ProductTargetService targetService,
                                   PriceMonitorService monitorService,
                                   PriceHistoryRepository historyRepository) {
        this.targetService = targetService;
        this.monitorService = monitorService;
        this.historyRepository = historyRepository;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProductTarget create(@Valid @RequestBody ProductTargetRequest request) {
        return targetService.create(request);
    }

    @GetMapping
    public List<ProductTarget> list() {
        return targetService.listAll();
    }

    @PutMapping("/{id}")
    public ProductTarget update(@PathVariable Long id, @Valid @RequestBody ProductTargetRequest request) {
        return targetService.update(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        targetService.delete(id);
    }

    @PostMapping("/{id}/check-now")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public void checkNow(@PathVariable Long id) {
        monitorService.checkNow(id);
    }

    @GetMapping("/{id}/history")
    public List<PriceHistory> history(@PathVariable Long id) {
        return historyRepository.findTop20ByTargetIdOrderByCheckedAtDesc(id);
    }
}
