package uz.hhvacancyapi


data class BaseMessage(val code: Int? = null, val message: String? = null) {
    companion object {
        var OK = BaseMessage(0, "OK")
    }
}

data class VacancySearchResponse(
    val items: List<Vacancy>,
    val found: Int
)


data class VacancyDto(
    val id: Long,
    val name: String,
    val area: AreaDto?,
    val employer: EmployerDto?,
    val salary: SalaryDto?,
    val published_at: String,
    val created_at: String,
    val internship: Boolean = false,
    val night_shifts: Boolean = false,
    val snippet: SnippetDto?,
    val type: TypeDto?,
    val experience: ExperienceDto?,
    val schedule: ScheduleDto?,
    val work_format: List<WorkFormatDto>?,
    val working_hours: List<WorkingHoursDto>?,
    val work_schedule_by_days: List<WorkScheduleDaysDto>?
){
    companion object {
        fun toEntity(dto: VacancyDto,areaService: AreaService,employerService: EmployerService): Vacancy {
            return Vacancy(
                id = dto.id,
                name = dto.name,
                area = areaService.findOrCreate(dto.area),
                employer = employerService.findOrCreate(dto.employer),
                salary = dto.salary?.let { Salary(it.from, it.to, it.currency) },
                internship = dto.internship,
                nightShifts = dto.night_shifts,
                snippet = dto.snippet?.let { Snippet(it.requirement, it.responsibility) },
                type = dto.type?.name,
                experience = dto.experience?.name,
                schedule = dto.schedule?.name,
                workFormats = dto.work_format?.joinToString(",") { it.name },
                workingHours = dto.working_hours?.joinToString(",") { it.name },
                workScheduleByDays = dto.work_schedule_by_days?.joinToString(",") { it.name }
            )
        }

    }
}

data class VacancyResponseDto(
    val items: List<VacancyDto>,
    val page: Int,
    val pages: Int,
    val per_page: Int,
    val found: Int
)

data class AreaDto(
    val id: Long,
    val name: String
)

data class EmployerDto(
    val id: Long,
    val name: String
)

data class SalaryDto(
    val from: Long?,
    val to: Long?,
    val currency: String?
)

data class SnippetDto(
    val requirement: String?,
    val responsibility: String?
)

data class TypeDto(
    val name: String
)

data class ExperienceDto(
    val name: String
)

data class ScheduleDto(
    val name: String
)

data class WorkFormatDto(
    val name: String
)

data class WorkingHoursDto(
    val name: String
)

data class WorkScheduleDaysDto(
    val name: String
)
