package io.ktor.util;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0016\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lio/ktor/util/StringValuesBuilderImpl;", "Lio/ktor/util/StringValuesBuilder;", "ktor-utils"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public class StringValuesBuilderImpl implements StringValuesBuilder {
    public final Map a = new CaseInsensitiveMap();

    @Override // io.ktor.util.StringValuesBuilder
    public final boolean a() {
        return true;
    }

    @Override // io.ktor.util.StringValuesBuilder
    public final List b(String str) {
        str.getClass();
        return (List) this.a.get(str);
    }

    @Override // io.ktor.util.StringValuesBuilder
    public final void c(String str, List list) {
        str.getClass();
        list.getClass();
        List listG = g(str);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            k((String) it.next());
        }
        kotlin.collections.CollectionsKt.i(listG, list);
    }

    @Override // io.ktor.util.StringValuesBuilder
    public final void clear() {
        this.a.clear();
    }

    @Override // io.ktor.util.StringValuesBuilder
    public final boolean contains(String str) {
        str.getClass();
        return this.a.containsKey(str);
    }

    @Override // io.ktor.util.StringValuesBuilder
    public final void d(String str, String str2) {
        str.getClass();
        str2.getClass();
        k(str2);
        g(str).add(str2);
    }

    @Override // io.ktor.util.StringValuesBuilder
    public final Set e() {
        Set setEntrySet = this.a.entrySet();
        setEntrySet.getClass();
        Set setUnmodifiableSet = Collections.unmodifiableSet(setEntrySet);
        setUnmodifiableSet.getClass();
        return setUnmodifiableSet;
    }

    public final void f(StringValues stringValues) {
        stringValues.getClass();
        stringValues.d(new z(6, this));
    }

    public final List g(String str) {
        Map map = this.a;
        List list = (List) map.get(str);
        if (list != null) {
            return list;
        }
        ArrayList arrayList = new ArrayList();
        j(str);
        map.put(str, arrayList);
        return arrayList;
    }

    public final String h(String str) {
        str.getClass();
        List listB = b(str);
        if (listB != null) {
            return (String) kotlin.collections.CollectionsKt.y(listB);
        }
        return null;
    }

    public final void i(String str, String str2) {
        str2.getClass();
        k(str2);
        List listG = g(str);
        listG.clear();
        listG.add(str2);
    }

    @Override // io.ktor.util.StringValuesBuilder
    public final boolean isEmpty() {
        return this.a.isEmpty();
    }

    public void j(String str) {
        str.getClass();
    }

    public void k(String str) {
        str.getClass();
    }

    @Override // io.ktor.util.StringValuesBuilder
    public final Set names() {
        return this.a.keySet();
    }
}
