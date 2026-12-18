package com.google.android.datatransport.runtime.dagger.internal;

import defpackage.h9;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class SetFactory<T> implements Factory<Set<T>> {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class Builder<T> {
    }

    static {
        if (Collections.EMPTY_SET != null) {
            return;
        }
        h9.l("instance cannot be null");
    }

    @Override // javax.inject.Provider
    public final Object get() {
        throw null;
    }
}
