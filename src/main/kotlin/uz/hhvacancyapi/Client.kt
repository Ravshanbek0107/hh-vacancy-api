package uz.hhvacancyapi

import org.springframework.cloud.openfeign.FeignClient
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestParam

@FeignClient(name = "hhClient", url = "https://api.hh.ru")
interface HhClient {

    @GetMapping("/vacancies")
    fun searchVacancies(
        @RequestParam("text") text: String,
        @RequestParam("area") area: Long?,
        @RequestParam("per_page", defaultValue = "10") perPage: Int,
        @RequestParam("page", defaultValue = "0") page: Int
    ): VacancyResponseDto
}
