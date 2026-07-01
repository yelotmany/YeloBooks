package com.example.yelobooks.ui.utils

import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.SemanticsPropertyKey
import androidx.compose.ui.semantics.SemanticsPropertyReceiver


// must live in main, since production sets it
val IconImageKey = SemanticsPropertyKey<ImageVector>("IconImage")
var SemanticsPropertyReceiver.iconImage by IconImageKey