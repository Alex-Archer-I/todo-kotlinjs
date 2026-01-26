package reactredux.containers

import reactredux.app.store
import kotlinx.html.*
import kotlinx.html.js.*
import kotlinx.html.ButtonType
import kotlinx.html.js.onSubmitFunction
import org.w3c.dom.HTMLInputElement
import react.*
import react.dom.div
import react.dom.form
import react.redux.rConnect
import reactredux.actions.AddTodo
import redux.WrapperAction
import ringui.*

@JsExport
class AddTodo(props: Props) : RComponent<Props, State>(props) {
    private val inputRef = createRef<HTMLInputElement>()
    override fun RBuilder.render() {
        div {
            form {
                attrs.onSubmitFunction = { event ->
                    event.preventDefault()
                    inputRef.current!!.let {
                        if (it.value.trim().isNotEmpty()) {
                            store.dispatch(AddTodo(it.value))
                            it.value = ""
                        }
                    }
                }
                Row {
                    attrs.baseline = RowPosition.xs
                    attrs.center = RowPosition.xs
                    Col {
                        Input {
                            attrs.inputRef = inputRef
                            attrs {
                                size = "L"
                                label = "Task name"
                                multiline = true
                            }
                        }
                    }
                    Col {
                        Button {
                            attrs.asDynamic().type = ButtonType.submit
                            +"Add Todo"
                        }
                    }
                }
            }
        }
    }
}

val addTodo: ComponentClass<Props> =
        rConnect<AddTodo, WrapperAction>()(
                reactredux.containers.AddTodo::class.js.unsafeCast<ComponentClass<Props>>()
        )
