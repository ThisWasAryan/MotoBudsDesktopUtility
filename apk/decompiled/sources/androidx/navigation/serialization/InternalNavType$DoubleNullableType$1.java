package androidx.navigation.serialization;

import android.os.Bundle;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.navigation.NavType;
import androidx.os.SavedStateReader;
import defpackage.l;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0006\n\u0000*\u0001\u0000\b\n\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001¨\u0006\u0003"}, d2 = {"androidx/navigation/serialization/InternalNavType$DoubleNullableType$1", "Landroidx/navigation/NavType;", "", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class InternalNavType$DoubleNullableType$1 extends NavType<Double> {
    @Override // androidx.navigation.NavType
    public final Object a(String str, Bundle bundle) {
        if (!l.B(str, str, bundle) || SavedStateReader.m(str, bundle)) {
            return null;
        }
        return Double.valueOf(SavedStateReader.d(str, bundle));
    }

    @Override // androidx.navigation.NavType
    public final String b() {
        return "double_nullable";
    }

    @Override // androidx.navigation.NavType
    /* JADX INFO: renamed from: d */
    public final Object g(String str) {
        str.getClass();
        if (str.equals("null")) {
            return null;
        }
        return Double.valueOf(Double.parseDouble(str));
    }

    @Override // androidx.navigation.NavType
    public final void e(Bundle bundle, String str, Object obj) {
        Double d = (Double) obj;
        str.getClass();
        if (d == null) {
            bundle.putString(str, null);
        } else {
            InternalNavType.a.e(bundle, str, d);
        }
    }
}
