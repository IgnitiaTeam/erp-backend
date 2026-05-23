package com.super_admin_erp.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Objects;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Embeddable
public class SecurityDepositId implements Serializable {

    @Column(name = "po_number", length = 50, nullable = false)
    private String poNumber;

    @Column(name = "instrument_id", length = 100, nullable = false)
    private String instrumentId;
    
    // NOTE: Implementing hashCode() and equals() is crucial for composite keys.
    // Lombok's @Data handles this, but here is the manual implementation for clarity:
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        SecurityDepositId that = (SecurityDepositId) o;
        return Objects.equals(poNumber, that.poNumber) &&
               Objects.equals(instrumentId, that.instrumentId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(poNumber, instrumentId);
    }
}