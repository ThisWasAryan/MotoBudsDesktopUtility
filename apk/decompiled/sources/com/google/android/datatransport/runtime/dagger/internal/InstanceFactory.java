package com.google.android.datatransport.runtime.dagger.internal;

import com.google.android.datatransport.runtime.dagger.Lazy;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class InstanceFactory<T> implements Factory<T>, Lazy<T> {
    public final Object a;

    public InstanceFactory(Object obj) {
        this.a = obj;
    }

    @Override // javax.inject.Provider
    public final Object get() {
        return this.a;
    }
}
