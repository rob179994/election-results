package io.studios.freshman

enum class Party {
    CONSERVATIVE_PARTY,
    LABOUR_PARTY,
    REFORM_UK,
    LIBERAL_DEMOCRATS,
    GREEN_PARTY,
    INDEPENDENT,
    SNP;

    companion object {

        fun fromCode(code: String): Party = when (code) {
            "C" -> CONSERVATIVE_PARTY
            "L" -> LABOUR_PARTY
            "RUK" -> REFORM_UK
            "LD" -> REFORM_UK
            "G" -> GREEN_PARTY
            "Ind" -> INDEPENDENT
            "SNP" -> SNP
            else -> throw IllegalArgumentException("unknown party code: $code")
        }

    }
}