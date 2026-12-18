package com.google.gson.internal;

import defpackage.h9;
import defpackage.j;
import defpackage.y5;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final class LinkedTreeMap<K, V> extends AbstractMap<K, V> implements Serializable {
    public static final Comparator n = new AnonymousClass1();
    public final boolean g;
    public Node h;
    public final Node k;
    public EntrySet l;
    public KeySet m;
    public int i = 0;
    public int j = 0;
    public final Comparator f = n;

    /* JADX INFO: renamed from: com.google.gson.internal.LinkedTreeMap$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass1 implements Comparator<Comparable> {
        @Override // java.util.Comparator
        public final int compare(Comparable comparable, Comparable comparable2) {
            return comparable.compareTo(comparable2);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class EntrySet extends AbstractSet<Map.Entry<K, V>> {

        /* JADX INFO: renamed from: com.google.gson.internal.LinkedTreeMap$EntrySet$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        class AnonymousClass1 extends LinkedTreeMap<Object, Object>.LinkedTreeMapIterator<Map.Entry<Object, Object>> {
        }

        public EntrySet() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            LinkedTreeMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            Node nodeA;
            if (obj instanceof Map.Entry) {
                LinkedTreeMap linkedTreeMap = LinkedTreeMap.this;
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Node node = null;
                if (key != null) {
                    try {
                        nodeA = linkedTreeMap.a(key, false);
                    } catch (ClassCastException unused) {
                        nodeA = null;
                    }
                } else {
                    nodeA = null;
                }
                if (nodeA != null && Objects.equals(nodeA.m, entry.getValue())) {
                    node = nodeA;
                }
                if (node != null) {
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator iterator() {
            return new AnonymousClass1();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            Node nodeA;
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                LinkedTreeMap linkedTreeMap = LinkedTreeMap.this;
                Node node = null;
                if (key != null) {
                    try {
                        nodeA = linkedTreeMap.a(key, false);
                    } catch (ClassCastException unused) {
                        nodeA = null;
                    }
                } else {
                    nodeA = null;
                }
                if (nodeA != null && Objects.equals(nodeA.m, entry.getValue())) {
                    node = nodeA;
                }
                if (node != null) {
                    linkedTreeMap.c(node, true);
                    return true;
                }
            }
            return false;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return LinkedTreeMap.this.i;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public final class KeySet extends AbstractSet<K> {

        /* JADX INFO: renamed from: com.google.gson.internal.LinkedTreeMap$KeySet$1, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        class AnonymousClass1 extends LinkedTreeMap<Object, Object>.LinkedTreeMapIterator<Object> {
            @Override // com.google.gson.internal.LinkedTreeMap.LinkedTreeMapIterator, java.util.Iterator
            public final Object next() {
                return a().k;
            }
        }

        public KeySet() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final void clear() {
            LinkedTreeMap.this.clear();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            return LinkedTreeMap.this.containsKey(obj);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator iterator() {
            return new AnonymousClass1();
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            LinkedTreeMap linkedTreeMap = LinkedTreeMap.this;
            Node nodeA = null;
            if (obj != null) {
                try {
                    nodeA = linkedTreeMap.a(obj, false);
                } catch (ClassCastException unused) {
                }
            }
            if (nodeA != null) {
                linkedTreeMap.c(nodeA, true);
            }
            return nodeA != null;
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public final int size() {
            return LinkedTreeMap.this.i;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public abstract class LinkedTreeMapIterator<T> implements Iterator<T> {
        public Node f;
        public Node g = null;
        public int h;

        public LinkedTreeMapIterator() {
            this.f = LinkedTreeMap.this.k.i;
            this.h = LinkedTreeMap.this.j;
        }

        public final Node a() {
            Node node = this.f;
            LinkedTreeMap linkedTreeMap = LinkedTreeMap.this;
            if (node == linkedTreeMap.k) {
                y5.n();
                return null;
            }
            if (linkedTreeMap.j != this.h) {
                j.b();
                return null;
            }
            this.f = node.i;
            this.g = node;
            return node;
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            return this.f != LinkedTreeMap.this.k;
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
            LinkedTreeMap linkedTreeMap = LinkedTreeMap.this;
            linkedTreeMap.c(node, true);
            this.g = null;
            this.h = linkedTreeMap.j;
        }
    }

    public LinkedTreeMap(boolean z) {
        this.g = z;
        this.k = new Node(z);
    }

    public final Node a(Object obj, boolean z) {
        int iCompareTo;
        Node node;
        Node node2 = this.h;
        Comparator comparator = n;
        Comparator comparator2 = this.f;
        if (node2 != null) {
            Comparable comparable = comparator2 == comparator ? (Comparable) obj : null;
            while (true) {
                Object obj2 = node2.k;
                iCompareTo = comparable != null ? comparable.compareTo(obj2) : comparator2.compare(obj, obj2);
                if (iCompareTo == 0) {
                    return node2;
                }
                Node node3 = iCompareTo < 0 ? node2.g : node2.h;
                if (node3 == null) {
                    break;
                }
                node2 = node3;
            }
        } else {
            iCompareTo = 0;
        }
        Node node4 = node2;
        if (!z) {
            return null;
        }
        Node node5 = this.k;
        if (node4 != null) {
            node = new Node(this.g, node4, obj, node5, node5.j);
            if (iCompareTo < 0) {
                node4.g = node;
            } else {
                node4.h = node;
            }
            b(node4, true);
        } else {
            if (comparator2 == comparator && !(obj instanceof Comparable)) {
                throw new ClassCastException(obj.getClass().getName().concat(" is not Comparable"));
            }
            node = new Node(this.g, node4, obj, node5, node5.j);
            this.h = node;
        }
        this.i++;
        this.j++;
        return node;
    }

    public final void b(Node node, boolean z) {
        while (node != null) {
            Node node2 = node.g;
            Node node3 = node.h;
            int i = node2 != null ? node2.n : 0;
            int i2 = node3 != null ? node3.n : 0;
            int i3 = i - i2;
            if (i3 == -2) {
                Node node4 = node3.g;
                Node node5 = node3.h;
                int i4 = (node4 != null ? node4.n : 0) - (node5 != null ? node5.n : 0);
                if (i4 == -1 || (i4 == 0 && !z)) {
                    e(node);
                } else {
                    f(node3);
                    e(node);
                }
                if (z) {
                    return;
                }
            } else if (i3 == 2) {
                Node node6 = node2.g;
                Node node7 = node2.h;
                int i5 = (node6 != null ? node6.n : 0) - (node7 != null ? node7.n : 0);
                if (i5 == 1 || (i5 == 0 && !z)) {
                    f(node);
                } else {
                    e(node2);
                    f(node);
                }
                if (z) {
                    return;
                }
            } else if (i3 == 0) {
                node.n = i + 1;
                if (z) {
                    return;
                }
            } else {
                node.n = Math.max(i, i2) + 1;
                if (!z) {
                    return;
                }
            }
            node = node.f;
        }
    }

    public final void c(Node node, boolean z) {
        Node node2;
        Node node3;
        int i;
        if (z) {
            Node node4 = node.j;
            node4.i = node.i;
            node.i.j = node4;
        }
        Node node5 = node.g;
        Node node6 = node.h;
        Node node7 = node.f;
        int i2 = 0;
        if (node5 == null || node6 == null) {
            if (node5 != null) {
                d(node, node5);
                node.g = null;
            } else if (node6 != null) {
                d(node, node6);
                node.h = null;
            } else {
                d(node, null);
            }
            b(node7, false);
            this.i--;
            this.j++;
            return;
        }
        if (node5.n > node6.n) {
            Node node8 = node5.h;
            while (true) {
                Node node9 = node8;
                node3 = node5;
                node5 = node9;
                if (node5 == null) {
                    break;
                } else {
                    node8 = node5.h;
                }
            }
        } else {
            Node node10 = node6.g;
            while (true) {
                node2 = node6;
                node6 = node10;
                if (node6 == null) {
                    break;
                } else {
                    node10 = node6.g;
                }
            }
            node3 = node2;
        }
        c(node3, false);
        Node node11 = node.g;
        if (node11 != null) {
            i = node11.n;
            node3.g = node11;
            node11.f = node3;
            node.g = null;
        } else {
            i = 0;
        }
        Node node12 = node.h;
        if (node12 != null) {
            i2 = node12.n;
            node3.h = node12;
            node12.f = node3;
            node.h = null;
        }
        node3.n = Math.max(i, i2) + 1;
        d(node, node3);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        this.h = null;
        this.i = 0;
        this.j++;
        Node node = this.k;
        node.j = node;
        node.i = node;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Node nodeA = null;
        if (obj != null) {
            try {
                nodeA = a(obj, false);
            } catch (ClassCastException unused) {
            }
        }
        return nodeA != null;
    }

    public final void d(Node node, Node node2) {
        Node node3 = node.f;
        node.f = null;
        if (node2 != null) {
            node2.f = node3;
        }
        if (node3 == null) {
            this.h = node2;
        } else if (node3.g == node) {
            node3.g = node2;
        } else {
            node3.h = node2;
        }
    }

    public final void e(Node node) {
        Node node2 = node.g;
        Node node3 = node.h;
        Node node4 = node3.g;
        Node node5 = node3.h;
        node.h = node4;
        if (node4 != null) {
            node4.f = node;
        }
        d(node, node3);
        node3.g = node;
        node.f = node3;
        int iMax = Math.max(node2 != null ? node2.n : 0, node4 != null ? node4.n : 0) + 1;
        node.n = iMax;
        node3.n = Math.max(iMax, node5 != null ? node5.n : 0) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        EntrySet entrySet = this.l;
        if (entrySet != null) {
            return entrySet;
        }
        EntrySet entrySet2 = new EntrySet();
        this.l = entrySet2;
        return entrySet2;
    }

    public final void f(Node node) {
        Node node2 = node.g;
        Node node3 = node.h;
        Node node4 = node2.g;
        Node node5 = node2.h;
        node.g = node5;
        if (node5 != null) {
            node5.f = node;
        }
        d(node, node2);
        node2.h = node;
        node.f = node2;
        int iMax = Math.max(node3 != null ? node3.n : 0, node5 != null ? node5.n : 0) + 1;
        node.n = iMax;
        node2.n = Math.max(iMax, node4 != null ? node4.n : 0) + 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Node nodeA;
        if (obj != null) {
            try {
                nodeA = a(obj, false);
            } catch (ClassCastException unused) {
                nodeA = null;
            }
        } else {
            nodeA = null;
        }
        if (nodeA != null) {
            return nodeA.m;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        KeySet keySet = this.m;
        if (keySet != null) {
            return keySet;
        }
        KeySet keySet2 = new KeySet();
        this.m = keySet2;
        return keySet2;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object put(Object obj, Object obj2) {
        if (obj == null) {
            h9.l("key == null");
            return null;
        }
        if (obj2 == null && !this.g) {
            h9.l("value == null");
            return null;
        }
        Node nodeA = a(obj, true);
        Object obj3 = nodeA.m;
        nodeA.m = obj2;
        return obj3;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Node nodeA;
        if (obj != null) {
            try {
                nodeA = a(obj, false);
            } catch (ClassCastException unused) {
                nodeA = null;
            }
        } else {
            nodeA = null;
        }
        if (nodeA != null) {
            c(nodeA, true);
        }
        if (nodeA != null) {
            return nodeA.m;
        }
        return null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        return this.i;
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class Node<K, V> implements Map.Entry<K, V> {
        public Node f;
        public Node g;
        public Node h;
        public Node i;
        public Node j;
        public final Object k;
        public final boolean l;
        public Object m;
        public int n;

        public Node(boolean z, Node node, Object obj, Node node2, Node node3) {
            this.f = node;
            this.k = obj;
            this.l = z;
            this.n = 1;
            this.i = node2;
            this.j = node3;
            node3.i = this;
            node2.j = this;
        }

        @Override // java.util.Map.Entry
        public final boolean equals(Object obj) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object obj2 = this.k;
                if (obj2 != null ? obj2.equals(entry.getKey()) : entry.getKey() == null) {
                    Object obj3 = this.m;
                    if (obj3 == null) {
                        if (entry.getValue() == null) {
                            return true;
                        }
                    } else if (obj3.equals(entry.getValue())) {
                        return true;
                    }
                }
            }
            return false;
        }

        @Override // java.util.Map.Entry
        public final Object getKey() {
            return this.k;
        }

        @Override // java.util.Map.Entry
        public final Object getValue() {
            return this.m;
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            Object obj = this.k;
            int iHashCode = obj == null ? 0 : obj.hashCode();
            Object obj2 = this.m;
            return iHashCode ^ (obj2 != null ? obj2.hashCode() : 0);
        }

        @Override // java.util.Map.Entry
        public final Object setValue(Object obj) {
            if (obj == null && !this.l) {
                h9.l("value == null");
                return null;
            }
            Object obj2 = this.m;
            this.m = obj;
            return obj2;
        }

        public final String toString() {
            return this.k + "=" + this.m;
        }

        public Node(boolean z) {
            this.k = null;
            this.l = z;
            this.j = this;
            this.i = this;
        }
    }
}
