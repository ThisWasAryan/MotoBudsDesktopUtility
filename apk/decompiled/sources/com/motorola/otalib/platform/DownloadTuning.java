package com.motorola.otalib.platform;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/otalib/platform/DownloadTuning;", "", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
public final class DownloadTuning {
    public static int a(long j) {
        int i;
        if (j < 10485760) {
            return 1;
        }
        if (j < 33554432) {
            i = 4;
        } else {
            i = j <= 104857600 ? 8 : 16;
        }
        int i2 = (int) ((j + 524287) / 524288);
        if (i > i2) {
            i = i2;
        }
        return RangesKt.c(i, 2, 16);
    }
}
