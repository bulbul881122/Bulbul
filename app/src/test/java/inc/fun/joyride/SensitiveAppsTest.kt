package inc.`fun`.joyride.skydive

import org.junit.Assert.*
import org.junit.Test

class SensitiveAppsTest {
    @Test fun upiAppsAreSensitive() {
        for (pkg in listOf("com.phonepe.app", "com.google.android.apps.nbu.paisa.user", "net.one97.paytm",
                "in.org.npci.upiapp", "com.fampay.in")) assertTrue(pkg, SensitiveApps.matches(pkg))
    }

    @Test fun banksAndPasswordManagersAreSensitive() {
        for (pkg in listOf("com.snapwork.hdfc", "com.somebank.mobile", "com.x8bit.bitwarden",
                "com.lastpass.lpandroid", "com.google.android.apps.authenticator2",
                "com.google.android.apps.walletnfcrel", "in.example.upibank")) assertTrue(pkg, SensitiveApps.matches(pkg))
    }

    @Test fun debugAndSuffixedBuildsKeepTheirSensitivity() {
        assertTrue(SensitiveApps.matches("com.phonepe.app.debug"))
    }

    @Test fun everydayAppsAreNot() {
        for (pkg in listOf("com.android.settings", "com.android.chrome", "com.google.android.apps.maps",
                "example.app", "inc.fun.joyride", "com.example.groupie")) assertFalse(pkg, SensitiveApps.matches(pkg))
    }

    @Test fun blankOrMissingNamesAreNot() {
        assertFalse(SensitiveApps.matches(null))
        assertFalse(SensitiveApps.matches(""))
    }

    @Test fun sensitiveAppsAreNeverNavigable() {
        assertFalse(navigationAllowed(android.view.accessibility.AccessibilityWindowInfo.TYPE_APPLICATION,
            "com.phonepe.app", null))
    }
}
