package app.lokey0905.location.ui

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class LocationAccuracyPromptPolicyTest {
    @Test
    fun activeActivityWithoutDialogCanShowPrompt() {
        assertTrue(shouldShowLocationAccuracyPrompt(false, true, false, false))
    }

    @Test
    fun repeatedResumeCannotStackAnExistingDialog() {
        repeat(5) {
            assertFalse(shouldShowLocationAccuracyPrompt(false, true, false, true))
        }
    }

    @Test
    fun delayedResultDoesNotOpenOverAnotherActivityOrAfterDestruction() {
        assertFalse(shouldShowLocationAccuracyPrompt(false, false, false, false))
        assertFalse(shouldShowLocationAccuracyPrompt(false, true, true, false))
    }

    @Test
    fun doNotShowAgainBlocksResultsEvenIfTheRequestStartedEarlier() {
        assertFalse(shouldShowLocationAccuracyPrompt(true, true, false, false))
    }

    @Test
    fun dismissAllowsANewCheckOnALaterResume() {
        assertFalse(shouldShowLocationAccuracyPrompt(false, true, false, true))
        assertTrue(shouldShowLocationAccuracyPrompt(false, true, false, false))
    }
}
