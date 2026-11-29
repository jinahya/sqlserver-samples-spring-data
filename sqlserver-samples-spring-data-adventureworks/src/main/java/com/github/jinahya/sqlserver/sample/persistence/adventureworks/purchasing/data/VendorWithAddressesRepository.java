package com.github.jinahya.sqlserver.sample.persistence.adventureworks.purchasing.data;

import com.github.jinahya.sqlserver.sample.persistence.adventureworks.data._Repository;
import com.github.jinahya.sqlserver.sample.persistence.adventureworks.purchasing.VendorWithAddresses;
import org.springframework.stereotype.Repository;

/**
 * A repository for {@link VendorWithAddresses}, the {@code Purchasing.vVendorWithAddresses}
 * view of AdventureWorks.
 * <p>
 * The id is {@link Integer}.
 *
 * @see VendorWithAddresses
 */
@Repository
public interface VendorWithAddressesRepository
        extends _Repository<VendorWithAddresses, Integer> {

}
