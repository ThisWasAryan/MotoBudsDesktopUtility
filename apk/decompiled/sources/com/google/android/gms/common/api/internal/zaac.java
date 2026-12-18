package com.google.android.gms.common.api.internal;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class zaac implements OnCompleteListener {
    public final /* synthetic */ TaskCompletionSource f;
    public final /* synthetic */ zaad g;

    public zaac(zaad zaadVar, TaskCompletionSource taskCompletionSource) {
        this.g = zaadVar;
        this.f = taskCompletionSource;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void e(Task task) {
        this.g.b.remove(this.f);
    }
}
