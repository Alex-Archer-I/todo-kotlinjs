package reactredux.components

import react.*
import react.dom.*
import react.dom.html.ReactHTML.p

external interface TotalProps : Props {
    var amount: Int
}

val Total = FC<TotalProps> {props ->
    p {
        +"You have"
    }
    p {
        +props.amount.toString()
    }
    p {
        +"unfinished tasks"
    }

    if (props.amount <= 0) {
        p {
            +"Looks like you have a lot of free time!"
        }
    }
}