package com.google.firebase.components;

import com.google.firebase.inject.Deferred;
import com.google.firebase.inject.Provider;
import defpackage.h9;
import defpackage.n4;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
class OptionalProvider<T> implements Provider<T>, Deferred<T> {
    public static final h9 c = new h9(18);
    public static final n4 d = new n4(1);
    public h9 a;
    public volatile Provider b;

    @Override // com.google.firebase.inject.Provider
    public final Object get() {
        return this.b.get();
    }
}
