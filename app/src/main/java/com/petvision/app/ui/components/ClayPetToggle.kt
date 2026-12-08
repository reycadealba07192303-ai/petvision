package com.petvision.app.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.petvision.app.data.model.PetType
import com.petvision.app.ui.theme.PoppinsFontFamily

/**
 * Clay Dog / Cat segmented toggle: inset white track with a raised coloured pebble for
 * the selection. Used by Learn & Pet Care, Eye Care and Health so dog and cat content
 * are shown separately.
 */
@Composable
fun ClayPetToggle(
    selectedPet: PetType,
    onSelect: (PetType) -> Unit,
    modifier: Modifier = Modifier,
    accent: Color = Color(0xFF135496)
) {
    val isDark = MaterialTheme.colorScheme.background.luminance() < 0.5f
    val selectedColor = if (isDark) MaterialTheme.colorScheme.primary else accent
    val selectedTextColor = if (isDark) MaterialTheme.colorScheme.onPrimary else Color.White

    Row(modifier = modifier, horizontalArrangement = Arrangement.Center) {
        Box(modifier = Modifier.clay(shape = ClayDefaults.PillShape, color = MaterialTheme.colorScheme.surface, depth = ClayDepth.Pressed)) {
            Row(modifier = Modifier.padding(5.dp)) {
                listOf(PetType.DOG, PetType.CAT).forEach { pet ->
                    val selected = selectedPet == pet
                    Box(
                        modifier =
                            Modifier
                                .then(
                                    if (selected) {
                                        Modifier.clay(shape = ClayDefaults.PillShape, color = selectedColor, depth = ClayDepth.Soft)
                                    } else {
                                        Modifier.clip(ClayDefaults.PillShape)
                                    }
                                )
                                .selectable(selected = selected, role = Role.Tab, onClick = { onSelect(pet) })
                                .padding(horizontal = 40.dp, vertical = 10.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = pet.displayName,
                            style = TextStyle(fontFamily = PoppinsFontFamily, fontWeight = FontWeight.Bold, fontSize = 15.sp),
                            color = if (selected) selectedTextColor else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            }
        }
    }
}
