package com.motorola.otalib.platform;

import android.content.Context;
import android.content.ContextWrapper;
import androidx.compose.foundation.layout.WindowInsetsSides;
import java.io.File;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"com/motorola/otalib/platform/PlatformActualsKt$initTestPlatformContext$1", "Landroid/content/ContextWrapper;", "shared-1.03.035_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
public final class PlatformActualsKt$initTestPlatformContext$1 extends ContextWrapper {
    @Override // android.content.ContextWrapper, android.content.Context
    public final File getFilesDir() {
        return null;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final String getPackageName() {
        return "com.motorola.otalib.test";
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Context getApplicationContext() {
        return this;
    }
}
