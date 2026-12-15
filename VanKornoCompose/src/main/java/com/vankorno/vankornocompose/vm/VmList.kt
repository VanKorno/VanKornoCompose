package com.vankorno.vankornocompose.vm

import androidx.lifecycle.SavedStateHandle


class VmList<T>(                                                 default: List<T> = emptyList(),
                                                                   onSet: ((List<T>)->Unit)? = null,
) : VmValueHolder<List<T>> by VmVal(default, onSet)


class VmSavedList<T>(                                            val ssh: SavedStateHandle,
                                                                 val key: String,
                                                                 default: List<T> = emptyList(),
                                                                   onSet: ((List<T>)->Unit)? = null,
) : VmValueHolder<List<T>> by VmSavedVal(ssh, key, default, onSet)





fun <T> VmValueHolder<List<T>>.add(item: T) { this.value += item }

fun <T> VmValueHolder<List<T>>.add(                                                index: Int,
                                                                                    item: T,
) {
    this.value = this.value.toMutableList().apply { add(index, item) }
}

fun <T> VmValueHolder<List<T>>.addIfAbsent(                                         item: T
): Boolean {
    if (item in this.value) return false
    this.value += item
    return true
}

fun <T> VmValueHolder<List<T>>.addAll(items: Iterable<T>) { this.value += items }

fun <T> VmValueHolder<List<T>>.addAll(vararg items: T) { this.value += items }

fun <T> VmValueHolder<List<T>>.addAll(                                        index: Int,
                                                                              items: Collection<T>,
) {
    this.value = this.value.toMutableList().apply { addAll(index, items) }
}


fun <T> VmValueHolder<List<T>>.remove(item: T) { this.value -= item }

fun <T> VmValueHolder<List<T>>.removeAll(items: Iterable<T>) { this.value -= items.toSet() }

fun <T> VmValueHolder<List<T>>.removeAll(vararg items: T) { this.value -= items.toSet() }

inline fun <T> VmValueHolder<List<T>>.removeAll(                           predicate: (T)->Boolean
) {
    this.value = this.value.filterNot(predicate)
}

fun <T> VmValueHolder<List<T>>.removeAt(                                           index: Int
): T {
    val mutable = this.value.toMutableList()
    val removed = mutable.removeAt(index)
    this.value = mutable
    return removed
}

fun <T> VmValueHolder<List<T>>.removeFirst(): T {
    if (this.value.isEmpty()) throw NoSuchElementException("List is empty.")
    return removeAt(0)
}

fun <T> VmValueHolder<List<T>>.removeFirstOrNull(): T? =
    if (this.value.isEmpty()) null else removeAt(0)

fun <T> VmValueHolder<List<T>>.removeLast(): T {
    if (this.value.isEmpty()) throw NoSuchElementException("List is empty.")
    return removeAt(this.value.lastIndex)
}

fun <T> VmValueHolder<List<T>>.removeLastOrNull(): T? =
    if (this.value.isEmpty()) null else removeAt(this.value.lastIndex)


@JvmName("clearList")
fun <T> VmValueHolder<List<T>>.clear() {
    this.value = emptyList()
}


operator fun <T> VmValueHolder<List<T>>.get(index: Int): T = value[index]

fun <T> VmValueHolder<List<T>>.getOrNull(index: Int): T? = value.getOrNull(index)

operator fun <T> VmValueHolder<List<T>>.set(                                       index: Int,
                                                                                    item: T,
) {
    this.value = this.value.toMutableList().apply { set(index, item) }
}

operator fun <T> VmValueHolder<List<T>>.contains(item: T): Boolean = item in value

val <T> VmValueHolder<List<T>>.size: Int get() = value.size

fun <T> VmValueHolder<List<T>>.isEmpty(): Boolean = value.isEmpty()

fun <T> VmValueHolder<List<T>>.isNotEmpty(): Boolean = value.isNotEmpty()


inline fun <T> VmValueHolder<List<T>>.updateAt(                                    index: Int,
                                                                                   block: (T)->T,
) {
    val mutable = this.value.toMutableList()
    mutable[index] = block(mutable[index])
    this.value = mutable
}

fun <T> VmValueHolder<List<T>>.replace(                                          oldItem: T,
                                                                                 newItem: T,
) {
    val index = this.value.indexOf(oldItem)
    if (index != -1) set(index, newItem)
}

inline fun <T> VmValueHolder<List<T>>.replaceAll(                              transform: (T)->T
) {
    this.value = this.value.map(transform)
}

inline fun <T> VmValueHolder<List<T>>.replaceIf(                           predicate: (T)->Boolean,
                                                                           transform: (T)->T,
) {
    this.value = this.value.map { if (predicate(it)) transform(it) else it }
}

fun <T> VmValueHolder<List<T>>.toggle(                                              item: T
) {
    this.value = if (item in this.value) this.value - item else this.value + item
}

fun <T> VmValueHolder<List<T>>.move(                                           fromIndex: Int,
                                                                                 toIndex: Int,
) {
    if (fromIndex == toIndex) return
    val mutable = this.value.toMutableList()
    val item = mutable.removeAt(fromIndex)
    mutable.add(toIndex, item)
    this.value = mutable
}

fun <T> VmValueHolder<List<T>>.swap(                                              indexA: Int,
                                                                                  indexB: Int,
) {
    if (indexA == indexB) return
    val mutable = this.value.toMutableList()
    val temp = mutable[indexA]
    mutable[indexA] = mutable[indexB]
    mutable[indexB] = temp
    this.value = mutable
}

fun <T> VmValueHolder<List<T>>.distinct() {
    this.value = this.value.distinct()
}

fun <T : Comparable<T>> VmValueHolder<List<T>>.sort() {
    this.value = this.value.sorted()
}

fun <T : Comparable<T>> VmValueHolder<List<T>>.sortDescending() {
    this.value = this.value.sortedDescending()
}

inline fun <T, R : Comparable<R>> VmValueHolder<List<T>>.sortBy(    crossinline selector: (T)->R?
) {
    this.value = this.value.sortedBy(selector)
}

inline fun <T> VmValueHolder<List<T>>.mutate(                        block: MutableList<T>.()->Unit
) {
    this.value = this.value.toMutableList().apply(block)
}
