package defpackage;

import com.motorola.motobuds.audioshare.AudioShareBudBeacon;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.ExceptionsConstructorKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class w1 implements Function1 {
    public final /* synthetic */ int f;
    public final /* synthetic */ Function1 g;

    public /* synthetic */ w1(int i, Function1 function1) {
        this.f = i;
        this.g = function1;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        Object failure;
        int i = this.f;
        Function1 function1 = this.g;
        switch (i) {
            case 0:
                AudioShareBudBeacon audioShareBudBeacon = (AudioShareBudBeacon) obj;
                audioShareBudBeacon.getClass();
                function1.i(audioShareBudBeacon);
                return Unit.a;
            default:
                Throwable th = (Throwable) obj;
                int i2 = ExceptionsConstructorKt.a;
                try {
                    Throwable th2 = (Throwable) function1.i(th);
                    boolean zA = Intrinsics.a(th.getMessage(), th2.getMessage());
                    failure = th2;
                    if (!zA) {
                        boolean zA2 = Intrinsics.a(th2.getMessage(), th.toString());
                        failure = th2;
                        if (!zA2) {
                            failure = null;
                        }
                    }
                } catch (Throwable th3) {
                    failure = new Result.Failure(th3);
                }
                return (Throwable) (failure instanceof Result.Failure ? null : failure);
        }
    }
}
