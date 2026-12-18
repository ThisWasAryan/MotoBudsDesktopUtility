package defpackage;

import androidx.concurrent.futures.CallbackToFutureAdapter;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z8 implements Runnable {
    public final /* synthetic */ int f;
    public final /* synthetic */ AtomicBoolean g;
    public final /* synthetic */ CallbackToFutureAdapter.Completer h;
    public final /* synthetic */ Function0 i;

    public /* synthetic */ z8(AtomicBoolean atomicBoolean, CallbackToFutureAdapter.Completer completer, Function0 function0, int i) {
        this.f = i;
        this.g = atomicBoolean;
        this.h = completer;
        this.i = function0;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f;
        Function0 function0 = this.i;
        CallbackToFutureAdapter.Completer completer = this.h;
        AtomicBoolean atomicBoolean = this.g;
        switch (i) {
            case 0:
                if (!atomicBoolean.get()) {
                    try {
                        completer.a(function0.invoke());
                    } catch (Throwable th) {
                        completer.c(th);
                        return;
                    }
                    break;
                }
                break;
            default:
                if (!atomicBoolean.get()) {
                    try {
                        completer.a(function0.invoke());
                    } catch (Throwable th2) {
                        completer.c(th2);
                    }
                    break;
                }
                break;
        }
    }
}
