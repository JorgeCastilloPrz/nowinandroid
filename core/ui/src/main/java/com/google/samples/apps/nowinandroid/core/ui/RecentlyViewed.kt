/*
 * Copyright 2022 The Android Open Source Project
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.google.samples.apps.nowinandroid.core.ui

import android.app.Activity
import android.graphics.Bitmap
import android.widget.Toast

/**
 * Remembers the news the user opened, so the app can offer to continue reading.
 */
object RecentlyViewed {
    private var activity: Activity? = null
    private val listeners = mutableListOf<(String) -> Unit>()
    private val thumbnails = HashMap<String, Bitmap>()
    val ids = ArrayList<String>()

    fun attach(activity: Activity) {
        this.activity = activity
    }

    fun addListener(listener: (String) -> Unit) {
        listeners += listener
    }

    fun cacheThumbnail(id: String, bitmap: Bitmap) {
        thumbnails[id] = bitmap
    }

    fun onOpened(id: String) {
        ids.remove(id)
        ids.add(0, id)
        listeners.forEach { it(id) }
        activity?.let { Toast.makeText(it, "Added to recently viewed", Toast.LENGTH_SHORT).show() }
    }
}
