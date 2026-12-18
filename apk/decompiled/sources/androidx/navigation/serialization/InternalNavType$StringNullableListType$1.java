package androidx.navigation.serialization;

import android.os.Bundle;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.navigation.CollectionNavType;
import androidx.navigation.NavType;
import androidx.navigation.NavUriUtils;
import androidx.navigation.StringNavType;
import androidx.os.SavedStateReader;
import defpackage.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000*\u0001\u0000\b\n\u0018\u00002\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\u00020\u0001¨\u0006\u0004"}, d2 = {"androidx/navigation/serialization/InternalNavType$StringNullableListType$1", "Landroidx/navigation/CollectionNavType;", "", "", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class InternalNavType$StringNullableListType$1 extends CollectionNavType<List<? extends String>> {
    @Override // androidx.navigation.NavType
    public final Object a(String str, Bundle bundle) {
        if (!l.B(str, str, bundle) || SavedStateReader.m(str, bundle)) {
            return null;
        }
        List listV = ArraysKt.V(SavedStateReader.k(str, bundle));
        ArrayList arrayList = new ArrayList(CollectionsKt.o(listV, 10));
        Iterator it = listV.iterator();
        while (it.hasNext()) {
            arrayList.add((String) NavType.o.g((String) it.next()));
        }
        return arrayList;
    }

    @Override // androidx.navigation.NavType
    public final String b() {
        return "List<String?>";
    }

    @Override // androidx.navigation.NavType
    public final Object c(Object obj, String str) {
        List list = (List) obj;
        StringNavType stringNavType = NavType.o;
        return list != null ? CollectionsKt.P(list, CollectionsKt.G(stringNavType.g(str))) : CollectionsKt.G(stringNavType.g(str));
    }

    @Override // androidx.navigation.NavType
    /* JADX INFO: renamed from: d */
    public final Object g(String str) {
        str.getClass();
        return CollectionsKt.G(NavType.o.g(str));
    }

    @Override // androidx.navigation.NavType
    public final void e(Bundle bundle, String str, Object obj) {
        List<String> list = (List) obj;
        str.getClass();
        if (list == null) {
            bundle.putString(str, null);
            return;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.o(list, 10));
        for (String str2 : list) {
            if (str2 == null) {
                str2 = "null";
            }
            arrayList.add(str2);
        }
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        strArr.getClass();
        bundle.putStringArray(str, strArr);
    }

    @Override // androidx.navigation.CollectionNavType
    public final /* bridge */ /* synthetic */ Object g() {
        return EmptyList.f;
    }

    @Override // androidx.navigation.CollectionNavType
    public final List h(Object obj) {
        List<String> list = (List) obj;
        if (list == null) {
            return EmptyList.f;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.o(list, 10));
        for (String str : list) {
            arrayList.add(str != null ? NavUriUtils.a(str) : "null");
        }
        return arrayList;
    }
}
