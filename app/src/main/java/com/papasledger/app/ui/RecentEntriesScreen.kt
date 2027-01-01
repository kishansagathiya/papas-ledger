package com.papasledger.app.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.papasledger.app.R
import com.papasledger.domain.GujaratiReadBack
import com.papasledger.domain.LedgerEntry
import java.time.format.DateTimeFormatter

private val ScreenBackground = Color(0xFFF7F2E8)
private val Ink = Color(0xFF1C1915)
private val MutedInk = Color(0xFF5C564C)
private val Rule = Color(0xFFD9D0C2)

private val dateFormatter: DateTimeFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy")

@Composable
fun RecentEntriesScreen(entries: List<LedgerEntry>) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(ScreenBackground)
            .padding(horizontal = 20.dp, vertical = 28.dp),
    ) {
        Text(
            text = stringResource(R.string.recent_entries_title),
            color = Ink,
            fontSize = 36.sp,
            fontWeight = FontWeight.Bold,
            lineHeight = 44.sp,
        )
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(top = 20.dp),
            contentPadding = PaddingValues(bottom = 32.dp),
            verticalArrangement = Arrangement.spacedBy(0.dp),
        ) {
            items(entries, key = { it.id }) { entry ->
                EntryRow(entry)
                HorizontalDivider(color = Rule, thickness = 1.dp)
            }
        }
    }
}

@Composable
private fun EntryRow(entry: LedgerEntry) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 18.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Text(
            text = GujaratiReadBack.listLine(entry),
            color = Ink,
            fontSize = 28.sp,
            fontWeight = FontWeight.SemiBold,
            lineHeight = 36.sp,
        )
        Text(
            text = entry.date.format(dateFormatter),
            color = MutedInk,
            fontSize = 20.sp,
            style = MaterialTheme.typography.bodyLarge,
        )
    }
}
