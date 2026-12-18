package androidx.arch.core.internal;

import androidx.annotation.RestrictTo;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public class SafeIterableMap<K, V> implements Iterable<Map.Entry<K, V>> {
    public Entry f;
    public Entry g;
    public final WeakHashMap h = new WeakHashMap();
    public int i = 0;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class AscendingIterator<K, V> extends ListIterator<K, V> {
        @Override // androidx.arch.core.internal.SafeIterableMap.ListIterator
        public final Entry b(Entry entry) {
            return entry.i;
        }

        @Override // androidx.arch.core.internal.SafeIterableMap.ListIterator
        public final Entry c(Entry entry) {
            return entry.h;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class DescendingIterator<K, V> extends ListIterator<K, V> {
        @Override // androidx.arch.core.internal.SafeIterableMap.ListIterator
        public final Entry b(Entry entry) {
            return entry.h;
        }

        @Override // androidx.arch.core.internal.SafeIterableMap.ListIterator
        public final Entry c(Entry entry) {
            return entry.i;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class Entry<K, V> implements Map.Entry<K, V> {
        public final Object f;
        public final Object g;
        public Entry h;
        public Entry i;

        public Entry(Object obj, Object obj2) {
            this.f = obj;
            this.g = obj2;
        }

        @Override // java.util.Map.Entry
        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof Entry)) {
                return false;
            }
            Entry entry = (Entry) obj;
            return this.f.equals(entry.f) && this.g.equals(entry.g);
        }

        @Override // java.util.Map.Entry
        public final Object getKey() {
            return this.f;
        }

        @Override // java.util.Map.Entry
        public final Object getValue() {
            return this.g;
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            return this.g.hashCode() ^ this.f.hashCode();
        }

        @Override // java.util.Map.Entry
        public final Object setValue(Object obj) {
            throw new UnsupportedOperationException("An entry modification is not supported");
        }

        public final String toString() {
            return this.f + "=" + this.g;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RestrictTo
    public class IteratorWithAdditions extends SupportRemove<K, V> implements Iterator<Map.Entry<K, V>> {
        public Entry f;
        public boolean g = true;

        public IteratorWithAdditions() {
        }

        @Override // androidx.arch.core.internal.SafeIterableMap.SupportRemove
        public final void a(Entry entry) {
            Entry entry2 = this.f;
            if (entry == entry2) {
                Entry entry3 = entry2.i;
                this.f = entry3;
                this.g = entry3 == null;
            }
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.g) {
                return SafeIterableMap.this.f != null;
            }
            Entry entry = this.f;
            return (entry == null || entry.h == null) ? false : true;
        }

        @Override // java.util.Iterator
        public final Object next() {
            if (this.g) {
                this.g = false;
                this.f = SafeIterableMap.this.f;
            } else {
                Entry entry = this.f;
                this.f = entry != null ? entry.h : null;
            }
            return this.f;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static abstract class ListIterator<K, V> extends SupportRemove<K, V> implements Iterator<Map.Entry<K, V>> {
        public Entry f;
        public Entry g;

        public ListIterator(Entry entry, Entry entry2) {
            this.f = entry2;
            this.g = entry;
        }

        @Override // androidx.arch.core.internal.SafeIterableMap.SupportRemove
        public final void a(Entry entry) {
            Entry entryC = null;
            if (this.f == entry && entry == this.g) {
                this.g = null;
                this.f = null;
            }
            Entry entry2 = this.f;
            if (entry2 == entry) {
                this.f = b(entry2);
            }
            Entry entry3 = this.g;
            if (entry3 == entry) {
                Entry entry4 = this.f;
                if (entry3 != entry4 && entry4 != null) {
                    entryC = c(entry3);
                }
                this.g = entryC;
            }
        }

        public abstract Entry b(Entry entry);

        public abstract Entry c(Entry entry);

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.g != null;
        }

        @Override // java.util.Iterator
        public final Object next() {
            Entry entry = this.g;
            Entry entry2 = this.f;
            this.g = (entry == entry2 || entry2 == null) ? null : c(entry);
            return entry;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @RestrictTo
    public static abstract class SupportRemove<K, V> {
        public abstract void a(Entry entry);
    }

    public Entry b(Object obj) {
        Entry entry = this.f;
        while (entry != null && !entry.f.equals(obj)) {
            entry = entry.h;
        }
        return entry;
    }

    public Object c(Object obj, Object obj2) {
        Entry entryB = b(obj);
        if (entryB != null) {
            return entryB.g;
        }
        Entry entry = new Entry(obj, obj2);
        this.i++;
        Entry entry2 = this.g;
        if (entry2 == null) {
            this.f = entry;
            this.g = entry;
            return null;
        }
        entry2.h = entry;
        entry.i = entry2;
        this.g = entry;
        return null;
    }

    public final Iterator descendingIterator() {
        DescendingIterator descendingIterator = new DescendingIterator(this.g, this.f);
        this.h.put(descendingIterator, Boolean.FALSE);
        return descendingIterator;
    }

    public Object e(Object obj) {
        Entry entryB = b(obj);
        if (entryB == null) {
            return null;
        }
        this.i--;
        WeakHashMap weakHashMap = this.h;
        if (!weakHashMap.isEmpty()) {
            Iterator<K> it = weakHashMap.keySet().iterator();
            while (it.hasNext()) {
                ((SupportRemove) it.next()).a(entryB);
            }
        }
        Entry entry = entryB.i;
        Entry entry2 = entryB.h;
        if (entry != null) {
            entry.h = entry2;
        } else {
            this.f = entry2;
        }
        Entry entry3 = entryB.h;
        if (entry3 != null) {
            entry3.i = entry;
        } else {
            this.g = entry;
        }
        entryB.h = null;
        entryB.i = null;
        return entryB.g;
    }

    public final boolean equals(Object obj) {
        ListIterator listIterator;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SafeIterableMap)) {
            return false;
        }
        SafeIterableMap safeIterableMap = (SafeIterableMap) obj;
        if (this.i != safeIterableMap.i) {
            return false;
        }
        Iterator it = iterator();
        Iterator it2 = safeIterableMap.iterator();
        while (true) {
            listIterator = (ListIterator) it;
            if (!listIterator.hasNext()) {
                break;
            }
            ListIterator listIterator2 = (ListIterator) it2;
            if (!listIterator2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) listIterator.next();
            Object next = listIterator2.next();
            if ((entry == null && next != null) || (entry != null && !entry.equals(next))) {
                return false;
            }
        }
        return (listIterator.hasNext() || ((ListIterator) it2).hasNext()) ? false : true;
    }

    public final int hashCode() {
        Iterator it = iterator();
        int iHashCode = 0;
        while (true) {
            ListIterator listIterator = (ListIterator) it;
            if (!listIterator.hasNext()) {
                return iHashCode;
            }
            iHashCode += ((Map.Entry) listIterator.next()).hashCode();
        }
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        AscendingIterator ascendingIterator = new AscendingIterator(this.f, this.g);
        this.h.put(ascendingIterator, Boolean.FALSE);
        return ascendingIterator;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        Iterator it = iterator();
        while (true) {
            ListIterator listIterator = (ListIterator) it;
            if (!listIterator.hasNext()) {
                sb.append("]");
                return sb.toString();
            }
            sb.append(((Map.Entry) listIterator.next()).toString());
            if (listIterator.hasNext()) {
                sb.append(", ");
            }
        }
    }
}
