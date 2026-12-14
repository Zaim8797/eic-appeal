
package com.example.eic_appeal.repository;

import com.example.eic_appeal.entity.Award;
import com.example.eic_appeal.projection.AwardCaseProjection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AwardRepository extends JpaRepository<Award, Integer> {

    @Query(value = """
        SELECT
            a.award_index AS awardIndex,
            a.award_number AS awardNumber,
            a.case_index AS caseIndex,
            r.case_no_full AS caseNumber,
            r.first_party AS firstParty,
            r.opp_party AS oppParty
        FROM cmgt_award a
        JOIN cmgt_case_registration r
            ON a.case_index = r.case_index
        WHERE a.award_index = :awardIndex
        """, nativeQuery = true)
    Optional<AwardCaseProjection> findAwardWithCase(
            @Param("awardIndex") Integer awardIndex);

    @Query(value = """
        SELECT
            a.award_index AS awardIndex,
            a.award_number AS awardNumber,
            a.case_index AS caseIndex,
            r.case_no_full AS caseNumber,
            r.first_party AS firstParty,
            r.opp_party AS oppParty
        FROM cmgt_award a
        JOIN cmgt_case_registration r
            ON a.case_index = r.case_index
        WHERE a.award_number = :awardNumber
        """, nativeQuery = true)
    Optional<AwardCaseProjection> findAwardByNumber(
            @Param("awardNumber") String awardNumber);
}
