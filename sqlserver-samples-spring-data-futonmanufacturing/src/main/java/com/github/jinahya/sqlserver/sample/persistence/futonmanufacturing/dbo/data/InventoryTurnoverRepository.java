package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.InventoryTurnover;
import org.springframework.stereotype.Repository;

/**
 * A repository for {@link InventoryTurnover}, the {@code dbo.vw_InventoryTurnover} view of
 * FutonManufacturing.
 * <p>
 * The id is {@link String}.
 *
 * @see InventoryTurnover
 */
@Repository
public interface InventoryTurnoverRepository
        extends _Repository<InventoryTurnover, String> {

}
