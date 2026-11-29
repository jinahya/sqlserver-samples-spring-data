package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.SalesByTerritory;
import org.springframework.stereotype.Repository;

/**
 * A repository for {@link SalesByTerritory}, the {@code dbo.vw_Sales_ByTerritory} view of
 * FutonManufacturing.
 * <p>
 * The id is {@link String}.
 *
 * @see SalesByTerritory
 */
@Repository
public interface SalesByTerritoryRepository
        extends _Repository<SalesByTerritory, String> {

}
