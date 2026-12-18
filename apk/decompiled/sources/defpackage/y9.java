package defpackage;

import com.motorola.motobuds.MotoBudsConnectivityManager;
import com.motorola.motobuds.interfaces.BudConnectionStateListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class y9 implements Function1 {
    public final /* synthetic */ int f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ String h;

    public /* synthetic */ y9(int i, String str, boolean z) {
        this.f = i;
        this.g = z;
        this.h = str;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        int i = this.f;
        Unit unit = Unit.a;
        String str = this.h;
        boolean z = this.g;
        BudConnectionStateListener budConnectionStateListener = (BudConnectionStateListener) obj;
        switch (i) {
            case 0:
                String str2 = MotoBudsConnectivityManager.z;
                budConnectionStateListener.getClass();
                budConnectionStateListener.a(str, z);
                break;
            default:
                String str3 = MotoBudsConnectivityManager.z;
                budConnectionStateListener.getClass();
                budConnectionStateListener.b(str, z);
                break;
        }
        return unit;
    }
}
