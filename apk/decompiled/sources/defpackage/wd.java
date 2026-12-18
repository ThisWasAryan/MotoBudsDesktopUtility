package defpackage;

import androidx.work.impl.model.WorkSpecDao_Impl;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wd implements Function1 {
    public final /* synthetic */ int f;
    public final /* synthetic */ WorkSpecDao_Impl g;

    public /* synthetic */ wd(WorkSpecDao_Impl workSpecDao_Impl, int i) {
        this.f = i;
        this.g = workSpecDao_Impl;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        int i = this.f;
        Unit unit = Unit.a;
        WorkSpecDao_Impl workSpecDao_Impl = this.g;
        HashMap map = (HashMap) obj;
        switch (i) {
            case 0:
                workSpecDao_Impl.b(map);
                break;
            default:
                workSpecDao_Impl.a(map);
                break;
        }
        return unit;
    }
}
