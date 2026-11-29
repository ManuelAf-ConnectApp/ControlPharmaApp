package com.connectapp.domain.validator.impl

import com.connectapp.domain.validator.FormValidator

class FormValidatorImpl : FormValidator {
    override fun isValidEmail(email: String): Boolean {
        if (email.isEmpty() || email.any(Char::isWhitespace)) return false

        val atIndex = email.indexOf('@')
        if (atIndex <= 0 || atIndex != email.lastIndexOf('@') || atIndex == email.lastIndex) return false

        val localPart = email.substring(0, atIndex)
        val domain = email.substring(atIndex + 1)
        if (
            localPart.length > MAX_LOCAL_PART_LENGTH ||
            localPart.startsWith('.') ||
            localPart.endsWith('.') ||
            ".." in localPart ||
            !localPart.all(::isAllowedLocalPartCharacter)
        ) return false

        val labels = domain.split('.')
        return labels.size >= 2 &&
            labels.all(::isValidDomainLabel) &&
            labels.last().length >= MIN_TOP_LEVEL_DOMAIN_LENGTH &&
            labels.last().all(Char::isLetter)
    }

    private fun isAllowedLocalPartCharacter(character: Char): Boolean =
        character.isLetterOrDigit() || character in LOCAL_PART_SPECIAL_CHARACTERS

    private fun isValidDomainLabel(label: String): Boolean =
        label.isNotEmpty() &&
            label.length <= MAX_DOMAIN_LABEL_LENGTH &&
            !label.startsWith('-') &&
            !label.endsWith('-') &&
            label.all { it.isLetterOrDigit() || it == '-' }

    private companion object {
        const val MAX_LOCAL_PART_LENGTH = 64
        const val MAX_DOMAIN_LABEL_LENGTH = 63
        const val MIN_TOP_LEVEL_DOMAIN_LENGTH = 2
        const val LOCAL_PART_SPECIAL_CHARACTERS = ".!#$%&'*+/=?^_`{|}~-"
    }

    override fun isValidPassword(password: String): Boolean {
        return password.length >= 8
    }
}
