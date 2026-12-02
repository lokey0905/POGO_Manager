package app.lokey0905.location.ui

/** Used both before a settings query and immediately before displaying its result. */
internal fun shouldShowLocationAccuracyPrompt(
    promptDisabled: Boolean,
    activityResumed: Boolean,
    activityClosing: Boolean,
    dialogShowing: Boolean
): Boolean = !promptDisabled && activityResumed && !activityClosing && !dialogShowing
