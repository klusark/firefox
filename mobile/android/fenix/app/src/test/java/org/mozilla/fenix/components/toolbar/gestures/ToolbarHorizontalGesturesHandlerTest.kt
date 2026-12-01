/* This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at http://mozilla.org/MPL/2.0/. */

package org.mozilla.fenix.components.toolbar.gestures

import android.app.Activity
import android.graphics.PointF
import android.graphics.Rect
import android.view.View
import androidx.test.ext.junit.runners.AndroidJUnit4
import io.mockk.mockk
import mozilla.components.browser.state.store.BrowserStore
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.mozilla.fenix.components.AppStore
import org.mozilla.fenix.components.appstate.AppState
import org.mozilla.fenix.components.appstate.search.SearchState
import org.robolectric.Robolectric

@RunWith(AndroidJUnit4::class)
class ToolbarHorizontalGesturesHandlerTest {
    private val toolbarRect = Rect(0, 1900, 1080, 2000)
    private val swipeStart = PointF(500f, 1950f)
    private val swipeNext = PointF(700f, 1950f)

    private lateinit var activity: Activity

    @Before
    fun setup() {
        activity = Robolectric.buildActivity(Activity::class.java).setup().get()
    }

    @Test
    fun `GIVEN no search is active WHEN a horizontal swipe starts on the toolbar THEN the gesture is handled`() {
        val handler = createHandler(isSearchActive = false)

        assertTrue(handler.onSwipeStarted(swipeStart, swipeNext))
    }

    @Test
    fun `GIVEN a search is active WHEN a horizontal swipe starts on the toolbar THEN the gesture is not handled`() {
        val handler = createHandler(isSearchActive = true)

        assertFalse(handler.onSwipeStarted(swipeStart, swipeNext))
    }

    @Test
    fun `GIVEN no search is active WHEN a horizontal swipe starts outside the toolbar THEN the gesture is not handled`() {
        val handler = createHandler(isSearchActive = false)

        assertFalse(handler.onSwipeStarted(PointF(500f, 500f), PointF(700f, 500f)))
    }

    private fun createHandler(isSearchActive: Boolean) =
        ToolbarHorizontalGesturesHandler(
            activity = activity,
            contentLayout = View(activity),
            tabPreview = mockk(relaxed = true),
            toolbarLayoutRect = { Rect(toolbarRect) },
            appStore = AppStore(AppState(searchState = SearchState.EMPTY.copy(isSearchActive = isSearchActive))),
            store = BrowserStore(),
            selectTabUseCase = mockk(relaxed = true),
            onSwipeStarted = {},
        )
}
