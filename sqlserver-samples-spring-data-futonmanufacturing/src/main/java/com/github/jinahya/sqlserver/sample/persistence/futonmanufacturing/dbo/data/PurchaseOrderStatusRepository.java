package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.PurchaseOrderStatus;
import org.springframework.stereotype.Repository;

/**
 * A repository for {@link PurchaseOrderStatus}, the {@code dbo.vw_PurchaseOrderStatus} view of
 * FutonManufacturing.
 * <p>
 * The id is {@link String}.
 *
 * @see PurchaseOrderStatus
 */
@Repository
public interface PurchaseOrderStatusRepository
        extends _Repository<PurchaseOrderStatus, String> {

}
