package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.VisibleForTesting;
import com.google.common.base.Function;
import java.io.Serializable;
import java.util.Collection;
import java.util.Comparator;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.NavigableSet;
import java.util.Queue;
import java.util.RandomAccess;
import java.util.Set;
import java.util.SortedMap;
import java.util.SortedSet;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class Synchronized {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class SynchronizedAsMap<K, V> extends SynchronizedMap<K, Collection<V>> {
        public transient Set k;
        public transient Collection l;

        @Override // com.google.common.collect.Synchronized.SynchronizedMap, java.util.Map
        public final boolean containsValue(Object obj) {
            return values().contains(obj);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMap, java.util.Map
        public final Set entrySet() {
            Set set;
            synchronized (this.g) {
                try {
                    if (this.k == null) {
                        this.k = new SynchronizedAsMapEntries(((Map) this.f).entrySet(), this.g);
                    }
                    set = this.k;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return set;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMap, java.util.Map
        public final Object get(Object obj) {
            Collection collectionA;
            synchronized (this.g) {
                Collection collection = (Collection) super.get(obj);
                collectionA = collection == null ? null : Synchronized.a(this.g, collection);
            }
            return collectionA;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMap, java.util.Map
        public final Collection values() {
            Collection collection;
            synchronized (this.g) {
                try {
                    if (this.l == null) {
                        this.l = new SynchronizedAsMapValues(((Map) this.f).values(), this.g);
                    }
                    collection = this.l;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return collection;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class SynchronizedAsMapValues<V> extends SynchronizedCollection<Collection<V>> {
        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator iterator() {
            return new TransformedIterator<Collection<Object>, Collection<Object>>(super.iterator()) { // from class: com.google.common.collect.Synchronized.SynchronizedAsMapValues.1
                @Override // com.google.common.collect.TransformedIterator
                public final Object a(Object obj) {
                    return Synchronized.a(SynchronizedAsMapValues.this.g, (Collection) obj);
                }
            };
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @VisibleForTesting
    public static class SynchronizedBiMap<K, V> extends SynchronizedMap<K, V> implements BiMap<K, V>, Serializable {
        public transient Set k;

        @Override // com.google.common.collect.Synchronized.SynchronizedMap
        public final Map b() {
            return (BiMap) ((Map) this.f);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMap, java.util.Map
        public final Set values() {
            Set set;
            synchronized (this.g) {
                try {
                    if (this.k == null) {
                        this.k = new SynchronizedSet(((BiMap) ((Map) this.f)).values(), this.g);
                    }
                    set = this.k;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return set;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class SynchronizedDeque<E> extends SynchronizedQueue<E> implements Deque<E> {
        @Override // java.util.Deque
        public final void addFirst(Object obj) {
            synchronized (this.g) {
                ((Deque) super.b()).addFirst(obj);
            }
        }

        @Override // java.util.Deque
        public final void addLast(Object obj) {
            synchronized (this.g) {
                ((Deque) super.b()).addLast(obj);
            }
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedQueue, com.google.common.collect.Synchronized.SynchronizedCollection
        public final Collection b() {
            return (Deque) super.b();
        }

        @Override // java.util.Deque
        public final Iterator descendingIterator() {
            Iterator<E> itDescendingIterator;
            synchronized (this.g) {
                itDescendingIterator = ((Deque) super.b()).descendingIterator();
            }
            return itDescendingIterator;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedQueue
        /* JADX INFO: renamed from: g */
        public final Queue b() {
            return (Deque) super.b();
        }

        @Override // java.util.Deque
        public final Object getFirst() {
            Object first;
            synchronized (this.g) {
                first = ((Deque) super.b()).getFirst();
            }
            return first;
        }

        @Override // java.util.Deque
        public final Object getLast() {
            Object last;
            synchronized (this.g) {
                last = ((Deque) super.b()).getLast();
            }
            return last;
        }

        @Override // java.util.Deque
        public final boolean offerFirst(Object obj) {
            boolean zOfferFirst;
            synchronized (this.g) {
                zOfferFirst = ((Deque) super.b()).offerFirst(obj);
            }
            return zOfferFirst;
        }

        @Override // java.util.Deque
        public final boolean offerLast(Object obj) {
            boolean zOfferLast;
            synchronized (this.g) {
                zOfferLast = ((Deque) super.b()).offerLast(obj);
            }
            return zOfferLast;
        }

        @Override // java.util.Deque
        public final Object peekFirst() {
            Object objPeekFirst;
            synchronized (this.g) {
                objPeekFirst = ((Deque) super.b()).peekFirst();
            }
            return objPeekFirst;
        }

        @Override // java.util.Deque
        public final Object peekLast() {
            Object objPeekLast;
            synchronized (this.g) {
                objPeekLast = ((Deque) super.b()).peekLast();
            }
            return objPeekLast;
        }

        @Override // java.util.Deque
        public final Object pollFirst() {
            Object objPollFirst;
            synchronized (this.g) {
                objPollFirst = ((Deque) super.b()).pollFirst();
            }
            return objPollFirst;
        }

        @Override // java.util.Deque
        public final Object pollLast() {
            Object objPollLast;
            synchronized (this.g) {
                objPollLast = ((Deque) super.b()).pollLast();
            }
            return objPollLast;
        }

        @Override // java.util.Deque
        public final Object pop() {
            Object objPop;
            synchronized (this.g) {
                objPop = ((Deque) super.b()).pop();
            }
            return objPop;
        }

        @Override // java.util.Deque
        public final void push(Object obj) {
            synchronized (this.g) {
                ((Deque) super.b()).push(obj);
            }
        }

        @Override // java.util.Deque
        public final Object removeFirst() {
            Object objRemoveFirst;
            synchronized (this.g) {
                objRemoveFirst = ((Deque) super.b()).removeFirst();
            }
            return objRemoveFirst;
        }

        @Override // java.util.Deque
        public final boolean removeFirstOccurrence(Object obj) {
            boolean zRemoveFirstOccurrence;
            synchronized (this.g) {
                zRemoveFirstOccurrence = ((Deque) super.b()).removeFirstOccurrence(obj);
            }
            return zRemoveFirstOccurrence;
        }

        @Override // java.util.Deque
        public final Object removeLast() {
            Object objRemoveLast;
            synchronized (this.g) {
                objRemoveLast = ((Deque) super.b()).removeLast();
            }
            return objRemoveLast;
        }

        @Override // java.util.Deque
        public final boolean removeLastOccurrence(Object obj) {
            boolean zRemoveLastOccurrence;
            synchronized (this.g) {
                zRemoveLastOccurrence = ((Deque) super.b()).removeLastOccurrence(obj);
            }
            return zRemoveLastOccurrence;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @GwtIncompatible
    public static class SynchronizedEntry<K, V> extends SynchronizedObject implements Map.Entry<K, V> {
        @Override // java.util.Map.Entry
        public final boolean equals(Object obj) {
            boolean zEquals;
            synchronized (this.g) {
                zEquals = ((Map.Entry) this.f).equals(obj);
            }
            return zEquals;
        }

        @Override // java.util.Map.Entry
        public final Object getKey() {
            Object key;
            synchronized (this.g) {
                key = ((Map.Entry) this.f).getKey();
            }
            return key;
        }

        @Override // java.util.Map.Entry
        public final Object getValue() {
            Object value;
            synchronized (this.g) {
                value = ((Map.Entry) this.f).getValue();
            }
            return value;
        }

        @Override // java.util.Map.Entry
        public final int hashCode() {
            int iHashCode;
            synchronized (this.g) {
                iHashCode = ((Map.Entry) this.f).hashCode();
            }
            return iHashCode;
        }

        @Override // java.util.Map.Entry
        public final Object setValue(Object obj) {
            Object value;
            synchronized (this.g) {
                value = ((Map.Entry) this.f).setValue(obj);
            }
            return value;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class SynchronizedListMultimap<K, V> extends SynchronizedMultimap<K, V> implements ListMultimap<K, V> {
        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap
        public final Multimap b() {
            return (ListMultimap) ((Multimap) this.f);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
        public final List c(Object obj) {
            List listC;
            synchronized (this.g) {
                listC = ((ListMultimap) ((Multimap) this.f)).c(obj);
            }
            return listC;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
        public final List get(Object obj) {
            List listC;
            synchronized (this.g) {
                listC = Synchronized.c(((ListMultimap) ((Multimap) this.f)).get(obj), this.g);
            }
            return listC;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class SynchronizedMap<K, V> extends SynchronizedObject implements Map<K, V> {
        public transient Set h;
        public transient Collection i;
        public transient Set j;

        public Map b() {
            return (Map) this.f;
        }

        @Override // java.util.Map
        public final void clear() {
            synchronized (this.g) {
                b().clear();
            }
        }

        @Override // java.util.Map
        public final boolean containsKey(Object obj) {
            boolean zContainsKey;
            synchronized (this.g) {
                zContainsKey = b().containsKey(obj);
            }
            return zContainsKey;
        }

        public boolean containsValue(Object obj) {
            boolean zContainsValue;
            synchronized (this.g) {
                zContainsValue = b().containsValue(obj);
            }
            return zContainsValue;
        }

        public Set entrySet() {
            Set set;
            synchronized (this.g) {
                try {
                    if (this.j == null) {
                        this.j = new SynchronizedSet(b().entrySet(), this.g);
                    }
                    set = this.j;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return set;
        }

        @Override // java.util.Map
        public final boolean equals(Object obj) {
            boolean zEquals;
            if (obj == this) {
                return true;
            }
            synchronized (this.g) {
                zEquals = b().equals(obj);
            }
            return zEquals;
        }

        public Object get(Object obj) {
            Object obj2;
            synchronized (this.g) {
                obj2 = b().get(obj);
            }
            return obj2;
        }

        @Override // java.util.Map
        public final int hashCode() {
            int iHashCode;
            synchronized (this.g) {
                iHashCode = b().hashCode();
            }
            return iHashCode;
        }

        @Override // java.util.Map
        public final boolean isEmpty() {
            boolean zIsEmpty;
            synchronized (this.g) {
                zIsEmpty = b().isEmpty();
            }
            return zIsEmpty;
        }

        @Override // java.util.Map
        public Set keySet() {
            Set set;
            synchronized (this.g) {
                try {
                    if (this.h == null) {
                        this.h = new SynchronizedSet(b().keySet(), this.g);
                    }
                    set = this.h;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return set;
        }

        @Override // java.util.Map
        public final Object put(Object obj, Object obj2) {
            Object objPut;
            synchronized (this.g) {
                objPut = b().put(obj, obj2);
            }
            return objPut;
        }

        @Override // java.util.Map
        public final void putAll(Map map) {
            synchronized (this.g) {
                b().putAll(map);
            }
        }

        @Override // java.util.Map
        public final Object remove(Object obj) {
            Object objRemove;
            synchronized (this.g) {
                objRemove = b().remove(obj);
            }
            return objRemove;
        }

        @Override // java.util.Map
        public final int size() {
            int size;
            synchronized (this.g) {
                size = b().size();
            }
            return size;
        }

        public Collection values() {
            Collection collection;
            synchronized (this.g) {
                try {
                    if (this.i == null) {
                        this.i = new SynchronizedCollection(b().values(), this.g);
                    }
                    collection = this.i;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return collection;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class SynchronizedMultimap<K, V> extends SynchronizedObject implements Multimap<K, V> {
        public Multimap b() {
            return (Multimap) this.f;
        }

        public Collection c(Object obj) {
            Collection collectionC;
            synchronized (this.g) {
                collectionC = b().c(obj);
            }
            return collectionC;
        }

        @Override // com.google.common.collect.Multimap
        public final void clear() {
            synchronized (this.g) {
                b().clear();
            }
        }

        @Override // com.google.common.collect.Multimap
        public final boolean containsKey(Object obj) {
            boolean zContainsKey;
            synchronized (this.g) {
                zContainsKey = b().containsKey(obj);
            }
            return zContainsKey;
        }

        @Override // com.google.common.collect.Multimap
        public Collection e() {
            synchronized (this.g) {
            }
            return null;
        }

        @Override // com.google.common.collect.Multimap
        public final boolean equals(Object obj) {
            boolean zEquals;
            if (obj == this) {
                return true;
            }
            synchronized (this.g) {
                zEquals = b().equals(obj);
            }
            return zEquals;
        }

        public Collection get(Object obj) {
            Collection collectionA;
            synchronized (this.g) {
                collectionA = Synchronized.a(this.g, b().get(obj));
            }
            return collectionA;
        }

        @Override // com.google.common.collect.Multimap
        public final int hashCode() {
            int iHashCode;
            synchronized (this.g) {
                iHashCode = b().hashCode();
            }
            return iHashCode;
        }

        @Override // com.google.common.collect.Multimap
        public final boolean isEmpty() {
            boolean zIsEmpty;
            synchronized (this.g) {
                zIsEmpty = b().isEmpty();
            }
            return zIsEmpty;
        }

        @Override // com.google.common.collect.Multimap
        public final Set keySet() {
            synchronized (this.g) {
            }
            return null;
        }

        @Override // com.google.common.collect.Multimap
        public final Map l1() {
            synchronized (this.g) {
            }
            return null;
        }

        @Override // com.google.common.collect.Multimap
        public final boolean remove(Object obj, Object obj2) {
            boolean zRemove;
            synchronized (this.g) {
                zRemove = b().remove(obj, obj2);
            }
            return zRemove;
        }

        @Override // com.google.common.collect.Multimap
        public final int size() {
            int size;
            synchronized (this.g) {
                size = b().size();
            }
            return size;
        }

        @Override // com.google.common.collect.Multimap
        public final boolean x1(Object obj, Object obj2) {
            boolean zX1;
            synchronized (this.g) {
                zX1 = b().x1(obj, obj2);
            }
            return zX1;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class SynchronizedMultiset<E> extends SynchronizedCollection<E> implements Multiset<E> {
        @Override // com.google.common.collect.Multiset
        public final int N1(Object obj) {
            int iN1;
            synchronized (this.g) {
                iN1 = b().N1(obj);
            }
            return iN1;
        }

        @Override // com.google.common.collect.Multiset
        public final int Q0(Object obj) {
            int iQ0;
            synchronized (this.g) {
                iQ0 = b().Q0(obj);
            }
            return iQ0;
        }

        @Override // com.google.common.collect.Multiset
        public final int T0(int i, Object obj) {
            int iT0;
            synchronized (this.g) {
                iT0 = b().T0(i, obj);
            }
            return iT0;
        }

        @Override // com.google.common.collect.Multiset
        public final int add(int i, Object obj) {
            int iAdd;
            synchronized (this.g) {
                iAdd = b().add(i, obj);
            }
            return iAdd;
        }

        @Override // com.google.common.collect.Multiset
        public final boolean b0(int i, Object obj) {
            boolean zB0;
            synchronized (this.g) {
                zB0 = b().b0(i, obj);
            }
            return zB0;
        }

        @Override // com.google.common.collect.Multiset
        public final Set d() {
            synchronized (this.g) {
            }
            return null;
        }

        @Override // com.google.common.collect.Multiset
        public final Set entrySet() {
            synchronized (this.g) {
            }
            return null;
        }

        @Override // java.util.Collection, com.google.common.collect.Multiset
        public final boolean equals(Object obj) {
            boolean zEquals;
            if (obj == this) {
                return true;
            }
            synchronized (this.g) {
                zEquals = b().equals(obj);
            }
            return zEquals;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Multiset b() {
            return (Multiset) ((Collection) this.f);
        }

        @Override // java.util.Collection, com.google.common.collect.Multiset
        public final int hashCode() {
            int iHashCode;
            synchronized (this.g) {
                iHashCode = b().hashCode();
            }
            return iHashCode;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class SynchronizedObject implements Serializable {
        public final Object f;
        public final Object g;

        public SynchronizedObject(Object obj, Object obj2) {
            obj.getClass();
            this.f = obj;
            this.g = obj2 == null ? this : obj2;
        }

        public final String toString() {
            String string;
            synchronized (this.g) {
                string = this.f.toString();
            }
            return string;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class SynchronizedQueue<E> extends SynchronizedCollection<E> implements Queue<E> {
        @Override // java.util.Queue
        public final Object element() {
            Object objElement;
            synchronized (this.g) {
                objElement = b().element();
            }
            return objElement;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public Queue b() {
            return (Queue) ((Collection) this.f);
        }

        @Override // java.util.Queue
        public final boolean offer(Object obj) {
            boolean zOffer;
            synchronized (this.g) {
                zOffer = b().offer(obj);
            }
            return zOffer;
        }

        @Override // java.util.Queue
        public final Object peek() {
            Object objPeek;
            synchronized (this.g) {
                objPeek = b().peek();
            }
            return objPeek;
        }

        @Override // java.util.Queue
        public final Object poll() {
            Object objPoll;
            synchronized (this.g) {
                objPoll = b().poll();
            }
            return objPoll;
        }

        @Override // java.util.Queue
        public final Object remove() {
            Object objRemove;
            synchronized (this.g) {
                objRemove = b().remove();
            }
            return objRemove;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class SynchronizedRandomAccessList<E> extends SynchronizedList<E> implements RandomAccess {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class SynchronizedSet<E> extends SynchronizedCollection<E> implements Set<E> {
        public boolean equals(Object obj) {
            boolean zEquals;
            if (obj == this) {
                return true;
            }
            synchronized (this.g) {
                zEquals = b().equals(obj);
            }
            return zEquals;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public Set b() {
            return (Set) ((Collection) this.f);
        }

        @Override // java.util.Collection, java.util.Set
        public final int hashCode() {
            int iHashCode;
            synchronized (this.g) {
                iHashCode = b().hashCode();
            }
            return iHashCode;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class SynchronizedSetMultimap<K, V> extends SynchronizedMultimap<K, V> implements SetMultimap<K, V> {
        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
        public Set c(Object obj) {
            Set setC;
            synchronized (this.g) {
                setC = b().c(obj);
            }
            return setC;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.Multimap
        public final Set e() {
            synchronized (this.g) {
            }
            return null;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public SetMultimap b() {
            return (SetMultimap) ((Multimap) this.f);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
        public Set get(Object obj) {
            SynchronizedSet synchronizedSet;
            synchronized (this.g) {
                synchronizedSet = new SynchronizedSet(b().get(obj), this.g);
            }
            return synchronizedSet;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class SynchronizedSortedMap<K, V> extends SynchronizedMap<K, V> implements SortedMap<K, V> {
        @Override // java.util.SortedMap
        public final Comparator comparator() {
            Comparator<? super K> comparator;
            synchronized (this.g) {
                comparator = b().comparator();
            }
            return comparator;
        }

        @Override // java.util.SortedMap
        public final Object firstKey() {
            Object objFirstKey;
            synchronized (this.g) {
                objFirstKey = b().firstKey();
            }
            return objFirstKey;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMap
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public SortedMap b() {
            return (SortedMap) ((Map) this.f);
        }

        public SortedMap headMap(Object obj) {
            SynchronizedSortedMap synchronizedSortedMap;
            synchronized (this.g) {
                synchronizedSortedMap = new SynchronizedSortedMap(b().headMap(obj), this.g);
            }
            return synchronizedSortedMap;
        }

        @Override // java.util.SortedMap
        public final Object lastKey() {
            Object objLastKey;
            synchronized (this.g) {
                objLastKey = b().lastKey();
            }
            return objLastKey;
        }

        public SortedMap subMap(Object obj, Object obj2) {
            SynchronizedSortedMap synchronizedSortedMap;
            synchronized (this.g) {
                synchronizedSortedMap = new SynchronizedSortedMap(b().subMap(obj, obj2), this.g);
            }
            return synchronizedSortedMap;
        }

        public SortedMap tailMap(Object obj) {
            SynchronizedSortedMap synchronizedSortedMap;
            synchronized (this.g) {
                synchronizedSortedMap = new SynchronizedSortedMap(b().tailMap(obj), this.g);
            }
            return synchronizedSortedMap;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class SynchronizedSortedSet<E> extends SynchronizedSet<E> implements SortedSet<E> {
        @Override // java.util.SortedSet
        public final Comparator comparator() {
            Comparator<? super E> comparator;
            synchronized (this.g) {
                comparator = b().comparator();
            }
            return comparator;
        }

        @Override // java.util.SortedSet
        public final Object first() {
            Object objFirst;
            synchronized (this.g) {
                objFirst = b().first();
            }
            return objFirst;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSet
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public SortedSet b() {
            return (SortedSet) super.b();
        }

        public SortedSet headSet(Object obj) {
            SynchronizedSortedSet synchronizedSortedSet;
            synchronized (this.g) {
                synchronizedSortedSet = new SynchronizedSortedSet(b().headSet(obj), this.g);
            }
            return synchronizedSortedSet;
        }

        @Override // java.util.SortedSet
        public final Object last() {
            Object objLast;
            synchronized (this.g) {
                objLast = b().last();
            }
            return objLast;
        }

        public SortedSet subSet(Object obj, Object obj2) {
            SynchronizedSortedSet synchronizedSortedSet;
            synchronized (this.g) {
                synchronizedSortedSet = new SynchronizedSortedSet(b().subSet(obj, obj2), this.g);
            }
            return synchronizedSortedSet;
        }

        public SortedSet tailSet(Object obj) {
            SynchronizedSortedSet synchronizedSortedSet;
            synchronized (this.g) {
                synchronizedSortedSet = new SynchronizedSortedSet(b().tailSet(obj), this.g);
            }
            return synchronizedSortedSet;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class SynchronizedSortedSetMultimap<K, V> extends SynchronizedSetMultimap<K, V> implements SortedSetMultimap<K, V> {
        @Override // com.google.common.collect.Synchronized.SynchronizedSetMultimap, com.google.common.collect.Synchronized.SynchronizedMultimap
        public final Multimap b() {
            return (SortedSetMultimap) super.b();
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSetMultimap, com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
        public final SortedSet c(Object obj) {
            SortedSet sortedSetC;
            synchronized (this.g) {
                sortedSetC = ((SortedSetMultimap) super.b()).c(obj);
            }
            return sortedSetC;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSetMultimap
        /* JADX INFO: renamed from: g */
        public final SetMultimap b() {
            return (SortedSetMultimap) super.b();
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSetMultimap, com.google.common.collect.Synchronized.SynchronizedMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
        public final SortedSet get(Object obj) {
            SynchronizedSortedSet synchronizedSortedSet;
            synchronized (this.g) {
                synchronizedSortedSet = new SynchronizedSortedSet(((SortedSetMultimap) super.b()).get(obj), this.g);
            }
            return synchronizedSortedSet;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class SynchronizedTable<R, C, V> extends SynchronizedObject implements Table<R, C, V> {

        /* JADX INFO: renamed from: com.google.common.collect.Synchronized$SynchronizedTable$2, reason: invalid class name */
        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        class AnonymousClass2 implements Function<Map<Object, Object>, Map<Object, Object>> {
            @Override // com.google.common.base.Function
            public final Object apply(Object obj) {
                throw null;
            }
        }

        @Override // com.google.common.collect.Table
        public final Set M() {
            SynchronizedSet synchronizedSet;
            synchronized (this.g) {
                synchronizedSet = new SynchronizedSet(((Table) this.f).M(), this.g);
            }
            return synchronizedSet;
        }

        @Override // com.google.common.collect.Table
        public final boolean equals(Object obj) {
            boolean zEquals;
            if (this == obj) {
                return true;
            }
            synchronized (this.g) {
                zEquals = ((Table) this.f).equals(obj);
            }
            return zEquals;
        }

        @Override // com.google.common.collect.Table
        public final int hashCode() {
            int iHashCode;
            synchronized (this.g) {
                iHashCode = ((Table) this.f).hashCode();
            }
            return iHashCode;
        }

        @Override // com.google.common.collect.Table
        public final Map k() {
            SynchronizedMap synchronizedMap;
            synchronized (this.g) {
                synchronizedMap = new SynchronizedMap(new Maps.TransformedEntriesMap(((Table) this.f).k(), new Maps.AnonymousClass9(new Function<Map<Object, Object>, Map<Object, Object>>() { // from class: com.google.common.collect.Synchronized.SynchronizedTable.1
                    @Override // com.google.common.base.Function
                    public final Object apply(Object obj) {
                        return new SynchronizedMap((Map) obj, SynchronizedTable.this.g);
                    }
                })), this.g);
            }
            return synchronizedMap;
        }

        @Override // com.google.common.collect.Table
        public final int size() {
            int size;
            synchronized (this.g) {
                size = ((Table) this.f).size();
            }
            return size;
        }
    }

    public static Collection a(Object obj, Collection collection) {
        if (collection instanceof SortedSet) {
            return new SynchronizedSortedSet((SortedSet) collection, obj);
        }
        if (collection instanceof Set) {
            return new SynchronizedSet((Set) collection, obj);
        }
        return collection instanceof List ? c((List) collection, obj) : new SynchronizedCollection(collection, obj);
    }

    public static Map.Entry b(Map.Entry entry, Object obj) {
        if (entry == null) {
            return null;
        }
        return new SynchronizedEntry(entry, obj);
    }

    public static List c(List list, Object obj) {
        return list instanceof RandomAccess ? new SynchronizedRandomAccessList(list, obj) : new SynchronizedList(list, obj);
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class SynchronizedList<E> extends SynchronizedCollection<E> implements List<E> {
        @Override // java.util.List
        public final void add(int i, Object obj) {
            synchronized (this.g) {
                b().add(i, obj);
            }
        }

        @Override // java.util.List
        public final boolean addAll(int i, Collection collection) {
            boolean zAddAll;
            synchronized (this.g) {
                zAddAll = b().addAll(i, collection);
            }
            return zAddAll;
        }

        @Override // java.util.Collection, java.util.List
        public final boolean equals(Object obj) {
            boolean zEquals;
            if (obj == this) {
                return true;
            }
            synchronized (this.g) {
                zEquals = b().equals(obj);
            }
            return zEquals;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final List b() {
            return (List) ((Collection) this.f);
        }

        @Override // java.util.List
        public final Object get(int i) {
            Object obj;
            synchronized (this.g) {
                obj = b().get(i);
            }
            return obj;
        }

        @Override // java.util.Collection, java.util.List
        public final int hashCode() {
            int iHashCode;
            synchronized (this.g) {
                iHashCode = b().hashCode();
            }
            return iHashCode;
        }

        @Override // java.util.List
        public final int indexOf(Object obj) {
            int iIndexOf;
            synchronized (this.g) {
                iIndexOf = b().indexOf(obj);
            }
            return iIndexOf;
        }

        @Override // java.util.List
        public final int lastIndexOf(Object obj) {
            int iLastIndexOf;
            synchronized (this.g) {
                iLastIndexOf = b().lastIndexOf(obj);
            }
            return iLastIndexOf;
        }

        @Override // java.util.List
        public final ListIterator listIterator() {
            return b().listIterator();
        }

        @Override // java.util.List
        public final Object remove(int i) {
            Object objRemove;
            synchronized (this.g) {
                objRemove = b().remove(i);
            }
            return objRemove;
        }

        @Override // java.util.List
        public final Object set(int i, Object obj) {
            Object obj2;
            synchronized (this.g) {
                obj2 = b().set(i, obj);
            }
            return obj2;
        }

        @Override // java.util.List
        public final List subList(int i, int i2) {
            List listC;
            synchronized (this.g) {
                listC = Synchronized.c(b().subList(i, i2), this.g);
            }
            return listC;
        }

        @Override // java.util.List
        public final ListIterator listIterator(int i) {
            return b().listIterator(i);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @VisibleForTesting
    public static class SynchronizedCollection<E> extends SynchronizedObject implements Collection<E> {
        @Override // java.util.Collection
        public final boolean add(Object obj) {
            boolean zAdd;
            synchronized (this.g) {
                zAdd = b().add(obj);
            }
            return zAdd;
        }

        @Override // java.util.Collection
        public final boolean addAll(Collection collection) {
            boolean zAddAll;
            synchronized (this.g) {
                zAddAll = b().addAll(collection);
            }
            return zAddAll;
        }

        public Collection b() {
            return (Collection) this.f;
        }

        @Override // java.util.Collection
        public final void clear() {
            synchronized (this.g) {
                b().clear();
            }
        }

        public boolean contains(Object obj) {
            boolean zContains;
            synchronized (this.g) {
                zContains = b().contains(obj);
            }
            return zContains;
        }

        public boolean containsAll(Collection collection) {
            boolean zContainsAll;
            synchronized (this.g) {
                zContainsAll = b().containsAll(collection);
            }
            return zContainsAll;
        }

        @Override // java.util.Collection
        public final boolean isEmpty() {
            boolean zIsEmpty;
            synchronized (this.g) {
                zIsEmpty = b().isEmpty();
            }
            return zIsEmpty;
        }

        public Iterator iterator() {
            return b().iterator();
        }

        public boolean remove(Object obj) {
            boolean zRemove;
            synchronized (this.g) {
                zRemove = b().remove(obj);
            }
            return zRemove;
        }

        public boolean removeAll(Collection collection) {
            boolean zRemoveAll;
            synchronized (this.g) {
                zRemoveAll = b().removeAll(collection);
            }
            return zRemoveAll;
        }

        public boolean retainAll(Collection collection) {
            boolean zRetainAll;
            synchronized (this.g) {
                zRetainAll = b().retainAll(collection);
            }
            return zRetainAll;
        }

        @Override // java.util.Collection
        public final int size() {
            int size;
            synchronized (this.g) {
                size = b().size();
            }
            return size;
        }

        public Object[] toArray() {
            Object[] array;
            synchronized (this.g) {
                array = b().toArray();
            }
            return array;
        }

        public Object[] toArray(Object[] objArr) {
            Object[] array;
            synchronized (this.g) {
                array = b().toArray(objArr);
            }
            return array;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class SynchronizedAsMapEntries<K, V> extends SynchronizedSet<Map.Entry<K, Collection<V>>> {
        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, java.util.Collection, java.util.Set
        public final boolean contains(Object obj) {
            boolean zContains;
            synchronized (this.g) {
                zContains = !(obj instanceof Map.Entry) ? false : b().contains(new Maps.AnonymousClass7((Map.Entry) obj));
            }
            return zContains;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, java.util.Collection, java.util.Set
        public final boolean containsAll(Collection collection) {
            boolean zA;
            synchronized (this.g) {
                zA = Collections2.a(b(), collection);
            }
            return zA;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSet, java.util.Collection, java.util.Set
        public final boolean equals(Object obj) {
            boolean zB;
            if (obj == this) {
                return true;
            }
            synchronized (this.g) {
                zB = Sets.b(b(), obj);
            }
            return zB;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public final Iterator iterator() {
            return new TransformedIterator<Map.Entry<Object, Collection<Object>>, Map.Entry<Object, Collection<Object>>>(super.iterator()) { // from class: com.google.common.collect.Synchronized.SynchronizedAsMapEntries.1
                @Override // com.google.common.collect.TransformedIterator
                public final Object a(Object obj) {
                    final Map.Entry entry = (Map.Entry) obj;
                    return new ForwardingMapEntry<Object, Collection<Object>>() { // from class: com.google.common.collect.Synchronized.SynchronizedAsMapEntries.1.1
                        @Override // com.google.common.collect.ForwardingMapEntry, com.google.common.collect.ForwardingObject
                        public final Object V1() {
                            return entry;
                        }

                        @Override // com.google.common.collect.ForwardingMapEntry
                        /* JADX INFO: renamed from: W1 */
                        public final Map.Entry V1() {
                            return entry;
                        }

                        @Override // com.google.common.collect.ForwardingMapEntry, java.util.Map.Entry
                        public final Object getValue() {
                            return Synchronized.a(SynchronizedAsMapEntries.this.g, (Collection) entry.getValue());
                        }
                    };
                }
            };
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, java.util.Collection, java.util.Set
        public final boolean remove(Object obj) {
            boolean zRemove;
            synchronized (this.g) {
                zRemove = !(obj instanceof Map.Entry) ? false : b().remove(new Maps.AnonymousClass7((Map.Entry) obj));
            }
            return zRemove;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, java.util.Collection, java.util.Set
        public final boolean removeAll(Collection collection) {
            boolean zI;
            synchronized (this.g) {
                zI = Iterators.i(collection, b().iterator());
            }
            return zI;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, java.util.Collection, java.util.Set
        public final boolean retainAll(Collection collection) {
            boolean z;
            synchronized (this.g) {
                Iterator it = b().iterator();
                collection.getClass();
                z = false;
                while (it.hasNext()) {
                    if (!collection.contains(it.next())) {
                        it.remove();
                        z = true;
                    }
                }
            }
            return z;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, java.util.Collection, java.util.Set
        public final Object[] toArray() {
            Object[] objArr;
            synchronized (this.g) {
                Set setB = b();
                objArr = new Object[setB.size()];
                ObjectArrays.b(setB, objArr);
            }
            return objArr;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedCollection, java.util.Collection, java.util.Set
        public final Object[] toArray(Object[] objArr) {
            Object[] objArrC;
            synchronized (this.g) {
                objArrC = ObjectArrays.c(b(), objArr);
            }
            return objArrC;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @GwtIncompatible
    @VisibleForTesting
    public static class SynchronizedNavigableMap<K, V> extends SynchronizedSortedMap<K, V> implements NavigableMap<K, V> {
        public transient NavigableSet k;
        public transient NavigableMap l;
        public transient NavigableSet m;

        @Override // com.google.common.collect.Synchronized.SynchronizedSortedMap, com.google.common.collect.Synchronized.SynchronizedMap
        public final Map b() {
            return (NavigableMap) super.b();
        }

        @Override // java.util.NavigableMap
        public final Map.Entry ceilingEntry(Object obj) {
            Map.Entry entryB;
            synchronized (this.g) {
                entryB = Synchronized.b(((NavigableMap) super.b()).ceilingEntry(obj), this.g);
            }
            return entryB;
        }

        @Override // java.util.NavigableMap
        public final Object ceilingKey(Object obj) {
            Object objCeilingKey;
            synchronized (this.g) {
                objCeilingKey = ((NavigableMap) super.b()).ceilingKey(obj);
            }
            return objCeilingKey;
        }

        @Override // java.util.NavigableMap
        public final NavigableSet descendingKeySet() {
            synchronized (this.g) {
                try {
                    NavigableSet navigableSet = this.k;
                    if (navigableSet != null) {
                        return navigableSet;
                    }
                    SynchronizedNavigableSet synchronizedNavigableSet = new SynchronizedNavigableSet(((NavigableMap) super.b()).descendingKeySet(), this.g);
                    this.k = synchronizedNavigableSet;
                    return synchronizedNavigableSet;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.util.NavigableMap
        public final NavigableMap descendingMap() {
            synchronized (this.g) {
                try {
                    NavigableMap navigableMap = this.l;
                    if (navigableMap != null) {
                        return navigableMap;
                    }
                    SynchronizedNavigableMap synchronizedNavigableMap = new SynchronizedNavigableMap(((NavigableMap) super.b()).descendingMap(), this.g);
                    this.l = synchronizedNavigableMap;
                    return synchronizedNavigableMap;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.util.NavigableMap
        public final Map.Entry firstEntry() {
            Map.Entry entryB;
            synchronized (this.g) {
                entryB = Synchronized.b(((NavigableMap) super.b()).firstEntry(), this.g);
            }
            return entryB;
        }

        @Override // java.util.NavigableMap
        public final Map.Entry floorEntry(Object obj) {
            Map.Entry entryB;
            synchronized (this.g) {
                entryB = Synchronized.b(((NavigableMap) super.b()).floorEntry(obj), this.g);
            }
            return entryB;
        }

        @Override // java.util.NavigableMap
        public final Object floorKey(Object obj) {
            Object objFloorKey;
            synchronized (this.g) {
                objFloorKey = ((NavigableMap) super.b()).floorKey(obj);
            }
            return objFloorKey;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSortedMap
        /* JADX INFO: renamed from: g */
        public final SortedMap b() {
            return (NavigableMap) super.b();
        }

        @Override // java.util.NavigableMap
        public final NavigableMap headMap(Object obj, boolean z) {
            SynchronizedNavigableMap synchronizedNavigableMap;
            synchronized (this.g) {
                synchronizedNavigableMap = new SynchronizedNavigableMap(((NavigableMap) super.b()).headMap(obj, z), this.g);
            }
            return synchronizedNavigableMap;
        }

        @Override // java.util.NavigableMap
        public final Map.Entry higherEntry(Object obj) {
            Map.Entry entryB;
            synchronized (this.g) {
                entryB = Synchronized.b(((NavigableMap) super.b()).higherEntry(obj), this.g);
            }
            return entryB;
        }

        @Override // java.util.NavigableMap
        public final Object higherKey(Object obj) {
            Object objHigherKey;
            synchronized (this.g) {
                objHigherKey = ((NavigableMap) super.b()).higherKey(obj);
            }
            return objHigherKey;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedMap, java.util.Map
        public final Set keySet() {
            return navigableKeySet();
        }

        @Override // java.util.NavigableMap
        public final Map.Entry lastEntry() {
            Map.Entry entryB;
            synchronized (this.g) {
                entryB = Synchronized.b(((NavigableMap) super.b()).lastEntry(), this.g);
            }
            return entryB;
        }

        @Override // java.util.NavigableMap
        public final Map.Entry lowerEntry(Object obj) {
            Map.Entry entryB;
            synchronized (this.g) {
                entryB = Synchronized.b(((NavigableMap) super.b()).lowerEntry(obj), this.g);
            }
            return entryB;
        }

        @Override // java.util.NavigableMap
        public final Object lowerKey(Object obj) {
            Object objLowerKey;
            synchronized (this.g) {
                objLowerKey = ((NavigableMap) super.b()).lowerKey(obj);
            }
            return objLowerKey;
        }

        @Override // java.util.NavigableMap
        public final NavigableSet navigableKeySet() {
            synchronized (this.g) {
                try {
                    NavigableSet navigableSet = this.m;
                    if (navigableSet != null) {
                        return navigableSet;
                    }
                    SynchronizedNavigableSet synchronizedNavigableSet = new SynchronizedNavigableSet(((NavigableMap) super.b()).navigableKeySet(), this.g);
                    this.m = synchronizedNavigableSet;
                    return synchronizedNavigableSet;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.util.NavigableMap
        public final Map.Entry pollFirstEntry() {
            Map.Entry entryB;
            synchronized (this.g) {
                entryB = Synchronized.b(((NavigableMap) super.b()).pollFirstEntry(), this.g);
            }
            return entryB;
        }

        @Override // java.util.NavigableMap
        public final Map.Entry pollLastEntry() {
            Map.Entry entryB;
            synchronized (this.g) {
                entryB = Synchronized.b(((NavigableMap) super.b()).pollLastEntry(), this.g);
            }
            return entryB;
        }

        @Override // java.util.NavigableMap
        public final NavigableMap subMap(Object obj, boolean z, Object obj2, boolean z2) {
            SynchronizedNavigableMap synchronizedNavigableMap;
            synchronized (this.g) {
                synchronizedNavigableMap = new SynchronizedNavigableMap(((NavigableMap) super.b()).subMap(obj, z, obj2, z2), this.g);
            }
            return synchronizedNavigableMap;
        }

        @Override // java.util.NavigableMap
        public final NavigableMap tailMap(Object obj, boolean z) {
            SynchronizedNavigableMap synchronizedNavigableMap;
            synchronized (this.g) {
                synchronizedNavigableMap = new SynchronizedNavigableMap(((NavigableMap) super.b()).tailMap(obj, z), this.g);
            }
            return synchronizedNavigableMap;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSortedMap, java.util.SortedMap, java.util.NavigableMap
        public final SortedMap headMap(Object obj) {
            return headMap(obj, false);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSortedMap, java.util.SortedMap, java.util.NavigableMap
        public final SortedMap subMap(Object obj, Object obj2) {
            return subMap(obj, true, obj2, false);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSortedMap, java.util.SortedMap, java.util.NavigableMap
        public final SortedMap tailMap(Object obj) {
            return tailMap(obj, true);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @GwtIncompatible
    @VisibleForTesting
    public static class SynchronizedNavigableSet<E> extends SynchronizedSortedSet<E> implements NavigableSet<E> {
        public transient NavigableSet h;

        @Override // com.google.common.collect.Synchronized.SynchronizedSortedSet, com.google.common.collect.Synchronized.SynchronizedSet, com.google.common.collect.Synchronized.SynchronizedCollection
        public final Collection b() {
            return (NavigableSet) super.b();
        }

        @Override // java.util.NavigableSet
        public final Object ceiling(Object obj) {
            Object objCeiling;
            synchronized (this.g) {
                objCeiling = ((NavigableSet) super.b()).ceiling(obj);
            }
            return objCeiling;
        }

        @Override // java.util.NavigableSet
        public final Iterator descendingIterator() {
            return ((NavigableSet) super.b()).descendingIterator();
        }

        @Override // java.util.NavigableSet
        public final NavigableSet descendingSet() {
            synchronized (this.g) {
                try {
                    NavigableSet navigableSet = this.h;
                    if (navigableSet != null) {
                        return navigableSet;
                    }
                    SynchronizedNavigableSet synchronizedNavigableSet = new SynchronizedNavigableSet(((NavigableSet) super.b()).descendingSet(), this.g);
                    this.h = synchronizedNavigableSet;
                    return synchronizedNavigableSet;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.util.NavigableSet
        public final Object floor(Object obj) {
            Object objFloor;
            synchronized (this.g) {
                objFloor = ((NavigableSet) super.b()).floor(obj);
            }
            return objFloor;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSortedSet, com.google.common.collect.Synchronized.SynchronizedSet
        /* JADX INFO: renamed from: g */
        public final Set b() {
            return (NavigableSet) super.b();
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSortedSet
        /* JADX INFO: renamed from: h */
        public final SortedSet b() {
            return (NavigableSet) super.b();
        }

        @Override // java.util.NavigableSet
        public final NavigableSet headSet(Object obj, boolean z) {
            SynchronizedNavigableSet synchronizedNavigableSet;
            synchronized (this.g) {
                synchronizedNavigableSet = new SynchronizedNavigableSet(((NavigableSet) super.b()).headSet(obj, z), this.g);
            }
            return synchronizedNavigableSet;
        }

        @Override // java.util.NavigableSet
        public final Object higher(Object obj) {
            Object objHigher;
            synchronized (this.g) {
                objHigher = ((NavigableSet) super.b()).higher(obj);
            }
            return objHigher;
        }

        @Override // java.util.NavigableSet
        public final Object lower(Object obj) {
            Object objLower;
            synchronized (this.g) {
                objLower = ((NavigableSet) super.b()).lower(obj);
            }
            return objLower;
        }

        @Override // java.util.NavigableSet
        public final Object pollFirst() {
            Object objPollFirst;
            synchronized (this.g) {
                objPollFirst = ((NavigableSet) super.b()).pollFirst();
            }
            return objPollFirst;
        }

        @Override // java.util.NavigableSet
        public final Object pollLast() {
            Object objPollLast;
            synchronized (this.g) {
                objPollLast = ((NavigableSet) super.b()).pollLast();
            }
            return objPollLast;
        }

        @Override // java.util.NavigableSet
        public final NavigableSet subSet(Object obj, boolean z, Object obj2, boolean z2) {
            SynchronizedNavigableSet synchronizedNavigableSet;
            synchronized (this.g) {
                synchronizedNavigableSet = new SynchronizedNavigableSet(((NavigableSet) super.b()).subSet(obj, z, obj2, z2), this.g);
            }
            return synchronizedNavigableSet;
        }

        @Override // java.util.NavigableSet
        public final NavigableSet tailSet(Object obj, boolean z) {
            SynchronizedNavigableSet synchronizedNavigableSet;
            synchronized (this.g) {
                synchronizedNavigableSet = new SynchronizedNavigableSet(((NavigableSet) super.b()).tailSet(obj, z), this.g);
            }
            return synchronizedNavigableSet;
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSortedSet, java.util.SortedSet, java.util.NavigableSet
        public final SortedSet headSet(Object obj) {
            return headSet(obj, false);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSortedSet, java.util.SortedSet, java.util.NavigableSet
        public final SortedSet subSet(Object obj, Object obj2) {
            return subSet(obj, true, obj2, false);
        }

        @Override // com.google.common.collect.Synchronized.SynchronizedSortedSet, java.util.SortedSet, java.util.NavigableSet
        public final SortedSet tailSet(Object obj) {
            return tailSet(obj, true);
        }
    }
}
