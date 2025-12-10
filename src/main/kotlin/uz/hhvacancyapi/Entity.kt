package uz.hhvacancyapi

import jakarta.persistence.Column
import jakarta.persistence.Embeddable
import jakarta.persistence.Embedded
import jakarta.persistence.Entity
import jakarta.persistence.EntityListeners
import jakarta.persistence.FetchType
import jakarta.persistence.Id
import jakarta.persistence.JoinColumn
import jakarta.persistence.ManyToOne
import jakarta.persistence.MappedSuperclass
import jakarta.persistence.Table
import jakarta.persistence.Temporal
import jakarta.persistence.TemporalType
import org.hibernate.annotations.ColumnDefault
import org.springframework.data.annotation.CreatedDate
import org.springframework.data.annotation.LastModifiedDate
import org.springframework.data.jpa.domain.support.AuditingEntityListener
import java.util.Date

@MappedSuperclass
@EntityListeners(AuditingEntityListener::class)
class BaseEntity(
//    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) var id: Long? = null,
    @CreatedDate @Temporal(TemporalType.TIMESTAMP) var createdDate: Date? = null,
    @LastModifiedDate @Temporal(TemporalType.TIMESTAMP) var modifiedDate: Date? = null,
//    @CreatedBy var createdBy: String? = null,
//    @LastModifiedBy var lastModifiedBy: String? = null,
    @Column(nullable = false) @ColumnDefault(value = "false") var deleted: Boolean = false
)


@Entity
@Table(name = "areas")
class Area(
    @Id
    val id: Long,

    val name: String
): BaseEntity()


@Entity
@Table(name = "employers")
class Employer(
    @Id
    val id: Long,

    val name: String
):BaseEntity()

@Embeddable
class Salary(
    @Column(name = "salary_from") var from: Long? = null,
    @Column(name = "salary_to")var to: Long? = null,
    var currency: String? = null
)

@Embeddable
class Snippet(
    var requirement: String? = null,
    var responsibility: String? = null
)

@Entity
@Table(name = "vacancies")
class Vacancy(

    @Id
    var id: Long,

    var name: String,

    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "area_id") var area: Area,

    @Embedded var salary: Salary? = null,

    var internship: Boolean = false,

    var nightShifts: Boolean = false,

    @Embedded var snippet: Snippet? = null,

    @ManyToOne(fetch = FetchType.LAZY) @JoinColumn(name = "employer_id") var employer: Employer,

    var type: String? = null,

    var experience: String? = null,

    var schedule: String? = null,

    var workFormats: String? = null,

    var workingHours: String? = null,

    var workScheduleByDays: String? = null
):BaseEntity()




