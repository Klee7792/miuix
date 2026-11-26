// Copyright 2026, compose-miuix-ui contributors
// SPDX-License-Identifier: Apache-2.0

package component

import LocalNavigator
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import i18n.LocalStrings
import i18n.Str
import navigation.Route
import top.yukonga.miuix.kmp.basic.CardDefaults
import top.yukonga.miuix.kmp.basic.SmallTitle
import top.yukonga.miuix.kmp.nav.transition.NavTransitionCorners
import top.yukonga.miuix.kmp.nav.transition.navTransitionSource
import top.yukonga.miuix.kmp.preference.ArrowPreference
import top.yukonga.miuix.kmp.theme.MiuixTheme
import kotlin.random.Random

fun LazyListScope.otherPageSection() {
    item(key = "otherTitle") {
        val s = LocalStrings.current
        SmallTitle(text = s[Str.Other])
    }
    groupedCardItems(
        keyPrefix = "other",
        outerTopPadding = 0.dp,
        outerBottomPadding = 0.dp,
        items = listOf(
            CardItem("navigationTest") {
                val s = LocalStrings.current
                val navigator = LocalNavigator.current
                val destination = Route.Navigation(rememberSaveable { Random.nextLong().toString() })
                ArrowPreference(
                    title = s[Str.NavigationTest],
                    summary = s[Str.NavigateToANavigationPage],
                    modifier = Modifier.navTransitionSource(
                        destination,
                        containerColor = MiuixTheme.colorScheme.surfaceContainer,
                        corners = NavTransitionCorners(CardDefaults.CornerRadius, CardDefaults.CornerRadius, 0.dp, 0.dp),
                        sourceKey = "navigationTest",
                    ),
                    onClick = { navigator.push(destination) },
                )
            },
            CardItem("multiScaffoldTest") {
                val s = LocalStrings.current
                val navigator = LocalNavigator.current
                ArrowPreference(
                    title = s[Str.MultiScaffoldTest2],
                    summary = s[Str.NavigateToAMultiScaffoldPage],
                    modifier = Modifier.navTransitionSource(Route.MultiScaffold, containerColor = MiuixTheme.colorScheme.surfaceContainer, cornerRadius = 0.dp, sourceKey = "multiScaffoldTest"),
                    onClick = { navigator.push(Route.MultiScaffold) },
                )
            },
            CardItem("nestedNavTest") {
                val s = LocalStrings.current
                val navigator = LocalNavigator.current
                ArrowPreference(
                    title = s[Str.NestedNavigationTest],
                    summary = s[Str.ANavDisplayNestedInsideAnEntry],
                    modifier = Modifier.navTransitionSource(Route.NestedNav, containerColor = MiuixTheme.colorScheme.surfaceContainer, cornerRadius = 0.dp, sourceKey = "nestedNavTest"),
                    onClick = { navigator.push(Route.NestedNav) },
                )
            },
            CardItem("overscrollLoadMoreTest") {
                val s = LocalStrings.current
                val navigator = LocalNavigator.current
                ArrowPreference(
                    title = s[Str.OverscrollLoadMoreTest],
                    summary = s[Str.FlingToTheBottomThenFlingAgain],
                    modifier = Modifier.navTransitionSource(
                        Route.OverscrollLoadMore,
                        containerColor = MiuixTheme.colorScheme.surfaceContainer,
                        corners = NavTransitionCorners(0.dp, 0.dp, CardDefaults.CornerRadius, CardDefaults.CornerRadius),
                        sourceKey = "overscrollLoadMoreTest",
                    ),
                    onClick = { navigator.push(Route.OverscrollLoadMore) },
                )
            },
        ),
    )
}
