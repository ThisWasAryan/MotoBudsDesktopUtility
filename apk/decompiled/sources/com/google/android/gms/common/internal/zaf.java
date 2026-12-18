package com.google.android.gms.common.internal;

import android.content.Intent;
import com.google.android.gms.common.api.internal.LifecycleFragment;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class zaf extends zag {
    public final /* synthetic */ Intent f;
    public final /* synthetic */ LifecycleFragment g;

    public zaf(Intent intent, LifecycleFragment lifecycleFragment) {
        this.f = intent;
        this.g = lifecycleFragment;
    }

    @Override // com.google.android.gms.common.internal.zag
    public final void a() {
        Intent intent = this.f;
        if (intent != null) {
            this.g.startActivityForResult(intent, 2);
        }
    }
}
