package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import com.google.common.base.Strings;
import com.google.errorprone.annotations.Immutable;
import defpackage.j;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Immutable
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class SparseImmutableTable<R, C, V> extends RegularImmutableTable<R, C, V> {
    public final ImmutableMap h;
    public final int[] i;
    public final int[] j;

    static {
        UnmodifiableListIterator unmodifiableListIterator = ImmutableList.g;
        ImmutableList immutableList = RegularImmutableList.j;
        int i = ImmutableSet.h;
        RegularImmutableSet regularImmutableSet = RegularImmutableSet.o;
        new SparseImmutableTable(immutableList, regularImmutableSet, regularImmutableSet);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SparseImmutableTable(ImmutableList immutableList, ImmutableSet immutableSet, ImmutableSet immutableSet2) {
        ImmutableMap.Builder builder = new ImmutableMap.Builder(immutableSet.size());
        Iterator<E> it = immutableSet.iterator();
        int i = 0;
        while (it.hasNext()) {
            builder.b(it.next(), Integer.valueOf(i));
            i++;
        }
        ImmutableMap immutableMapA = builder.a(true);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        UnmodifiableIterator it2 = immutableSet.iterator();
        while (it2.hasNext()) {
            linkedHashMap.put(it2.next(), new LinkedHashMap());
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        UnmodifiableIterator it3 = immutableSet2.iterator();
        while (it3.hasNext()) {
            linkedHashMap2.put(it3.next(), new LinkedHashMap());
        }
        int[] iArr = new int[immutableList.size()];
        int[] iArr2 = new int[immutableList.size()];
        for (int i2 = 0; i2 < immutableList.size(); i2++) {
            Table.Cell cell = (Table.Cell) immutableList.get(i2);
            Object objB = cell.b();
            Object objA = cell.a();
            Object value = cell.getValue();
            Integer num = (Integer) ((RegularImmutableMap) immutableMapA).get(objB);
            Objects.requireNonNull(num);
            iArr[i2] = num.intValue();
            Map map = (Map) linkedHashMap.get(objB);
            Objects.requireNonNull(map);
            iArr2[i2] = map.size();
            Object objPut = map.put(objA, value);
            if (!(objPut == null)) {
                j.x(Strings.b("Duplicate key: (row=%s, column=%s), values: [%s, %s].", objB, objA, value, objPut));
                throw null;
            }
            Map map2 = (Map) linkedHashMap2.get(objA);
            Objects.requireNonNull(map2);
            map2.put(objB, value);
        }
        this.i = iArr;
        this.j = iArr2;
        ImmutableMap.Builder builder2 = new ImmutableMap.Builder(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            builder2.b(entry.getKey(), ImmutableMap.b((Map) entry.getValue()));
        }
        this.h = builder2.a(true);
        ImmutableMap.Builder builder3 = new ImmutableMap.Builder(linkedHashMap2.size());
        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
            builder3.b(entry2.getKey(), ImmutableMap.b((Map) entry2.getValue()));
        }
        builder3.a(true);
    }

    @Override // com.google.common.collect.ImmutableTable
    /* JADX INFO: renamed from: j */
    public final ImmutableMap k() {
        return ImmutableMap.b(this.h);
    }

    @Override // com.google.common.collect.ImmutableTable, com.google.common.collect.Table
    public final Map k() {
        return ImmutableMap.b(this.h);
    }

    @Override // com.google.common.collect.RegularImmutableTable
    public final Table.Cell l(int i) {
        Map.Entry entry = (Map.Entry) this.h.entrySet().b().get(this.i[i]);
        ImmutableMap immutableMap = (ImmutableMap) entry.getValue();
        Map.Entry entry2 = (Map.Entry) immutableMap.entrySet().b().get(this.j[i]);
        Object key = entry.getKey();
        Object key2 = entry2.getKey();
        Object value = entry2.getValue();
        Preconditions.h(key, "rowKey");
        Preconditions.h(key2, "columnKey");
        Preconditions.h(value, "value");
        return new Tables.ImmutableCell(key, key2, value);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.common.collect.RegularImmutableTable
    public final Object m(int i) {
        ImmutableMap immutableMap = (ImmutableMap) this.h.values().b().get(this.i[i]);
        return immutableMap.values().b().get(this.j[i]);
    }

    @Override // com.google.common.collect.Table
    public final int size() {
        return this.i.length;
    }
}
