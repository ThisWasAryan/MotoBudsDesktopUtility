package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
public class ImmutableListMultimap<K, V> extends ImmutableMultimap<K, V> implements ListMultimap<K, V> {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class Builder<K, V> extends ImmutableMultimap.Builder<K, V> {
    }

    public static ImmutableListMultimap l() {
        return EmptyImmutableListMultimap.l;
    }

    public static ImmutableListMultimap m(String str) {
        Builder builder = new Builder();
        CollectPreconditions.a("charset", str);
        CompactHashMap compactHashMap = (CompactHashMap) builder.a;
        Collection arrayList = (Collection) compactHashMap.get("charset");
        if (arrayList == null) {
            arrayList = new ArrayList();
            compactHashMap.put("charset", arrayList);
        }
        arrayList.add(str);
        Collection collectionEntrySet = compactHashMap.entrySet();
        if (((AbstractCollection) collectionEntrySet).isEmpty()) {
            return EmptyImmutableListMultimap.l;
        }
        CompactHashMap.EntrySetView<Map.Entry> entrySetView = (CompactHashMap.EntrySetView) collectionEntrySet;
        ImmutableMap.Builder builder2 = new ImmutableMap.Builder(CompactHashMap.this.size());
        int size = 0;
        for (Map.Entry entry : entrySetView) {
            Object key = entry.getKey();
            ImmutableList immutableListN = ImmutableList.n((Collection) entry.getValue());
            if (!immutableListN.isEmpty()) {
                builder2.b(key, immutableListN);
                size = immutableListN.size() + size;
            }
        }
        return new ImmutableListMultimap(builder2.a(true), size);
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
    public final Collection c(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
    public final Collection get(Object obj) {
        ImmutableList immutableList = (ImmutableList) this.j.get(obj);
        if (immutableList != null) {
            return immutableList;
        }
        UnmodifiableListIterator unmodifiableListIterator = ImmutableList.g;
        return RegularImmutableList.j;
    }

    @Override // com.google.common.collect.ImmutableMultimap
    /* JADX INFO: renamed from: j */
    public final ImmutableCollection get(Object obj) {
        ImmutableList immutableList = (ImmutableList) this.j.get(obj);
        if (immutableList != null) {
            return immutableList;
        }
        UnmodifiableListIterator unmodifiableListIterator = ImmutableList.g;
        return RegularImmutableList.j;
    }

    @Override // com.google.common.collect.ImmutableMultimap
    public final ImmutableCollection k() {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
    public final List c(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.common.collect.ImmutableMultimap, com.google.common.collect.Multimap, com.google.common.collect.ListMultimap
    public final List get(Object obj) {
        ImmutableList immutableList = (ImmutableList) this.j.get(obj);
        if (immutableList != null) {
            return immutableList;
        }
        UnmodifiableListIterator unmodifiableListIterator = ImmutableList.g;
        return RegularImmutableList.j;
    }
}
