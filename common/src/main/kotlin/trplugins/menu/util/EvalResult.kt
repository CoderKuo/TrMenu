package trplugins.menu.util

import taboolib.common.platform.function.console
import taboolib.common5.cint

/**
 * @author Arasple
 * @date 2021/1/31 11:53
 */
class EvalResult(val value: Any? = null, val origin: String? = null) {

    fun asBoolean(def: Boolean = false): Boolean {
        val result: Boolean? = when (value) {
            is Boolean -> value
            is String -> Regexs.parseBoolean(value)
            null -> null
            else -> {
                val stringValue = value.toString()
                if (stringValue == "undefined" || stringValue == "null") null
                else if (def) true
                else Regexs.parseBoolean(stringValue)
            }
        }
        if (result == null && origin != null) {
            console().sendMessage("§c[TrMenu] Unexpected result while trying to get a boolean")
            console().sendMessage("§c[TrMenu] Value:§f $value")
            console().sendMessage("§c[TrMenu] Origin:§f $origin")
        }
        return result ?: def
    }

    fun asString(): String {
        return value.toString()
    }

    fun asInt(def: Int = 0): Int {
        return value?.cint ?: def
    }

    companion object {

        val TRUE = EvalResult(true)

        val FALSE = EvalResult(false)

    }

}
