package com.github.jinahya.sqlserver.sample.persistence.adventureworks.production.data;

import com.github.jinahya.sqlserver.sample.persistence.adventureworks.data._Repository_SpringBootIT;
import com.github.jinahya.sqlserver.sample.persistence.adventureworks.mapped.production.ProductAndDescriptionId;
import com.github.jinahya.sqlserver.sample.persistence.adventureworks.production.ProductAndDescription;
import com.github.jinahya.sqlserver.sample.persistence.adventureworks.production.data.ProductAndDescriptionRepository;

/**
 * Tests {@link ProductAndDescriptionRepository} against AdventureWorks, through
 * {@link _Repository_SpringBootIT}.
 * <p>
 * See that class for the context and the transactions. Needs the database of
 * {@code application.yaml} up, with AdventureWorks loaded; see that file.
 */
class ProductAndDescriptionRepository_SpringBootIT
        extends
        _Repository_SpringBootIT<ProductAndDescriptionRepository, ProductAndDescription,
                ProductAndDescriptionId> {

    /**
     * Creates a new instance.
     */
    ProductAndDescriptionRepository_SpringBootIT() {
        super(ProductAndDescriptionRepository.class, ProductAndDescription.class,
              ProductAndDescriptionId.class);
    }
}
