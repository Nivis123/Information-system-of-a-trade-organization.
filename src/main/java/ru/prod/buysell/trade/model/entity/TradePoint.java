package ru.prod.buysell.trade.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Entity
@Table(name = "trade_point")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TradePoint {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String name;
    @ManyToOne
    @JoinColumn(name = "type_id", nullable = false)
    private PointType type;
    private String address;
    @Column(name = "size_sqm")
    private Double sizeSqm;
    @Column(name = "rent_payment")
    private Double rentPayment;
    @Column(name = "utilities_payment")
    private Double utilitiesPayment;
    @Column(name = "num_counters")
    private Integer numCounters;
    @Column(name = "num_halls")
    private Integer numHalls;
    @Column(name = "has_sections")
    private Boolean hasSections = false;
    @OneToMany(mappedBy = "tradePoint", cascade = CascadeType.ALL)
    private List<Section> sections;
    @OneToMany(mappedBy = "tradePoint", cascade = CascadeType.ALL)
    private List<Hall> halls;
}