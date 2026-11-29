package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.SupplierPerformance;
import org.springframework.stereotype.Repository;

/**
 * A repository for {@link SupplierPerformance}, the {@code dbo.vw_SupplierPerformance} view of
 * FutonManufacturing.
 * <p>
 * The id is {@link String}.
 *
 * @see SupplierPerformance
 */
@Repository
public interface SupplierPerformanceRepository
        extends _Repository<SupplierPerformance, String> {

}
