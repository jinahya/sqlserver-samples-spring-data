package com.github.jinahya.sqlserver.sample.persistence.adventureworks.person.data;

import com.github.jinahya.sqlserver.sample.persistence.adventureworks.data._Repository;
import com.github.jinahya.sqlserver.sample.persistence.adventureworks.person.AdditionalContactInfo;
import org.springframework.stereotype.Repository;

/**
 * A repository for {@link AdditionalContactInfo}, the {@code Person.vAdditionalContactInfo}
 * view of AdventureWorks.
 * <p>
 * The id is {@link Integer}.
 *
 * @see AdditionalContactInfo
 */
@Repository
public interface AdditionalContactInfoRepository
        extends _Repository<AdditionalContactInfo, Integer> {

}
