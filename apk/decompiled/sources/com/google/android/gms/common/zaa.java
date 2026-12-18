package com.google.android.gms.common;

import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zaa implements SuccessContinuation {
    @Override // com.google.android.gms.tasks.SuccessContinuation
    public final Task a(Object obj) {
        Object obj2 = GoogleApiAvailability.c;
        return Tasks.e(null);
    }
}
