package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.InventoryValuation;
import org.springframework.stereotype.Repository;

/**
 * A repository for {@link InventoryValuation}, the {@code dbo.vw_InventoryValuation} view of
 * FutonManufacturing.
 * <p>
 * The id is {@link String}.
 *
 * @see InventoryValuation
 */
@Repository
public interface InventoryValuationRepository
        extends _Repository<InventoryValuation, String> {

}
