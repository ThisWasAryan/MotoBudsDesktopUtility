package androidx.navigation;

import android.os.Bundle;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.os.SavedStateReader;
import androidx.os.SavedStateReaderKt;
import defpackage.l;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0014\n\u0000\b\u0000\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/navigation/FloatArrayNavType;", "Landroidx/navigation/CollectionNavType;", "", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class FloatArrayNavType extends CollectionNavType<float[]> {
    @Override // androidx.navigation.NavType
    public final Object a(String str, Bundle bundle) {
        if (!l.B(str, str, bundle) || SavedStateReader.m(str, bundle)) {
            return null;
        }
        float[] floatArray = bundle.getFloatArray(str);
        if (floatArray != null) {
            return floatArray;
        }
        SavedStateReaderKt.a(str);
        throw null;
    }

    @Override // androidx.navigation.NavType
    public final String b() {
        return "float[]";
    }

    @Override // androidx.navigation.NavType
    public final Object c(Object obj, String str) {
        float[] fArr = (float[]) obj;
        if (fArr == null) {
            return new float[]{Float.parseFloat(str)};
        }
        float[] fArr2 = {Float.parseFloat(str)};
        int length = fArr.length;
        float[] fArrCopyOf = Arrays.copyOf(fArr, length + 1);
        System.arraycopy(fArr2, 0, fArrCopyOf, length, 1);
        return fArrCopyOf;
    }

    @Override // androidx.navigation.NavType
    /* JADX INFO: renamed from: d */
    public final Object g(String str) {
        str.getClass();
        return new float[]{Float.parseFloat(str)};
    }

    @Override // androidx.navigation.NavType
    public final void e(Bundle bundle, String str, Object obj) {
        float[] fArr = (float[]) obj;
        str.getClass();
        if (fArr != null) {
            bundle.putFloatArray(str, fArr);
        } else {
            bundle.putString(str, null);
        }
    }

    @Override // androidx.navigation.CollectionNavType
    public final Object g() {
        return new float[0];
    }

    @Override // androidx.navigation.CollectionNavType
    public final List h(Object obj) {
        float[] fArr = (float[]) obj;
        if (fArr == null) {
            return EmptyList.f;
        }
        List listS = ArraysKt.S(fArr);
        ArrayList arrayList = new ArrayList(CollectionsKt.o(listS, 10));
        Iterator it = listS.iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((Number) it.next()).floatValue()));
        }
        return arrayList;
    }
}
