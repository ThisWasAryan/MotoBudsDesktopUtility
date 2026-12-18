package com.google.android.gms.common.api.internal;

import androidx.annotation.VisibleForTesting;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@VisibleForTesting
final class zaa extends LifecycleCallback {
    public ArrayList f;

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void i() {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = this.f;
            this.f = new ArrayList();
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((Runnable) obj).run();
        }
    }
}
