package androidx.compose.ui.platform;

import android.os.Looper;
import android.view.View;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Latch;
import androidx.compose.runtime.MonotonicFrameClock;
import androidx.compose.runtime.PausableMonotonicFrameClock;
import androidx.compose.runtime.Recomposer;
import androidx.compose.ui.MotionDurationScale;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import defpackage.h9;
import defpackage.j;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.internal.ContextScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements WindowRecomposerFactory {
    @Override // androidx.compose.ui.platform.WindowRecomposerFactory
    public final Recomposer a(final View view) {
        CoroutineContext coroutineContext;
        final PausableMonotonicFrameClock pausableMonotonicFrameClock;
        LinkedHashMap linkedHashMap = WindowRecomposer_androidKt.a;
        CoroutineContext coroutineContext2 = EmptyCoroutineContext.f;
        Lazy lazy = AndroidUiDispatcher.r;
        if (Looper.myLooper() == Looper.getMainLooper()) {
            coroutineContext = (CoroutineContext) AndroidUiDispatcher.r.getValue();
        } else {
            coroutineContext = AndroidUiDispatcher.s.get();
            if (coroutineContext == null) {
                j.m("no AndroidUiDispatcher for this thread");
                return null;
            }
        }
        CoroutineContext coroutineContextG = coroutineContext.G(coroutineContext2);
        MonotonicFrameClock monotonicFrameClock = (MonotonicFrameClock) coroutineContextG.F(MonotonicFrameClock.Key.f);
        if (monotonicFrameClock != null) {
            PausableMonotonicFrameClock pausableMonotonicFrameClock2 = new PausableMonotonicFrameClock(monotonicFrameClock);
            Latch latch = pausableMonotonicFrameClock2.g;
            synchronized (latch.a) {
                latch.d = false;
            }
            pausableMonotonicFrameClock = pausableMonotonicFrameClock2;
        } else {
            pausableMonotonicFrameClock = null;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        CoroutineContext motionDurationScaleImpl = (MotionDurationScale) coroutineContextG.F(MotionDurationScale.Key.f);
        if (motionDurationScaleImpl == null) {
            motionDurationScaleImpl = new MotionDurationScaleImpl();
            objectRef.f = motionDurationScaleImpl;
        }
        if (pausableMonotonicFrameClock != null) {
            coroutineContext2 = pausableMonotonicFrameClock;
        }
        CoroutineContext coroutineContextG2 = coroutineContextG.G(coroutineContext2).G(motionDurationScaleImpl);
        final Recomposer recomposer = new Recomposer(coroutineContextG2);
        synchronized (recomposer.b) {
            recomposer.r = true;
        }
        final ContextScope contextScopeA = CoroutineScopeKt.a(coroutineContextG2);
        LifecycleOwner lifecycleOwnerA = ViewTreeLifecycleOwner.a(view);
        LifecycleRegistry f = lifecycleOwnerA != null ? lifecycleOwnerA.getF() : null;
        if (f == null) {
            h9.t(view, "ViewTreeLifecycleOwner not found from ");
            return null;
        }
        view.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: androidx.compose.ui.platform.WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$1
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View view2) {
                view.removeOnAttachStateChangeListener(this);
                recomposer.w();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View view2) {
            }
        });
        f.a(new LifecycleEventObserver() { // from class: androidx.compose.ui.platform.WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2

            /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
            @Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
            public /* synthetic */ class WhenMappings {
                public static final /* synthetic */ int[] a;

                static {
                    int[] iArr = new int[Lifecycle.Event.values().length];
                    try {
                        iArr[Lifecycle.Event.ON_CREATE.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[Lifecycle.Event.ON_START.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[Lifecycle.Event.ON_STOP.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[Lifecycle.Event.ON_DESTROY.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    try {
                        iArr[Lifecycle.Event.ON_PAUSE.ordinal()] = 5;
                    } catch (NoSuchFieldError unused5) {
                    }
                    try {
                        iArr[Lifecycle.Event.ON_RESUME.ordinal()] = 6;
                    } catch (NoSuchFieldError unused6) {
                    }
                    try {
                        iArr[Lifecycle.Event.ON_ANY.ordinal()] = 7;
                    } catch (NoSuchFieldError unused7) {
                    }
                    a = iArr;
                }
            }

            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void i(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                boolean z;
                int i = WhenMappings.a[event.ordinal()];
                CancellableContinuation cancellableContinuationX = null;
                if (i == 1) {
                    BuildersKt.c(contextScopeA, null, CoroutineStart.i, new WindowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$1(objectRef, recomposer, lifecycleOwner, this, view, null), 1);
                    return;
                }
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return;
                        }
                        recomposer.w();
                        return;
                    } else {
                        Recomposer recomposer2 = recomposer;
                        synchronized (recomposer2.b) {
                            recomposer2.r = true;
                        }
                        return;
                    }
                }
                PausableMonotonicFrameClock pausableMonotonicFrameClock3 = pausableMonotonicFrameClock;
                if (pausableMonotonicFrameClock3 != null) {
                    Latch latch2 = pausableMonotonicFrameClock3.g;
                    synchronized (latch2.a) {
                        try {
                            synchronized (latch2.a) {
                                z = latch2.d;
                            }
                            if (!z) {
                                ArrayList arrayList = latch2.b;
                                latch2.b = latch2.c;
                                latch2.c = arrayList;
                                latch2.d = true;
                                int size = arrayList.size();
                                for (int i2 = 0; i2 < size; i2++) {
                                    ((Continuation) arrayList.get(i2)).resumeWith(Unit.a);
                                }
                                arrayList.clear();
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
                Recomposer recomposer3 = recomposer;
                synchronized (recomposer3.b) {
                    if (recomposer3.r) {
                        recomposer3.r = false;
                        cancellableContinuationX = recomposer3.x();
                    }
                }
                if (cancellableContinuationX != null) {
                    ((CancellableContinuationImpl) cancellableContinuationX).resumeWith(Unit.a);
                }
            }
        });
        return recomposer;
    }
}
