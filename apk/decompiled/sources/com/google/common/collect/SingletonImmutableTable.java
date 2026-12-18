package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
class SingletonImmutableTable<R, C, V> extends ImmutableTable<R, C, V> {
    @Override // com.google.common.collect.ImmutableTable, com.google.common.collect.AbstractTable
    public final /* bridge */ /* synthetic */ Set d() {
        d();
        throw null;
    }

    @Override // com.google.common.collect.ImmutableTable
    /* JADX INFO: renamed from: g */
    public final ImmutableSet d() {
        Preconditions.h(null, "rowKey");
        throw null;
    }

    @Override // com.google.common.collect.ImmutableTable, com.google.common.collect.AbstractTable
    /* JADX INFO: renamed from: h */
    public final ImmutableCollection e() {
        int i = ImmutableSet.h;
        return new SingletonImmutableSet(null);
    }

    @Override // com.google.common.collect.ImmutableTable, com.google.common.collect.Table
    /* JADX INFO: renamed from: j */
    public final ImmutableMap k() {
        CollectPreconditions.a(null, null);
        RegularImmutableMap regularImmutableMapN = RegularImmutableMap.n(1, new Object[]{null, null}, null);
        CollectPreconditions.a(null, regularImmutableMapN);
        return RegularImmutableMap.n(1, new Object[]{null, regularImmutableMapN}, null);
    }

    @Override // com.google.common.collect.Table
    public final int size() {
        return 1;
    }
}
