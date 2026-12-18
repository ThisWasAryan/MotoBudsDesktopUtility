package com.google.firebase.heartbeatinfo;

import android.content.Context;
import com.google.firebase.inject.Provider;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements Provider {
    public final /* synthetic */ Context a;
    public final /* synthetic */ String b;

    public /* synthetic */ b(Context context, String str) {
        this.a = context;
        this.b = str;
    }

    @Override // com.google.firebase.inject.Provider
    public final Object get() {
        return new HeartBeatInfoStorage(this.a, this.b);
    }
}
