package androidx.compose.foundation.layout;

import android.graphics.Insets;
import android.os.CancellationSignal;
import android.view.View;
import android.view.WindowInsetsAnimationControlListener;
import android.view.WindowInsetsAnimationController;
import android.view.WindowInsetsController;
import androidx.annotation.RequiresApi;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Velocity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.DispatchException;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobSupport;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/layout/WindowInsetsNestedScrollConnection;", "Landroidx/compose/ui/input/nestedscroll/NestedScrollConnection;", "Landroid/view/WindowInsetsAnimationControlListener;", "foundation-layout_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
final class WindowInsetsNestedScrollConnection implements NestedScrollConnection, WindowInsetsAnimationControlListener {
    public final AndroidWindowInsets f;
    public final View g;
    public final SideCalculator h;
    public final Density i;
    public WindowInsetsAnimationController j;
    public boolean k;
    public final CancellationSignal l = new CancellationSignal();
    public float m;
    public Job n;
    public CancellableContinuationImpl o;

    /* JADX INFO: renamed from: androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection$onReady$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "it", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    final class AnonymousClass1 extends Lambda implements Function1<Throwable, Unit> {
        public static final AnonymousClass1 g = new AnonymousClass1(1);

        @Override // kotlin.jvm.functions.Function1
        public final /* bridge */ /* synthetic */ Object i(Object obj) {
            return Unit.a;
        }
    }

    public WindowInsetsNestedScrollConnection(AndroidWindowInsets androidWindowInsets, View view, SideCalculator sideCalculator, Density density) {
        this.f = androidWindowInsets;
        this.g = view;
        this.h = sideCalculator;
        this.i = density;
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    public final long A0(long j, int i) {
        return c(this.h.a(Offset.d(j), Offset.e(j)), j);
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    public final Object M(long j, long j2, Continuation continuation) {
        return b(j2, this.h.c(Velocity.b(j2), Velocity.c(j2)), true, (ContinuationImpl) continuation);
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    public final Object Q0(long j, Continuation continuation) {
        return b(j, this.h.a(Velocity.b(j), Velocity.c(j)), false, (ContinuationImpl) continuation);
    }

    @Override // androidx.compose.ui.input.nestedscroll.NestedScrollConnection
    public final long X(long j, int i, long j2) {
        return c(this.h.c(Offset.d(j2), Offset.e(j2)), j2);
    }

    public final void a() throws DispatchException {
        WindowInsetsAnimationController windowInsetsAnimationController;
        WindowInsetsAnimationController windowInsetsAnimationController2 = this.j;
        if (windowInsetsAnimationController2 != null && windowInsetsAnimationController2.isReady() && (windowInsetsAnimationController = this.j) != null) {
            windowInsetsAnimationController.finish(((Boolean) this.f.d.getF()).booleanValue());
        }
        this.j = null;
        CancellableContinuationImpl cancellableContinuationImpl = this.o;
        if (cancellableContinuationImpl != null) {
            cancellableContinuationImpl.B(null, WindowInsetsNestedScrollConnection$animationEnded$1.g);
        }
        this.o = null;
        Job job = this.n;
        if (job != null) {
            ((JobSupport) job).B(new WindowInsetsAnimationCancelledException());
        }
        this.n = null;
        this.m = 0.0f;
        this.k = false;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0177, code lost:
    
        if (kotlinx.coroutines.CoroutineScopeKt.c(r15, r8) == r9) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01af, code lost:
    
        if (kotlinx.coroutines.CoroutineScopeKt.c(r15, r8) == r9) goto L77;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(long r27, float r29, boolean r30, kotlin.coroutines.jvm.internal.ContinuationImpl r31) {
        /*
            Method dump skipped, instruction units count: 448
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.layout.WindowInsetsNestedScrollConnection.b(long, float, boolean, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final long c(float f, long j) {
        Job job = this.n;
        if (job != null) {
            ((JobSupport) job).B(new WindowInsetsAnimationCancelledException());
            this.n = null;
        }
        WindowInsetsAnimationController windowInsetsAnimationController = this.j;
        if (f != 0.0f) {
            AndroidWindowInsets androidWindowInsets = this.f;
            if (((Boolean) androidWindowInsets.d.getF()).booleanValue() != (f > 0.0f) || windowInsetsAnimationController != null) {
                SideCalculator sideCalculator = this.h;
                if (windowInsetsAnimationController == null) {
                    this.m = 0.0f;
                    if (!this.k) {
                        this.k = true;
                        WindowInsetsController windowInsetsController = this.g.getWindowInsetsController();
                        if (windowInsetsController != null) {
                            windowInsetsController.controlWindowInsetsAnimation(androidWindowInsets.a, -1L, null, this.l, this);
                        }
                    }
                    return sideCalculator.f(j);
                }
                int iB = sideCalculator.b(windowInsetsAnimationController.getHiddenStateInsets());
                int iB2 = sideCalculator.b(windowInsetsAnimationController.getShownStateInsets());
                Insets currentInsets = windowInsetsAnimationController.getCurrentInsets();
                int iB3 = sideCalculator.b(currentInsets);
                if (iB3 == (f > 0.0f ? iB2 : iB)) {
                    this.m = 0.0f;
                    return Offset.b;
                }
                float f2 = iB3 + f + this.m;
                int iC = RangesKt.c(MathKt.b(f2), iB, iB2);
                this.m = f2 - MathKt.b(f2);
                if (iC != iB3) {
                    windowInsetsAnimationController.setInsetsAndAlpha(sideCalculator.g(currentInsets, iC), 1.0f, 0.0f);
                }
                return sideCalculator.f(j);
            }
        }
        return Offset.b;
    }

    @Override // android.view.WindowInsetsAnimationControlListener
    public final void onCancelled(WindowInsetsAnimationController windowInsetsAnimationController) throws DispatchException {
        a();
    }

    @Override // android.view.WindowInsetsAnimationControlListener
    public final void onFinished(WindowInsetsAnimationController windowInsetsAnimationController) throws DispatchException {
        a();
    }

    @Override // android.view.WindowInsetsAnimationControlListener
    public final void onReady(WindowInsetsAnimationController windowInsetsAnimationController, int i) throws DispatchException {
        this.j = windowInsetsAnimationController;
        this.k = false;
        CancellableContinuationImpl cancellableContinuationImpl = this.o;
        if (cancellableContinuationImpl != null) {
            cancellableContinuationImpl.B(windowInsetsAnimationController, AnonymousClass1.g);
        }
        this.o = null;
    }
}
