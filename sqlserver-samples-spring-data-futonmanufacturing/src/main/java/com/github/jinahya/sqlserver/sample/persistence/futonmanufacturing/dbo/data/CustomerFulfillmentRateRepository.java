package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.CustomerFulfillmentRate;
import org.springframework.stereotype.Repository;

/**
 * A repository for {@link CustomerFulfillmentRate}, the {@code dbo.vw_CustomerFulfillmentRate}
 * view of FutonManufacturing.
 * <p>
 * The id is {@link String}.
 *
 * @see CustomerFulfillmentRate
 */
@Repository
public interface CustomerFulfillmentRateRepository
        extends _Repository<CustomerFulfillmentRate, String> {

}
