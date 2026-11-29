package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository_SpringBootIT;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.PurchaseOrderStatus;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data.PurchaseOrderStatusRepository;

/**
 * Tests {@link PurchaseOrderStatusRepository} against FutonManufacturing, through
 * {@link _Repository_SpringBootIT}.
 * <p>
 * See that class for the context and the transactions. Needs the database of
 * {@code application.yaml} up, with FutonManufacturing loaded; see that file.
 */
class PurchaseOrderStatusRepository_SpringBootIT
        extends
        _Repository_SpringBootIT<PurchaseOrderStatusRepository, PurchaseOrderStatus,
                String> {

    /**
     * Creates a new instance.
     */
    PurchaseOrderStatusRepository_SpringBootIT() {
        super(PurchaseOrderStatusRepository.class, PurchaseOrderStatus.class, String.class);
    }
}
