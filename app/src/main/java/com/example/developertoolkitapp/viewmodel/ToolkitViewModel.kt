package com.example.developertoolkitapp.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.developertoolkitapp.model.DevLink
import com.example.developertoolkitapp.model.DevNote
import com.example.developertoolkitapp.model.LinkCategory

class ToolkitViewModel : ViewModel() {

    private var noteId = 0
    private var linkId = 0

    val notes = mutableStateListOf<DevNote>()
    val links = mutableStateListOf<DevLink>()

    fun addNote(text: String) {
        notes.add(DevNote(noteId++, text))
    }

    fun deleteNote(note: DevNote) {
        notes.remove(note)
    }

    fun addLink(title: String, url: String, category: LinkCategory) {
        links.add(DevLink(linkId++, title, url, category))
    }

    fun deleteLink(link: DevLink) {
        links.remove(link)
    }
}
