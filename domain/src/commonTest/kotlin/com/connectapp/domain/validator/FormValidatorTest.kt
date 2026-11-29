package com.connectapp.domain.validator

import com.connectapp.domain.validator.impl.FormValidatorImpl
import kotlin.test.Test
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class FormValidatorTest {
    private val validator = FormValidatorImpl()

    @Test
    fun acceptsConventionalEmailAddressesIncludingTheRegistrationExample() {
        listOf(
            "manuel@connectapp.es",
            "manuel.alconchel+botiquin@connectapp.es",
            "USER@EXAMPLE.CO.UK"
        ).forEach { assertTrue(validator.isValidEmail(it), it) }
    }

    @Test
    fun rejectsMalformedEmailAddresses() {
        listOf(
            "",
            "manuelconnectapp.es",
            "manuel@@connectapp.es",
            ".manuel@connectapp.es",
            "manuel..alconchel@connectapp.es",
            "manuel@-connectapp.es",
            "manuel@connectapp",
            "manuel@connectapp.e",
            "manuel @connectapp.es"
        ).forEach { assertFalse(validator.isValidEmail(it), it) }
    }
}
