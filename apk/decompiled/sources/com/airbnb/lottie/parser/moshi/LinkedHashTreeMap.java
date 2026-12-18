package com.airbnb.lottie.parser.moshi;

import defpackage.j;
import defpackage.y5;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
final class LinkedHashTreeMap<K, V> extends AbstractMap<K, V> implements Serializable {
    public int f;
    public int g;

    /* JADX INFO: renamed from: com.airbnb.lottie.parser.moshi.LinkedHashTreeMap$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass1 implements Comparator<Comparable> {
        @Override // java.util.Comparator
        public final int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class AvlBuilder<K, V> {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class AvlIterator<K, V> {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public final class EntrySet extends AbstractSet<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: com.airbnb.lottie.parser.moshi.LinkedHashTreeMap$EntrySet$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        class AnonymousClass1 extends LinkedHashTreeMap<Object, Object>.LinkedTreeMapIterator<Map.Entry<Object, Object>> {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            throw null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            Object key;
            if (!(obj instanceof Map.Entry) || (key = ((Map.Entry) obj).getKey()) == null) {
                return false;
            }
            try {
                key.hashCode();
                throw null;
            } catch (ClassCastException unused) {
                return false;
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator iterator() {
            new AnonymousClass1();
            throw null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            Object key;
            if ((obj instanceof Map.Entry) && (key = ((Map.Entry) obj).getKey()) != null) {
                try {
                    key.hashCode();
                    throw null;
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            throw null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public final class KeySet extends AbstractSet<K> {

        /* JADX INFO: renamed from: com.airbnb.lottie.parser.moshi.LinkedHashTreeMap$KeySet$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        class AnonymousClass1 extends LinkedHashTreeMap<Object, Object>.LinkedTreeMapIterator<Object> {
            @Override // com.airbnb.lottie.parser.moshi.LinkedHashTreeMap.LinkedTreeMapIterator, java.util.Iterator
            public final Object next() {
                a();
                throw null;
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            throw null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            throw null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator iterator() {
            new AnonymousClass1();
            throw null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            if (obj == null) {
                return false;
            }
            try {
                obj.hashCode();
                throw null;
            } catch (ClassCastException unused) {
                return false;
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            throw null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public abstract class LinkedTreeMapIterator<T> implements Iterator<T> {
        public Node f;
        public Node g;
        public int h;

        public LinkedTreeMapIterator() {
            throw null;
        }

        public final Node a() {
            Node node = this.f;
            if (node == null) {
                y5.n();
                return null;
            }
            if (LinkedHashTreeMap.this.g != this.h) {
                j.b();
                return null;
            }
            this.f = node.i;
            this.g = node;
            return node;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f != null;
        }

        @Override // java.util.Iterator
        public Object next() {
            return a();
        }

        @Override // java.util.Iterator
        public final void remove() {
            Node node = this.g;
            if (node == null) {
                throw new IllegalStateException();
            }
            LinkedHashTreeMap linkedHashTreeMap = LinkedHashTreeMap.this;
            linkedHashTreeMap.a(node, true);
            this.g = null;
            this.h = linkedHashTreeMap.g;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class Node<K, V> implements Map.Entry<K, V> {
        public Node f;
        public Node g;
        public Node h;
        public Node i;
        public Node j;
        public Object k;
        public int l;

        @Override // java.util.Map.Entry
        public final boolean equals(Object obj) {
            if (obj instanceof Map.Entry) {
                throw null;
            }
            return false;
        }

        @Override // java.util.Map.Entry
        public final Object getKey() {
            throw null;
        }

        @Override // java.util.Map.Entry
        public final Object getValue() {
            return this.k;
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            throw null;
        }

        @Override // java.util.Map.Entry
        public final Object setValue(Object obj) {
            Object obj2 = this.k;
            this.k = obj;
            return obj2;
        }

        public final String toString() {
            throw null;
        }
    }

    public final void a(Node node, boolean z) {
        Node node2;
        Node node3;
        int i;
        if (z) {
            Node node4 = node.j;
            node4.i = node.i;
            node.i.j = node4;
            node.j = null;
            node.i = null;
        }
        Node node5 = node.g;
        Node node6 = node.h;
        int i2 = 0;
        if (node5 != null && node6 != null) {
            if (node5.l > node6.l) {
                Node node7 = node5.h;
                while (true) {
                    Node node8 = node7;
                    node3 = node5;
                    node5 = node8;
                    if (node5 == null) {
                        break;
                    } else {
                        node7 = node5.h;
                    }
                }
            } else {
                Node node9 = node6.g;
                while (true) {
                    node2 = node6;
                    node6 = node9;
                    if (node6 == null) {
                        break;
                    } else {
                        node9 = node6.g;
                    }
                }
                node3 = node2;
            }
            a(node3, false);
            Node node10 = node.g;
            if (node10 != null) {
                i = node10.l;
                node3.g = node10;
                node10.f = node3;
                node.g = null;
            } else {
                i = 0;
            }
            Node node11 = node.h;
            if (node11 != null) {
                i2 = node11.l;
                node3.h = node11;
                node11.f = node3;
                node.h = null;
            }
            node3.l = Math.max(i, i2) + 1;
            b(node, node3);
            return;
        }
        if (node5 != null) {
            b(node, node5);
            node.g = null;
        } else if (node6 != null) {
            b(node, node6);
            node.h = null;
        } else {
            b(node, null);
        }
        for (Node node12 = node.f; node12 != null; node12 = node12.f) {
            Node node13 = node12.g;
            Node node14 = node12.h;
            int i3 = node13 != null ? node13.l : 0;
            int i4 = node14 != null ? node14.l : 0;
            int i5 = i3 - i4;
            if (i5 == -2) {
                Node node15 = node14.g;
                Node node16 = node14.h;
                int i6 = (node15 != null ? node15.l : 0) - (node16 != null ? node16.l : 0);
                if (i6 == -1 || i6 == 0) {
                    c(node12);
                } else {
                    d(node14);
                    c(node12);
                }
            } else if (i5 != 2) {
                if (i5 != 0) {
                    node12.l = Math.max(i3, i4) + 1;
                    break;
                }
                node12.l = i3 + 1;
            } else {
                Node node17 = node13.g;
                Node node18 = node13.h;
                int i7 = (node17 != null ? node17.l : 0) - (node18 != null ? node18.l : 0);
                if (i7 == 1 || i7 == 0) {
                    d(node12);
                } else {
                    c(node13);
                    d(node12);
                }
            }
        }
        this.f--;
        this.g++;
    }

    public final void b(Node node, Node node2) {
        Node node3 = node.f;
        node.f = null;
        if (node2 != null) {
            node2.f = node3;
        }
        if (node3 == null) {
            throw null;
        }
        if (node3.g == node) {
            node3.g = node2;
        } else {
            node3.h = node2;
        }
    }

    public final void c(Node node) {
        Node node2 = node.g;
        Node node3 = node.h;
        Node node4 = node3.g;
        Node node5 = node3.h;
        node.h = node4;
        if (node4 != null) {
            node4.f = node;
        }
        b(node, node3);
        node3.g = node;
        node.f = node3;
        int iMax = Math.max(node2 != null ? node2.l : 0, node4 != null ? node4.l : 0) + 1;
        node.l = iMax;
        node3.l = Math.max(iMax, node5 != null ? node5.l : 0) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        Arrays.fill((Object[]) null, (Object) null);
        this.f = 0;
        this.g++;
        throw null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        if (obj == null) {
            return false;
        }
        try {
            obj.hashCode();
            throw null;
        } catch (ClassCastException unused) {
            return false;
        }
    }

    public final void d(Node node) {
        Node node2 = node.g;
        Node node3 = node.h;
        Node node4 = node2.g;
        Node node5 = node2.h;
        node.g = node5;
        if (node5 != null) {
            node5.f = node;
        }
        b(node, node2);
        node2.h = node;
        node.f = node2;
        int iMax = Math.max(node3 != null ? node3.l : 0, node5 != null ? node5.l : 0) + 1;
        node.l = iMax;
        node2.l = Math.max(iMax, node4 != null ? node4.l : 0) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        if (obj != null) {
            try {
                obj.hashCode();
                throw null;
            } catch (ClassCastException unused) {
            }
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        if (obj == null) {
            throw new NullPointerException("key == null");
        }
        obj.hashCode();
        throw null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        if (obj != null) {
            try {
                obj.hashCode();
                throw null;
            } catch (ClassCastException unused) {
            }
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.f;
    }
}
