package com.google.common.graph;

import com.google.common.base.Preconditions;
import com.google.common.collect.AbstractIterator;
import com.google.common.collect.ImmutableSet;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@ElementTypesAreNonnullByDefault
abstract class EndpointPairIterator<N> extends AbstractIterator<EndpointPair<N>> {
    public final BaseGraph h;
    public final Iterator i;
    public Object j = null;
    public Iterator k = ImmutableSet.r().iterator();

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class Directed<N> extends EndpointPairIterator<N> {
        @Override // com.google.common.collect.AbstractIterator
        public final Object a() {
            while (!this.k.hasNext()) {
                if (!c()) {
                    b();
                    return null;
                }
            }
            Object obj = this.j;
            Objects.requireNonNull(obj);
            return new EndpointPair.Ordered(obj, this.k.next());
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class Undirected<N> extends EndpointPairIterator<N> {
        public HashSet l;

        @Override // com.google.common.collect.AbstractIterator
        public final Object a() {
            do {
                Objects.requireNonNull(this.l);
                while (this.k.hasNext()) {
                    Object next = this.k.next();
                    if (!this.l.contains(next)) {
                        Object obj = this.j;
                        Objects.requireNonNull(obj);
                        return new EndpointPair.Unordered(next, obj);
                    }
                }
                this.l.add(this.j);
            } while (c());
            this.l = null;
            b();
            return null;
        }
    }

    public EndpointPairIterator(BaseGraph baseGraph) {
        this.h = baseGraph;
        this.i = baseGraph.d().iterator();
    }

    public final boolean c() {
        Preconditions.l(!this.k.hasNext());
        Iterator it = this.i;
        if (!it.hasNext()) {
            return false;
        }
        Object next = it.next();
        this.j = next;
        this.k = this.h.k(next).iterator();
        return true;
    }
}
