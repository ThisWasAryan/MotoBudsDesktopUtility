package defpackage;

import com.motorola.motobuds.clients.BudsConfigListenerClient;
import com.motorola.motobuds.clients.BudsStateListenerClient;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class q2 implements Function1 {
    public final /* synthetic */ int f;
    public final /* synthetic */ Ref.BooleanRef g;

    public /* synthetic */ q2(Ref.BooleanRef booleanRef, int i) {
        this.f = i;
        this.g = booleanRef;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        int i = this.f;
        Ref.BooleanRef booleanRef = this.g;
        String str = (String) obj;
        switch (i) {
            case 0:
                BudsConfigListenerClient budsConfigListenerClient = BudsConfigListenerClient.a;
                str.getClass();
                booleanRef.f = true;
                break;
            default:
                BudsStateListenerClient budsStateListenerClient = BudsStateListenerClient.a;
                str.getClass();
                booleanRef.f = true;
                break;
        }
        return new CopyOnWriteArrayList();
    }
}
