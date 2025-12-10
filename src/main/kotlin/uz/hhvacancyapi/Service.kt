package uz.hhvacancyapi

import jakarta.transaction.Transactional
import org.springframework.stereotype.Service




interface AreaService {
    fun findOrCreate(dto: AreaDto?): Area
}

@Service
class AreaServiceImpl(
    private val areaRepository: AreaRepository
) : AreaService {

    @Transactional
    override fun findOrCreate(dto: AreaDto?): Area {
        if (dto == null) throw AreaNotNullException()
        val exist = areaRepository.findByIdAndDeletedFalse(dto.id)
        return exist ?: areaRepository.save(Area(id = dto.id, name = dto.name))
    }
}


interface EmployerService {
    fun findOrCreate(dto: EmployerDto?): Employer
}

@Service
class EmployerServiceImpl(
    private val employerRepository: EmployerRepository
) : EmployerService {

    @Transactional
    override fun findOrCreate(dto: EmployerDto?): Employer {
        if (dto == null) throw EmployerNotNullException()
        val exist = employerRepository.findByIdAndDeletedFalse(dto.id)
        return exist ?: employerRepository.save(Employer(id = dto.id, name = dto.name))
    }
}









interface VacancyService {
    fun saveOrUpdate(dto: VacancyDto)
    fun saveAll(dtos: List<VacancyDto>)
    fun findByArea(areaId: Long): VacancySearchResponse
    fun searchByKeyword(keyword: String): VacancySearchResponse
    fun searchByKeywordAndArea(keyword: String, areaId: Long): VacancySearchResponse
}

@Service
class VacancyServiceImpl(
    private val vacancyRepository: VacancyRepository,
    private val areaService: AreaService,
    private val employerService: EmployerService
) : VacancyService {

    @Transactional
    override fun saveOrUpdate(dto: VacancyDto) {
        val vacancyEntity = VacancyDto.toEntity(dto, areaService, employerService)

        val exist = vacancyRepository.findByIdAndDeletedFalse(vacancyEntity.id)

        if (exist != null) {
            exist.apply {
                name = vacancyEntity.name
                area = vacancyEntity.area
                employer = vacancyEntity.employer
                salary = vacancyEntity.salary
                internship = vacancyEntity.internship
                nightShifts = vacancyEntity.nightShifts
                snippet = vacancyEntity.snippet
                type = vacancyEntity.type
                experience = vacancyEntity.experience
                schedule = vacancyEntity.schedule
                workFormats = vacancyEntity.workFormats
                workingHours = vacancyEntity.workingHours
                workScheduleByDays = vacancyEntity.workScheduleByDays
            }.let { vacancyRepository.save(it) }
        } else {
            vacancyRepository.save(vacancyEntity)
        }
    }

    @Transactional
    override fun saveAll(dtos: List<VacancyDto>) {
        dtos.forEach { saveOrUpdate(it) }
    }

    override fun findByArea(areaId: Long): VacancySearchResponse {
        val items = vacancyRepository.findAllNotDeleted().filter { it.area.id == areaId }
        if (items.isEmpty()) throw VacancyNotFoundException()
        return VacancySearchResponse(items,items.size)
    }

    override fun searchByKeyword(keyword: String): VacancySearchResponse {
        val items = vacancyRepository.searchByKeyword(keyword)
        if (items.isEmpty()) throw VacancyNotFoundException()
        return VacancySearchResponse(items,items.size)
    }

    override fun searchByKeywordAndArea(keyword: String, areaId: Long): VacancySearchResponse {
        val items = vacancyRepository.searchByKeywordAndArea(keyword, areaId)
        if (items.isEmpty()) throw VacancyNotFoundException()
        return VacancySearchResponse(items,items.size)
    }
}