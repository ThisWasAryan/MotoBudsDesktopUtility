package com.google.common.cache;

import com.google.common.annotations.GwtIncompatible;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@ElementTypesAreNonnullByDefault
@GwtIncompatible
interface ReferenceEntry<K, V> {
    ReferenceEntry a();

    LocalCache.ValueReference b();

    int c();

    ReferenceEntry d();

    void e(LocalCache.ValueReference valueReference);

    Object getKey();

    long h();

    void i(long j);

    ReferenceEntry j();

    long k();

    void l(long j);

    ReferenceEntry m();

    void n(ReferenceEntry referenceEntry);

    void o(ReferenceEntry referenceEntry);

    void p(ReferenceEntry referenceEntry);

    void q(ReferenceEntry referenceEntry);

    ReferenceEntry r();
}
