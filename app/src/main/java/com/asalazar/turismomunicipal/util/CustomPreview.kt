package com.asalazar.turismomunicipal.util

import androidx.compose.ui.tooling.preview.Devices
import androidx.compose.ui.tooling.preview.Preview

@Preview(name = "Portrait Phone", device = Devices.PIXEL_4, showBackground = true)
annotation class PhonePreview

@Preview(name = "Portrait Tablet", device = "spec:width=1280dp,height=800dp,orientation=portrait", showBackground = true)
annotation class TabletPreview
