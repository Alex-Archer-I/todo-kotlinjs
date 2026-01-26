package reactredux.containers

import reactredux.app.store
import react.*
import react.dom.*
import react.dom.html.ReactHTML.p
import react.redux.useSelector
import reactredux.reducers.State
import reactredux.entities.Todo

import reactredux.components.Total

val Statistic = FC<Props> {
    val current = useSelector<State, Array<Todo>> {
        state -> state.todos.filter { !it.completed }.toTypedArray()
    }

    Total{
        this.amount = current.size
    }
}