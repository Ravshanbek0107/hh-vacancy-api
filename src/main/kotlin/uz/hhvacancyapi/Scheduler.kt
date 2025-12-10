package uz.hhvacancyapi

import org.springframework.stereotype.Component
import org.springframework.scheduling.annotation.Scheduled
import org.springframework.transaction.annotation.Transactional

@Component
class VacancySchedulerService(
    private val hhClient: HhClient,
    private val vacancyService: VacancyService
) {

    @Scheduled(fixedDelay = 10 * 60 * 1000,initialDelay = 15000)
    @Transactional
    fun scheduledTask() {
        importVacancy()
    }

    private fun importVacancy() {
        val country = CountryCode.UZBEKISTAN
        val keywords = Keywords.getAllKeywords()
        println("Import starting...")
        for (keyword in keywords) {
            println(keyword)
            Thread.sleep(2000)
            try {
                for (page in 0..2) {
                    val response = hhClient.searchVacancies(
                        text = keyword,
                        area = country.id,
                        perPage = 20,
                        page = page
                    )

                    if (response.items.isNotEmpty()) {
                        vacancyService.saveAll(response.items)
                    }

                    Thread.sleep(1000) //har bitta page uchun kutish

                }
                Thread.sleep(2000) //har bitta keyword uchun kutsh
            } catch (e: Exception) {
                println(e.message)
                Thread.sleep(2000) //har bitta keyword uchun kutsh
            }

        }
        println("Import finishing!")
    }
}