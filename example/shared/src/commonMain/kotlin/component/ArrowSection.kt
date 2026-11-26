// Copyright 2025, compose-miuix-ui contributors
// SPDX-License-Identifier: Apache-2.0

package component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.text.input.InputTransformation
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.maxLengthReject
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import i18n.LocalStrings
import i18n.Str
import top.yukonga.miuix.kmp.basic.ButtonDefaults
import top.yukonga.miuix.kmp.basic.Card
import top.yukonga.miuix.kmp.basic.Icon
import top.yukonga.miuix.kmp.basic.SmallTitle
import top.yukonga.miuix.kmp.basic.Text
import top.yukonga.miuix.kmp.basic.TextButton
import top.yukonga.miuix.kmp.basic.TextField
import top.yukonga.miuix.kmp.icon.MiuixIcons
import top.yukonga.miuix.kmp.icon.extended.Contacts
import top.yukonga.miuix.kmp.overlay.OverlayDialog
import top.yukonga.miuix.kmp.preference.ArrowPreference
import top.yukonga.miuix.kmp.preference.SliderPreference
import top.yukonga.miuix.kmp.theme.MiuixTheme

fun LazyListScope.arrowSection() {
    item(key = "arrow") {
        val s = LocalStrings.current
        var volume by remember { mutableFloatStateOf(0.5f) }
        val showVolumeDialog = rememberSaveable { mutableStateOf(false) }
        val volumeDialogHoldDown = rememberSaveable { mutableStateOf(false) }

        SmallTitle(text = s[Str.Arrow])
        Card(
            modifier = Modifier
                .padding(horizontal = 12.dp)
                .padding(bottom = 12.dp),
        ) {
            ArrowPreference(
                title = s[Str.Arrow],
                startAction = {
                    Box(
                        modifier = Modifier.padding(end = 8.dp),
                    ) {
                        Icon(
                            imageVector = MiuixIcons.Contacts,
                            contentDescription = s[Str.Personal],
                            tint = MiuixTheme.colorScheme.onBackground,
                        )
                    }
                },
                endActions = {
                    Text(
                        text = s[Str.End],
                        fontSize = MiuixTheme.textStyles.body2.fontSize,
                        color = MiuixTheme.colorScheme.onSurfaceVariantActions,
                    )
                },
                onClick = {},
            )
            SliderPreference(
                title = s[Str.Volume],
                valueText = "${(volume * 100).toInt()}%",
                value = volume,
                onValueChange = { volume = it },
                onClick = {
                    showVolumeDialog.value = true
                    volumeDialogHoldDown.value = true
                },
                holdDownState = volumeDialogHoldDown.value,
            )
            ArrowPreference(
                title = s[Str.DisabledArrow],
                endActions = {
                    Text(
                        text = s[Str.End],
                        fontSize = MiuixTheme.textStyles.body2.fontSize,
                        color = MiuixTheme.colorScheme.disabledOnSecondaryVariant,
                    )
                },
                enabled = false,
            )
        }

        SliderDialog(
            show = showVolumeDialog.value,
            volumeState = { volume },
            onVolumeChange = { volume = it },
            onDismissRequest = {
                showVolumeDialog.value = false
                volumeDialogHoldDown.value = false
            },
        )
    }
}

@Composable
private fun SliderDialog(
    show: Boolean,
    volumeState: () -> Float,
    onVolumeChange: (Float) -> Unit,
    onDismissRequest: () -> Unit,
) {
    val s = LocalStrings.current
    OverlayDialog(
        show = show,
        title = s[Str.AdjustVolume],
        summary = s[Str.Enter0100],
        onDismissRequest = onDismissRequest,
        content = {
            val textState = rememberTextFieldState(
                initialText = ((volumeState() * 100).toInt()).toString(),
            )
            TextField(
                state = textState,
                modifier = Modifier.padding(bottom = 16.dp),
                lineLimits = TextFieldLineLimits.SingleLine,
                inputTransformation = InputTransformation {
                    val digits = asCharSequence().filter { it.isDigit() }
                    val clamped = digits.take(3).toString().toIntOrNull()?.coerceIn(0, 100)?.toString() ?: ""
                    if (asCharSequence().toString() != clamped) {
                        replace(0, length, clamped)
                    }
                }.maxLengthReject(3),
            )
            Row(horizontalArrangement = Arrangement.SpaceBetween) {
                TextButton(
                    text = s[Str.Cancel],
                    onClick = onDismissRequest,
                    modifier = Modifier.weight(1f),
                )
                Spacer(Modifier.width(20.dp))
                TextButton(
                    text = s[Str.Confirm],
                    onClick = {
                        val parsed = textState.text.toString().toIntOrNull()
                        val clamped = parsed?.coerceIn(0, 100) ?: ((volumeState() * 100).toInt())
                        onVolumeChange(clamped / 100f)
                        onDismissRequest()
                    },
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.textButtonColorsPrimary(),
                )
            }
        },
    )
}
