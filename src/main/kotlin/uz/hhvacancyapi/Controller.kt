package uz.hhvacancyapi

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController


@RestController
@RequestMapping("/api/vacancies")
class VacancyController(
    private val vacancyService: VacancyService
) {

    @GetMapping("/area/{areaId}")
    fun getByArea(@PathVariable areaId: Long): VacancySearchResponse {
        return vacancyService.findByArea(areaId)
    }

    @GetMapping("/search/keyword")
    fun searchByKeyword(@RequestParam keyword: String): VacancySearchResponse {
        return vacancyService.searchByKeyword(keyword)
    }

    @GetMapping("/search/filter")
    fun searchByKeywordAndArea(@RequestParam keyword: String, @RequestParam areaId: Long): VacancySearchResponse {
        return vacancyService.searchByKeywordAndArea(keyword, areaId)
    }
}