package androidx.compose.ui.platform;

import android.view.View;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Recomposer;
import androidx.lifecycle.LifecycleOwner;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "androidx.compose.ui.platform.WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1", f = "WindowRecomposer.android.kt", l = {394}, m = "invokeSuspend")
final class WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public /* synthetic */ Object k;
    public final /* synthetic */ Ref.ObjectRef l;
    public final /* synthetic */ Recomposer m;
    public final /* synthetic */ LifecycleOwner n;
    public final /* synthetic */ WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2 o;
    public final /* synthetic */ View p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1(Ref.ObjectRef objectRef, Recomposer recomposer, LifecycleOwner lifecycleOwner, WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2 windowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2, View view, Continuation continuation) {
        super(2, continuation);
        this.l = objectRef;
        this.m = recomposer;
        this.n = lifecycleOwner;
        this.o = windowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2;
        this.p = view;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1 windowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1 = new WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1(this.l, this.m, this.n, this.o, this.p, continuation);
        windowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1.k = obj;
        return windowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x006c  */
    /* JADX WARN: Code duplicated, block: B:35:0x007f  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Job job;
        Job jobC;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2 windowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2 = this.o;
        LifecycleOwner lifecycleOwner = this.n;
        if (i != 0) {
            if (i != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            job = (Job) this.k;
            try {
                ResultKt.b(obj);
                if (job != null) {
                    job.i(null);
                }
                lifecycleOwner.getK().c(windowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2);
                return Unit.a;
            } catch (Throwable th) {
                th = th;
                if (job != null) {
                    job.i(null);
                }
                lifecycleOwner.getK().c(windowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2);
                throw th;
            }
        }
        ResultKt.b(obj);
        CoroutineScope coroutineScope = (CoroutineScope) this.k;
        try {
            MotionDurationScaleImpl motionDurationScaleImpl = (MotionDurationScaleImpl) this.l.f;
            if (motionDurationScaleImpl != null) {
                StateFlow stateFlowA = WindowRecomposer_androidKt.a(this.p.getContext().getApplicationContext());
                try {
                    motionDurationScaleImpl.f.l(((Number) stateFlowA.getValue()).floatValue());
                    jobC = BuildersKt.c(coroutineScope, null, null, new WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1$1$1(stateFlowA, motionDurationScaleImpl, null), 3);
                } catch (Throwable th2) {
                    th = th2;
                    job = null;
                    if (job != null) {
                        job.i(null);
                    }
                    lifecycleOwner.getK().c(windowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2);
                    throw th;
                }
            } else {
                jobC = null;
            }
            try {
                Recomposer recomposer = this.m;
                this.k = jobC;
                this.j = 1;
                if (recomposer.G(this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                job = jobC;
                if (job != null) {
                    job.i(null);
                }
                lifecycleOwner.getK().c(windowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2);
                return Unit.a;
            } catch (Throwable th3) {
                Job job2 = jobC;
                th = th3;
                job = job2;
                if (job != null) {
                    job.i(null);
                }
                lifecycleOwner.getK().c(windowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2);
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
        }
    }
}
