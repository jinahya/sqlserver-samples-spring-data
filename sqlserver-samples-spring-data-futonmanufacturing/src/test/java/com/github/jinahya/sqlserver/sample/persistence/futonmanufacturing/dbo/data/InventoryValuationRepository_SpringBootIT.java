package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository_SpringBootIT;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.InventoryValuation;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data.InventoryValuationRepository;

/**
 * Tests {@link InventoryValuationRepository} against FutonManufacturing, through
 * {@link _Repository_SpringBootIT}.
 * <p>
 * See that class for the context and the transactions. Needs the database of
 * {@code application.yaml} up, with FutonManufacturing loaded; see that file.
 */
class InventoryValuationRepository_SpringBootIT
        extends
        _Repository_SpringBootIT<InventoryValuationRepository, InventoryValuation, String> {

    /**
     * Creates a new instance.
     */
    InventoryValuationRepository_SpringBootIT() {
        super(InventoryValuationRepository.class, InventoryValuation.class, String.class);
    }
}
