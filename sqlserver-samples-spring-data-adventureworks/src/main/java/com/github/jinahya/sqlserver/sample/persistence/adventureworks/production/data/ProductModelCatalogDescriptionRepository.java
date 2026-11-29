package com.github.jinahya.sqlserver.sample.persistence.adventureworks.production.data;

import com.github.jinahya.sqlserver.sample.persistence.adventureworks.data._Repository;
import com.github.jinahya.sqlserver.sample.persistence.adventureworks.production.ProductModelCatalogDescription;
import org.springframework.stereotype.Repository;

/**
 * A repository for {@link ProductModelCatalogDescription}, the
 * {@code Production.vProductModelCatalogDescription} view of AdventureWorks.
 * <p>
 * The id is {@link Integer}.
 *
 * @see ProductModelCatalogDescription
 */
@Repository
public interface ProductModelCatalogDescriptionRepository
        extends _Repository<ProductModelCatalogDescription, Integer> {

}
