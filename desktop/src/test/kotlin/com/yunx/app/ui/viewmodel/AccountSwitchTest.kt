package com.yunx.app.ui.viewmodel

import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class AccountSwitchTest {

    private val platforms = List(10) { null as String? }

    @Test
    fun detectsSwitchBetweenTwoLoggedInAccounts() {
        val previous = platforms.toMutableList().apply { this[0] = "quark" }
        val current = platforms.toMutableList().apply { this[0] = "quark-abc123" }
        assertEquals(setOf(0), detectAccountSwitches(previous, current))
    }

    @Test
    fun ignoresStartupFillFromNull() {
        val current = platforms.toMutableList().apply { this[0] = "quark" }
        assertTrue(detectAccountSwitches(platforms, current).isEmpty())
    }

    @Test
    fun ignoresLogout() {
        val previous = platforms.toMutableList().apply { this[0] = "quark" }
        assertTrue(detectAccountSwitches(previous, platforms).isEmpty())
    }

    @Test
    fun ignoresSameIdOverwriteOnRelogin() {
        val previous = platforms.toMutableList().apply { this[0] = "quark" }
        val current = platforms.toMutableList().apply { this[0] = "quark" }
        assertTrue(detectAccountSwitches(previous, current).isEmpty())
    }

    @Test
    fun reportsEverySwitchedPlatformIndependently() {
        val previous = platforms.toMutableList().apply {
            this[0] = "quark"
            this[3] = "baidu"
        }
        val current = platforms.toMutableList().apply {
            this[0] = "quark-2"
            this[3] = "baidu-2"
            this[5] = "pan123"   // 原本未登录，新登录不算切换
        }
        assertEquals(setOf(0, 3), detectAccountSwitches(previous, current))
    }

    @Test
    fun handlesShorterPreviousList() {
        val current = listOf<String?>("quark", "uc")
        assertTrue(detectAccountSwitches(emptyList(), current).isEmpty())
    }
}
