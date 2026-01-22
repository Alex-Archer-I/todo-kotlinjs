package reactredux.utils

import kotlinx.browser.localStorage
import reactredux.entities.Todo

fun loadTodos(): Array<Todo>? {
    val raw = localStorage.getItem("todos") ?: return null

    val dynArray: dynamic = runCatching {
        JSON.parse<dynamic>(raw)
    }.getOrNull() ?: return null

    if (js("Array.isArray(dynArray)") as Boolean) {
        console.log(dynArray)
        return dynArray.map { dyn ->
            Todo(
                id = dyn.id_1 as? Int ?: 0,
                text = dyn.text_1 as? String ?: "",
                completed = dyn.completed_1 as? Boolean ?: false
            )
        }
    } else {
        return null
    }
}

fun saveTodos(todos: String) {
    localStorage.setItem("todos", todos)
}