package coil3.util;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.LifecycleOwner;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"coil-core_release"}, k = 2, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class LifecyclesKt {
    /* JADX WARN: Code duplicated, block: B:28:0x0076  */
    /* JADX WARN: Code duplicated, block: B:34:0x0085  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(Lifecycle lifecycle, ContinuationImpl continuationImpl) throws Throwable {
        LifecyclesKt$awaitStarted$1 lifecyclesKt$awaitStarted$1;
        Lifecycle lifecycle2;
        Ref.ObjectRef objectRef;
        Throwable th;
        LifecycleObserver lifecycleObserver;
        LifecycleObserver lifecycleObserver2;
        if (continuationImpl instanceof LifecyclesKt$awaitStarted$1) {
            lifecyclesKt$awaitStarted$1 = (LifecyclesKt$awaitStarted$1) continuationImpl;
            int i = lifecyclesKt$awaitStarted$1.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                lifecyclesKt$awaitStarted$1.l = i - Integer.MIN_VALUE;
            } else {
                lifecyclesKt$awaitStarted$1 = new LifecyclesKt$awaitStarted$1(continuationImpl);
            }
        } else {
            lifecyclesKt$awaitStarted$1 = new LifecyclesKt$awaitStarted$1(continuationImpl);
        }
        Object obj = lifecyclesKt$awaitStarted$1.k;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = lifecyclesKt$awaitStarted$1.l;
        Unit unit = Unit.a;
        if (i2 != 0) {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            objectRef = lifecyclesKt$awaitStarted$1.j;
            lifecycle2 = lifecyclesKt$awaitStarted$1.i;
            try {
                ResultKt.b(obj);
                lifecycleObserver2 = (LifecycleObserver) objectRef.f;
                if (lifecycleObserver2 != null) {
                    lifecycle2.c(lifecycleObserver2);
                }
                return unit;
            } catch (Throwable th2) {
                th = th2;
                lifecycleObserver = (LifecycleObserver) objectRef.f;
                if (lifecycleObserver != null) {
                    lifecycle2.c(lifecycleObserver);
                }
                throw th;
            }
        }
        ResultKt.b(obj);
        if (lifecycle.getD().compareTo(Lifecycle.State.i) >= 0) {
            return unit;
        }
        Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
        try {
            lifecyclesKt$awaitStarted$1.i = lifecycle;
            lifecyclesKt$awaitStarted$1.j = objectRef2;
            lifecyclesKt$awaitStarted$1.l = 1;
            final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, IntrinsicsKt.b(lifecyclesKt$awaitStarted$1));
            cancellableContinuationImpl.r();
            DefaultLifecycleObserver defaultLifecycleObserver = new DefaultLifecycleObserver() { // from class: coil3.util.LifecyclesKt$awaitStarted$2$1
                @Override // androidx.lifecycle.DefaultLifecycleObserver
                public final void G(LifecycleOwner lifecycleOwner) {
                    cancellableContinuationImpl.resumeWith(Unit.a);
                }
            };
            objectRef2.f = defaultLifecycleObserver;
            lifecycle.a(defaultLifecycleObserver);
            if (cancellableContinuationImpl.q() == coroutineSingletons) {
                return coroutineSingletons;
            }
            lifecycle2 = lifecycle;
            objectRef = objectRef2;
            lifecycleObserver2 = (LifecycleObserver) objectRef.f;
            if (lifecycleObserver2 != null) {
                lifecycle2.c(lifecycleObserver2);
            }
            return unit;
        } catch (Throwable th3) {
            lifecycle2 = lifecycle;
            objectRef = objectRef2;
            th = th3;
            lifecycleObserver = (LifecycleObserver) objectRef.f;
            if (lifecycleObserver != null) {
                lifecycle2.c(lifecycleObserver);
            }
            throw th;
        }
    }
}
