package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public final class BoundType {
    public static final BoundType f;
    public static final BoundType g;
    public static final /* synthetic */ BoundType[] h;

    static {
        BoundType boundType = new BoundType("OPEN", 0);
        f = boundType;
        BoundType boundType2 = new BoundType("CLOSED", 1);
        g = boundType2;
        h = new BoundType[]{boundType, boundType2};
    }

    public static BoundType a(boolean z) {
        return z ? g : f;
    }

    public static BoundType valueOf(String str) {
        return (BoundType) Enum.valueOf(BoundType.class, str);
    }

    public static BoundType[] values() {
        return (BoundType[]) h.clone();
    }
}
