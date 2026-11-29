package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.SalesCustomerLifetimeValue;
import org.springframework.stereotype.Repository;

/**
 * A repository for {@link SalesCustomerLifetimeValue}, the
 * {@code dbo.vw_Sales_CustomerLifetimeValue} view of FutonManufacturing.
 * <p>
 * The id is {@link Integer}.
 *
 * @see SalesCustomerLifetimeValue
 */
@Repository
public interface SalesCustomerLifetimeValueRepository
        extends _Repository<SalesCustomerLifetimeValue, Integer> {

}
