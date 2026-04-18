package ru.prod.buysell.trade.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "supply")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Supply {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "supply_date")
    private LocalDate supplyDate;
    @ManyToOne
    @JoinColumn(name = "order_id", nullable = false)
    private PurchaseOrder order;
    @ManyToOne
    @JoinColumn(name = "trade_point_id", nullable = false)
    private TradePoint tradePoint;
    @OneToMany(mappedBy = "supply", cascade = CascadeType.ALL)
    private List<SupplyItem> items;
}