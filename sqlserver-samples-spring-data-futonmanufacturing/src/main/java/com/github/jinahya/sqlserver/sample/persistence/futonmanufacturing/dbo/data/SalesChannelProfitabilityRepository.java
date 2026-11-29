package com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.data;

import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.data._Repository;
import com.github.jinahya.sqlserver.sample.persistence.futonmanufacturing.dbo.SalesChannelProfitability;
import org.springframework.stereotype.Repository;

/**
 * A repository for {@link SalesChannelProfitability}, the
 * {@code dbo.vw_Sales_ChannelProfitability} view of FutonManufacturing.
 * <p>
 * The id is {@link String}.
 *
 * @see SalesChannelProfitability
 */
@Repository
public interface SalesChannelProfitabilityRepository
        extends _Repository<SalesChannelProfitability, String> {

}
