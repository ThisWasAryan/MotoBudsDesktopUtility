package com.google.android.gms.tasks;

import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@KeepForSdk
public class NativeOnCompleteListener implements OnCompleteListener<Object> {
    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void e(Task task) {
        Object objI;
        String message;
        Exception excH;
        if (task.m()) {
            objI = task.i();
            message = null;
        } else if (task.k() || (excH = task.h()) == null) {
            objI = null;
            message = null;
        } else {
            message = excH.getMessage();
            objI = null;
        }
        nativeOnComplete(0L, objI, task.m(), task.k(), message);
    }

    @KeepForSdk
    public native void nativeOnComplete(long j, @Nullable Object obj, boolean z, boolean z2, @Nullable String str);
}
