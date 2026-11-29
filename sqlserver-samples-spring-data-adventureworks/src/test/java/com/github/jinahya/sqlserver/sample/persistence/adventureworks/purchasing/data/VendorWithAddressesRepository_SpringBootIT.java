package com.github.jinahya.sqlserver.sample.persistence.adventureworks.purchasing.data;

import com.github.jinahya.sqlserver.sample.persistence.adventureworks.data._Repository_SpringBootIT;
import com.github.jinahya.sqlserver.sample.persistence.adventureworks.purchasing.VendorWithAddresses;
import com.github.jinahya.sqlserver.sample.persistence.adventureworks.purchasing.data.VendorWithAddressesRepository;

/**
 * Tests {@link VendorWithAddressesRepository} against AdventureWorks, through
 * {@link _Repository_SpringBootIT}.
 * <p>
 * See that class for the context and the transactions. Needs the database of
 * {@code application.yaml} up, with AdventureWorks loaded; see that file.
 */
class VendorWithAddressesRepository_SpringBootIT
        extends
        _Repository_SpringBootIT<VendorWithAddressesRepository, VendorWithAddresses,
                Integer> {

    /**
     * Creates a new instance.
     */
    VendorWithAddressesRepository_SpringBootIT() {
        super(VendorWithAddressesRepository.class, VendorWithAddresses.class,
              Integer.class);
    }
}
