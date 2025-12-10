package uz.hhvacancyapi

enum class ErrorCode(val code: Int) {
    AREA_CANNNOT_BE_NULL(200),
    EMPLOYER_CANNOT_BE_NULL(201),
    VACANCY_NOT_FOUND(202)

}


enum class Keywords(val keyword: String) {
    JAVA("Java"),
    PYTHON("Python"),
    KOTLIN("Kotlin");

    companion object {
        fun getAllKeywords(): List<String> = Keywords.entries.map { it.keyword }
    }
}

enum class CountryCode(val id: Long) {
    UZBEKISTAN(97)
}