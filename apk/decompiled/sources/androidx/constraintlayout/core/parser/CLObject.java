package androidx.constraintlayout.core.parser;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class CLObject extends CLContainer implements Iterable<CLKey> {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class CLObjectIterator implements Iterator {
        public CLObject f;

        @Override // java.util.Iterator
        public final boolean hasNext() {
            this.f.getClass();
            throw null;
        }

        @Override // java.util.Iterator
        public final Object next() {
            this.f.getClass();
            throw null;
        }
    }

    @Override // java.lang.Iterable
    public final Iterator<CLKey> iterator() {
        CLObjectIterator cLObjectIterator = new CLObjectIterator();
        cLObjectIterator.f = this;
        return cLObjectIterator;
    }
}
