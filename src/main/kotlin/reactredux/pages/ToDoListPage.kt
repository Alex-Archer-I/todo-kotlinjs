package reactredux.pages

import reactredux.components.filters
import reactredux.containers.addTodo
import reactredux.containers.visibleTodoList
import reactredux.containers.Statistic
import react.RBuilder
import react.dom.br
import react.router.dom.NavLink
import ringui.*
import reactredux.utils.ReactMarkdown

fun RBuilder.toDoListPage() {

    Grid {
        Row {
            attrs { center = RowPosition.xs }

            Col {
                attrs {
                    xs = 10
                    md = 8
                    lg = 5
                }

                Island {
                    IslandHeader {
                        attrs.border = true

                        Heading {
                            +"Todo app sample"
                        }
                    }
                    IslandContent {
                        addTodo {}
                        filters()
                        visibleTodoList {}
                        Statistic()
                        br {}
                        NavLink {
                            attrs.to = "/"
                            +"Go back"
                        }
                    }
                }
            }
        }
    }
}