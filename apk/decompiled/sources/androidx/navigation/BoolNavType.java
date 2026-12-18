package androidx.navigation;

import android.os.Bundle;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.os.SavedStateReader;
import defpackage.j;
import defpackage.l;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Landroidx/navigation/BoolNavType;", "Landroidx/navigation/NavType;", "", "navigation-common_release"}, k = 1, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class BoolNavType extends NavType<Boolean> {
    @Override // androidx.navigation.NavType
    public final Object a(String str, Bundle bundle) {
        if (!l.B(str, str, bundle) || SavedStateReader.m(str, bundle)) {
            return null;
        }
        return Boolean.valueOf(SavedStateReader.c(str, bundle));
    }

    @Override // androidx.navigation.NavType
    public final String b() {
        return "boolean";
    }

    @Override // androidx.navigation.NavType
    /* JADX INFO: renamed from: d */
    public final Object g(String str) {
        boolean z;
        str.getClass();
        if (str.equals("true")) {
            z = true;
        } else {
            if (!str.equals("false")) {
                j.x("A boolean NavType only accepts \"true\" or \"false\" values.");
                return null;
            }
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // androidx.navigation.NavType
    public final void e(Bundle bundle, String str, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        str.getClass();
        bundle.putBoolean(str, zBooleanValue);
    }
}
