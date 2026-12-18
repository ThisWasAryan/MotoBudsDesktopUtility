package com.google.common.hash;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@ElementTypesAreNonnullByDefault
final class LongAdder extends Striped64 implements Serializable, LongAddable {
    @Override // java.lang.Number
    public final double doubleValue() {
        return this.f;
    }

    @Override // java.lang.Number
    public final float floatValue() {
        return this.f;
    }

    @Override // java.lang.Number
    public final int intValue() {
        return (int) this.f;
    }

    @Override // java.lang.Number
    public final long longValue() {
        return this.f;
    }

    public final String toString() {
        return Long.toString(this.f);
    }
}
