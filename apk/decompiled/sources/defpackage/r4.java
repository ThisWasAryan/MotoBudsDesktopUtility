package defpackage;

import androidx.sqlite.SQLiteConnection;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class r4 implements Function1 {
    public final /* synthetic */ int f;
    public final /* synthetic */ Function0 g;

    public /* synthetic */ r4(int i, Function0 function0) {
        this.f = i;
        this.g = function0;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        int i = this.f;
        Function0 function0 = this.g;
        switch (i) {
            case 0:
                break;
            case 1:
                ((SQLiteConnection) obj).getClass();
                break;
            default:
                obj.getClass();
                break;
        }
        return function0.invoke();
    }
}
