package reactredux.app

import redux.createStore
import redux.rEnhancer

import reactredux.reducers.State
import reactredux.reducers.rootReducer

import reactredux.entities.Todo

import reactredux.utils.loadTodos
import reactredux.utils.saveTodos

val persistedTodos: Array<Todo>? = loadTodos()

val initialState = State(
    todos = persistedTodos ?: emptyArray()
)

val store = createStore(::rootReducer, initialState, rEnhancer())

fun synchronize() {
    var lastSaved = ""

    store.subscribe {
        console.log(store.getState().todos)
        val todosJson = JSON.stringify(store.getState().todos)

        if (todosJson != lastSaved) {
            saveTodos(todosJson)
            lastSaved = todosJson
        }
    }
}