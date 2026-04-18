package ru.prod.buysell.trade.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Entity
@Table(name = "transfer")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Transfer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;
    @ManyToOne
    @JoinColumn(name = "from_point_id", nullable = false)
    private TradePoint fromPoint;
    @ManyToOne
    @JoinColumn(name = "to_point_id", nullable = false)
    private TradePoint toPoint;
    private Integer quantity;
    @Column(name = "transfer_date")
    private LocalDate transferDate;
    private String status;
}