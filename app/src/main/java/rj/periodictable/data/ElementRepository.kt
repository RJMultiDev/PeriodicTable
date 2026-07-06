package rj.periodictable.data

object ElementRepository {

    fun getAllElements(): List<Element> = elementsList

    fun getElementByNumber(atomicNumber: Int): Element? =
        elementsList.find { it.atomicNumber == atomicNumber }

    fun getElementsByCategory(category: ElementCategory): List<Element> =
        elementsList.filter { it.category == category }

    fun searchElements(query: String): List<Element> {
        if (query.isBlank()) return emptyList()
        val q = query.lowercase().trim()
        return elementsList.filter { el ->
            el.symbol.lowercase().contains(q) ||
            el.name.lowercase().contains(q) ||
            el.chineseName.contains(q) ||
            el.atomicNumber.toString() == q
        }
    }

    fun getCategories(): List<ElementCategory> =
        ElementCategory.entries.filter { cat ->
            elementsList.any { it.category == cat }
        }
}
