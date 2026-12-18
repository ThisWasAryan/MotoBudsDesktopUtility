package androidx.work;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.lifecycle.MutableLiveData;
import androidx.work.Operation;
import androidx.work.Tracer;
import androidx.work.impl.utils.taskexecutor.SerialExecutor;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"work-runtime_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class OperationKt {
    public static final Operation a(final ConfigurationKt$createDefaultTracer$tracer$1 configurationKt$createDefaultTracer$tracer$1, final String str, final SerialExecutor serialExecutor, final Function0 function0) {
        configurationKt$createDefaultTracer$tracer$1.getClass();
        serialExecutor.getClass();
        final MutableLiveData mutableLiveData = new MutableLiveData(Operation.b);
        return new OperationImpl(mutableLiveData, CallbackToFutureAdapter.a(new CallbackToFutureAdapter.Resolver() { // from class: xa
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.Resolver
            public final Object b(final CallbackToFutureAdapter.Completer completer) {
                final Tracer tracer = configurationKt$createDefaultTracer$tracer$1;
                final String str2 = str;
                final Function0 function1 = function0;
                final MutableLiveData mutableLiveData2 = mutableLiveData;
                serialExecutor.execute(new Runnable() { // from class: ya
                    @Override // java.lang.Runnable
                    public final void run() {
                        String str3 = str2;
                        Function0 function2 = function1;
                        MutableLiveData mutableLiveData3 = mutableLiveData2;
                        CallbackToFutureAdapter.Completer completer2 = completer;
                        Tracer tracer2 = tracer;
                        boolean zIsEnabled = tracer2.isEnabled();
                        if (zIsEnabled) {
                            try {
                                tracer2.a(str3);
                            } catch (Throwable th) {
                                if (zIsEnabled) {
                                    tracer2.b();
                                }
                                throw th;
                            }
                        }
                        try {
                            function2.invoke();
                            Operation.State.SUCCESS success = Operation.a;
                            mutableLiveData3.i(success);
                            completer2.a(success);
                        } catch (Throwable th2) {
                            mutableLiveData3.i(new Operation.State.FAILURE(th2));
                            completer2.c(th2);
                        }
                        if (zIsEnabled) {
                            tracer2.b();
                        }
                    }
                });
                return Unit.a;
            }
        }));
    }
}
