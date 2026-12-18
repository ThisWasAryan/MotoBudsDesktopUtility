package defpackage;

import com.motorola.motobuds.MotoBudsConnectivityManager;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class w9 implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ MotoBudsConnectivityManager g;

    public /* synthetic */ w9(MotoBudsConnectivityManager motoBudsConnectivityManager, int i) {
        this.f = i;
        this.g = motoBudsConnectivityManager;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f;
        MotoBudsConnectivityManager motoBudsConnectivityManager = this.g;
        switch (i) {
            case 0:
                z zVar = motoBudsConnectivityManager.v;
                if (zVar != null) {
                    zVar.invoke(motoBudsConnectivityManager.l, motoBudsConnectivityManager.m);
                }
                break;
            case 1:
                Function1 function1 = motoBudsConnectivityManager.x;
                if (function1 != null) {
                    function1.i(Boolean.valueOf(motoBudsConnectivityManager.g().getAdapter().isEnabled()));
                }
                break;
            default:
                Function1 function2 = motoBudsConnectivityManager.x;
                if (function2 != null) {
                    function2.i(Boolean.valueOf(motoBudsConnectivityManager.g().getAdapter().isEnabled()));
                }
                break;
        }
    }
}
