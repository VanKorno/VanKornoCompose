package com.vankorno.vankornocompose.transl

import com.vankorno.vankornocompose.values.LibGlobals2.language
import com.vankorno.vankornohelpers.values.LibLangConst.ENG

typealias Transl = Lazy<Map<String, Lazy<String>>>

/** Use this only for the screen with a language picker, to have everything updated immediately.
*/
fun Transl.translateInFlow(                                                         lang: String
): String {
    val actualLang = TranslUtil().getActuallyUsedLang(lang)
    return defaultToEng(this.value, actualLang)
}

/** The standard translate fun.
 * Use [translateInFlow] for the screen with a language picker.
 */
fun Transl.translate() = translateInFlow(language.value)



private fun defaultToEng(                                         transl: Map<String, Lazy<String>>,
                                                                    lang: String,
) = if (translAbsent(transl, lang))
        transl[ENG]?.value ?: ""
    else
        transl[lang]?.value ?: ""


private fun translAbsent(                                         transl: Map<String, Lazy<String>>,
                                                                    lang: String,
) = transl[lang]?.value.isNullOrEmpty()
