package rj.periodictable.ui.element

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import rj.periodictable.data.Element
import rj.periodictable.data.ElementRepository

class ElementDetailViewModel(
    savedStateHandle: SavedStateHandle,
) : ViewModel() {

    val atomicNumber: Int = savedStateHandle.get<Int>("atomicNumber") ?: 1
    val element: Element? = ElementRepository.getElementByNumber(atomicNumber)
}
