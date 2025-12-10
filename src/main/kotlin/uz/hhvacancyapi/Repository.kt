package uz.hhvacancyapi

import jakarta.persistence.EntityManager
import org.springframework.data.domain.Page
import org.springframework.data.domain.Pageable
import org.springframework.data.jpa.domain.Specification
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.JpaSpecificationExecutor
import org.springframework.data.jpa.repository.Query
import org.springframework.data.jpa.repository.support.JpaEntityInformation
import org.springframework.data.jpa.repository.support.SimpleJpaRepository
import org.springframework.data.repository.NoRepositoryBean
import org.springframework.data.repository.findByIdOrNull
import org.springframework.data.repository.query.Param
import org.springframework.stereotype.Repository
import org.springframework.transaction.annotation.Transactional
import java.util.Optional


@NoRepositoryBean
interface BaseRepository<T : BaseEntity> : JpaRepository<T, Long>, JpaSpecificationExecutor<T> {
    fun findByIdAndDeletedFalse(id: Long): T?
    fun trash(id: Long): T?
    fun trashList(ids: List<Long>): List<T?>
    fun findAllNotDeleted(): List<T>
}


class BaseRepositoryImpl<T : BaseEntity>(
    entityInformation: JpaEntityInformation<T, Long>, entityManager: EntityManager
) : SimpleJpaRepository<T, Long>(entityInformation, entityManager), BaseRepository<T> {

    val isNotDeletedSpecification = Specification<T> { root, _, cb -> cb.equal(root.get<Boolean>("deleted"), false) }

    override fun findByIdAndDeletedFalse(id: Long) = findByIdOrNull(id)?.run { if (deleted) null else this }

    @Transactional
    override fun trash(id: Long): T? = findByIdOrNull(id)?.run {
        deleted  = true
        save(this)
    }

    override fun findAllNotDeleted(): List<T> = findAll(isNotDeletedSpecification)
    override fun trashList(ids: List<Long>): List<T?> = ids.map { trash(it) }
}


@Repository
interface AreaRepository: BaseRepository<Area>{
}

@Repository
interface EmployerRepository: BaseRepository<Employer>{}

@Repository
interface VacancyRepository: BaseRepository<Vacancy>{

    fun findByAreaIdAndDeletedFalse(areaId: Long): List<Vacancy>

    @Query("""
        select v from Vacancy v 
        where v.deleted = false 
        and (
            lower(v.name) like lower(concat('%', :keyword, '%')) 
            or lower(v.snippet.requirement) like lower(concat('%', :keyword, '%'))
            or lower(v.snippet.responsibility) like lower(concat('%', :keyword, '%'))
        )
    """)
    fun searchByKeyword(@Param("keyword") keyword: String): List<Vacancy>


    @Query("""
        select v from Vacancy v 
        where v.deleted = false 
        and v.area.id = :areaId
        and (
            lower(v.name) like lower(concat('%', :keyword, '%')) 
            or lower(v.snippet.requirement) like lower(concat('%', :keyword, '%'))
            or lower(v.snippet.responsibility) like lower(concat('%', :keyword, '%'))
        )
    """)
    fun searchByKeywordAndArea(@Param("keyword") keyword: String, @Param("areaId") areaId: Long): List<Vacancy>

}

