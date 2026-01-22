package reactredux.utils

import react.ComponentClass
import react.Props
import react.ReactNode
import kotlin.js.*

@JsModule("react-markdown")
@JsNonModule
external val ReactMarkdown: ComponentClass<ReactMarkdownProps>

external interface ReactMarkdownProps : Props {
    var children: String
}