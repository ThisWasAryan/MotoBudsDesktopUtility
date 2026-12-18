package defpackage;

import androidx.work.impl.model.RawWorkInfoDao_Impl;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ub implements Function1 {
    public final /* synthetic */ int f;
    public final /* synthetic */ RawWorkInfoDao_Impl g;

    public /* synthetic */ ub(RawWorkInfoDao_Impl rawWorkInfoDao_Impl, int i) {
        this.f = i;
        this.g = rawWorkInfoDao_Impl;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        int i = this.f;
        Unit unit = Unit.a;
        RawWorkInfoDao_Impl rawWorkInfoDao_Impl = this.g;
        HashMap map = (HashMap) obj;
        switch (i) {
            case 0:
                rawWorkInfoDao_Impl.b(map);
                break;
            default:
                rawWorkInfoDao_Impl.a(map);
                break;
        }
        return unit;
    }
}
