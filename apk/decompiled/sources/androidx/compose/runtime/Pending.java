package androidx.compose.runtime;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/runtime/Pending;", "", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
final class Pending {
    public final ArrayList a;
    public final int b;
    public int c;
    public final ArrayList d;
    public final HashMap e;
    public final Lazy f;

    public Pending(ArrayList arrayList, int i) {
        this.a = arrayList;
        this.b = i;
        if (i < 0) {
            j.x("Invalid start index");
            throw null;
        }
        this.d = new ArrayList();
        HashMap map = new HashMap();
        int size = arrayList.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            KeyInfo keyInfo = (KeyInfo) this.a.get(i3);
            int i4 = keyInfo.c;
            int i5 = keyInfo.d;
            map.put(Integer.valueOf(i4), new GroupInfo(i3, i2, i5));
            i2 += i5;
        }
        this.e = map;
        this.f = LazyKt.b(new Function0<HashMap<Object, LinkedHashSet<KeyInfo>>>() { // from class: androidx.compose.runtime.Pending$keyMap$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                HashMap map2 = new HashMap();
                ArrayList arrayList2 = this.g.a;
                int size2 = arrayList2.size();
                for (int i6 = 0; i6 < size2; i6++) {
                    KeyInfo keyInfo2 = (KeyInfo) arrayList2.get(i6);
                    Object obj = keyInfo2.b;
                    int i7 = keyInfo2.a;
                    Object joinedKey = obj != null ? new JoinedKey(Integer.valueOf(i7), keyInfo2.b) : Integer.valueOf(i7);
                    Object linkedHashSet = map2.get(joinedKey);
                    if (linkedHashSet == null) {
                        linkedHashSet = new LinkedHashSet();
                        map2.put(joinedKey, linkedHashSet);
                    }
                    ((LinkedHashSet) linkedHashSet).add(keyInfo2);
                }
                return map2;
            }
        });
    }

    public final int a(KeyInfo keyInfo) {
        GroupInfo groupInfo = (GroupInfo) this.e.get(Integer.valueOf(keyInfo.c));
        if (groupInfo != null) {
            return groupInfo.b;
        }
        return -1;
    }

    public final boolean b(int i, int i2) {
        int i3;
        Integer numValueOf = Integer.valueOf(i);
        HashMap map = this.e;
        GroupInfo groupInfo = (GroupInfo) map.get(numValueOf);
        if (groupInfo == null) {
            return false;
        }
        int i4 = groupInfo.b;
        int i5 = i2 - groupInfo.c;
        groupInfo.c = i2;
        if (i5 == 0) {
            return true;
        }
        for (GroupInfo groupInfo2 : map.values()) {
            int i6 = groupInfo2.b;
            if (i6 >= i4 && groupInfo2 != groupInfo && (i3 = i6 + i5) >= 0) {
                groupInfo2.b = i3;
            }
        }
        return true;
    }
}
