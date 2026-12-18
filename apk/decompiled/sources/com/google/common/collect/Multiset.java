package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.Collection;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public interface Multiset<E> extends Collection<E> {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public interface Entry<E> {
        Object a();

        int getCount();
    }

    int N1(Object obj);

    int Q0(Object obj);

    int T0(int i, Object obj);

    int add(int i, Object obj);

    boolean b0(int i, Object obj);

    Set d();

    Set entrySet();

    boolean equals(Object obj);

    int hashCode();
}
