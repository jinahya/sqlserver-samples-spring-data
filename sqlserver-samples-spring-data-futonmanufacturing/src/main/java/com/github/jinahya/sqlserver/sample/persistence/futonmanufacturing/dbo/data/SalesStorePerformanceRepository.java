package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.SalesStorePerformance;
import org.springframework.stereotype.Repository;

/**
 * A repository for {@link SalesStorePerformance}, the {@code dbo.vw_Sales_StorePerformance}
 * view of FutonManufacturing.
 * <p>
 * The id is {@link String}.
 *
 * @see SalesStorePerformance
 */
@Repository
public interface SalesStorePerformanceRepository
        extends _Repository<SalesStorePerformance, String> {

}
