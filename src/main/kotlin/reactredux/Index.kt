package reactredux

import reactredux.app.store
import reactredux.app.synchronize
import reactredux.components.app
import react.dom.render
import react.redux.provider
import kotlinx.browser.document

fun main() {
    synchronize()

    val rootDiv = document.getElementById("root")!!
    render(rootDiv) {
        provider(store) {
            app()
        }
    }
}