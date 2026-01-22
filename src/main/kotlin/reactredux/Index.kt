package reactredux

import reactredux.utils.loadTodos
import reactredux.utils.saveTodos
import reactredux.entities.Todo
import reactredux.components.app
import reactredux.reducers.State
import react.dom.render
import react.redux.provider
import redux.createStore
import redux.rEnhancer
import kotlinx.browser.document
import reactredux.reducers.rootReducer

val persistedTodos: Array<Todo>? = loadTodos()

val initialState = State(
    todos = persistedTodos ?: emptyArray()
)

val store = createStore(::rootReducer, initialState, rEnhancer())

fun main() {
    var lastSaved = ""

    store.subscribe {
        console.log(store.getState().todos)
        val todosJson = JSON.stringify(store.getState().todos)

        if (todosJson != lastSaved) {
            saveTodos(todosJson)
            lastSaved = todosJson
        }
    }

    val rootDiv = document.getElementById("root")!!
    render(rootDiv) {
        provider(store) {
            app()
        }
    }
}