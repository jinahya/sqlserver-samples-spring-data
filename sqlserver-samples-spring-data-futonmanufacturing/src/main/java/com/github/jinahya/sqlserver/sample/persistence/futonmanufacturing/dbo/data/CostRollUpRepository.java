package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.CostRollUp;
import org.springframework.stereotype.Repository;

/**
 * A repository for {@link CostRollUp}, the {@code dbo.vw_CostRollUp} view of
 * FutonManufacturing.
 * <p>
 * The id is {@link String}.
 *
 * @see CostRollUp
 */
@Repository
public interface CostRollUpRepository
        extends _Repository<CostRollUp, String> {

}
