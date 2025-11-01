@file:Suppress("DEPRECATION")

package com.ramparshad.touchappui.AppUi

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.ramparshad.touchappui.data.postData

@Composable
fun HomeScreen(modifier: Modifier = Modifier) {

    Box(modifier = Modifier.fillMaxSize()) {
        Scaffold(
            topBar = { TouchTopBar() },
            containerColor = Color.Transparent
        ) { padding ->
            LazyColumn(
                modifier = modifier
                    .padding(padding)
                    .fillMaxSize()
                    .background(Color.White)
            ) {
                item { StorySection() }
                items(postData) { post ->
                    PostSection(post)
                }
                item {
                    Spacer(modifier = Modifier.height(100.dp))
                }
            }
        }

        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .fillMaxWidth()
        ) {
            TouchBottomBar()
        }
    }
}



