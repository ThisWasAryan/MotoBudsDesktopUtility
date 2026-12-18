package com.motorola.motobuds.ui.dialog;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import java.lang.ref.WeakReference;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/ui/dialog/AdaptiveDialogManager;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class AdaptiveDialogManager {
    public static WeakReference a;
    public static WeakReference b;

    public static AdaptiveAlertDialog a() {
        WeakReference weakReference = a;
        if (weakReference != null) {
            return (AdaptiveAlertDialog) weakReference.get();
        }
        return null;
    }
}
