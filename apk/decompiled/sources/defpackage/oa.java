package defpackage;

import androidx.navigation.NavDeepLink;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class oa implements Function1 {
    public final /* synthetic */ int f;
    public final /* synthetic */ NavDeepLink g;

    public /* synthetic */ oa(NavDeepLink navDeepLink, int i) {
        this.f = i;
        this.g = navDeepLink;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        boolean zContains;
        int i = this.f;
        NavDeepLink navDeepLink = this.g;
        String str = (String) obj;
        switch (i) {
            case 0:
                str.getClass();
                zContains = navDeepLink.b().contains(str);
                break;
            default:
                str.getClass();
                zContains = navDeepLink.b().contains(str);
                break;
        }
        return Boolean.valueOf(!zContains);
    }
}
