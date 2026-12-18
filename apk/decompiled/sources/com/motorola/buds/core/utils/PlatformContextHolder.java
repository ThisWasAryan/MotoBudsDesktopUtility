package com.motorola.buds.core.utils;

import android.content.Context;
import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/buds/core/utils/PlatformContextHolder;", "", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class PlatformContextHolder {
    public static volatile Context a;

    public static Context a() {
        Context context = a;
        if (context != null) {
            return context;
        }
        j.m("BudsCore not initialized. Ensure BudsCore.initialize() is called first.");
        return null;
    }
}
