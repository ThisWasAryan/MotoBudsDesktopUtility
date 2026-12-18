package defpackage;

import com.motorola.motobuds.MotoBudsConnectivityManager;
import com.motorola.motobuds.clients.BudsConfigListenerClient;
import com.motorola.motobuds.clients.BudsStateListenerClient;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Function;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class r2 implements Function {
    public final /* synthetic */ int a;
    public final /* synthetic */ Function1 b;

    public /* synthetic */ r2(int i, Function1 function1) {
        this.a = i;
        this.b = function1;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        int i = this.a;
        Function1 function1 = this.b;
        switch (i) {
            case 0:
                BudsConfigListenerClient budsConfigListenerClient = BudsConfigListenerClient.a;
                return (CopyOnWriteArrayList) ((q2) function1).i(obj);
            case 1:
                BudsStateListenerClient budsStateListenerClient = BudsStateListenerClient.a;
                return (CopyOnWriteArrayList) ((q2) function1).i(obj);
            case 2:
                return ((r4) function1).i(obj);
            case 3:
                String str = MotoBudsConnectivityManager.z;
                return ((g8) function1).i(obj);
            default:
                String str2 = MotoBudsConnectivityManager.z;
                return (Map) ((g8) function1).i(obj);
        }
    }
}
