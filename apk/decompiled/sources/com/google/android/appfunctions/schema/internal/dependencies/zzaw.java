package com.google.android.appfunctions.schema.internal.dependencies;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class zzaw {
    public static final zzaw f;
    public static final zzaw g;
    public static final zzaw h;
    public static final zzaw i;
    public static final /* synthetic */ zzaw[] j;

    /* JADX INFO: Fake field, exist only in values array */
    zzaw EF0;

    static {
        zzaw zzawVar = new zzaw("GET_MEMOIZED_IS_INITIALIZED", 0);
        zzaw zzawVar2 = new zzaw("SET_MEMOIZED_IS_INITIALIZED", 1);
        zzaw zzawVar3 = new zzaw("BUILD_MESSAGE_INFO", 2);
        f = zzawVar3;
        zzaw zzawVar4 = new zzaw("NEW_MUTABLE_INSTANCE", 3);
        g = zzawVar4;
        zzaw zzawVar5 = new zzaw("NEW_BUILDER", 4);
        h = zzawVar5;
        zzaw zzawVar6 = new zzaw("GET_DEFAULT_INSTANCE", 5);
        i = zzawVar6;
        j = new zzaw[]{zzawVar, zzawVar2, zzawVar3, zzawVar4, zzawVar5, zzawVar6, new zzaw("GET_PARSER", 6)};
    }

    public static zzaw[] values() {
        return (zzaw[]) j.clone();
    }
}
