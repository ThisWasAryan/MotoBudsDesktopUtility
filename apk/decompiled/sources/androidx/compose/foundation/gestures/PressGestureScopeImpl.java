package androidx.compose.foundation.gestures;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.unit.Density;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.sync.MutexImpl;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/gestures/PressGestureScopeImpl;", "Landroidx/compose/foundation/gestures/PressGestureScope;", "Landroidx/compose/ui/unit/Density;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class PressGestureScopeImpl implements PressGestureScope, Density {
    public final /* synthetic */ Density f;
    public boolean g;
    public boolean h;
    public final MutexImpl i = new MutexImpl();

    public PressGestureScopeImpl(Density density) {
        this.f = density;
    }

    @Override // androidx.compose.ui.unit.FontScaling
    /* JADX INFO: renamed from: B0 */
    public final float getG() {
        return this.f.getG();
    }

    @Override // androidx.compose.ui.unit.Density
    public final float G0(float f) {
        return this.f.G0(f);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.compose.foundation.gestures.PressGestureScope
    public final Object I(ContinuationImpl continuationImpl) {
        PressGestureScopeImpl$tryAwaitRelease$1 pressGestureScopeImpl$tryAwaitRelease$1;
        if (continuationImpl instanceof PressGestureScopeImpl$tryAwaitRelease$1) {
            pressGestureScopeImpl$tryAwaitRelease$1 = (PressGestureScopeImpl$tryAwaitRelease$1) continuationImpl;
            int i = pressGestureScopeImpl$tryAwaitRelease$1.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                pressGestureScopeImpl$tryAwaitRelease$1.l = i - Integer.MIN_VALUE;
            } else {
                pressGestureScopeImpl$tryAwaitRelease$1 = new PressGestureScopeImpl$tryAwaitRelease$1(this, continuationImpl);
            }
        } else {
            pressGestureScopeImpl$tryAwaitRelease$1 = new PressGestureScopeImpl$tryAwaitRelease$1(this, continuationImpl);
        }
        Object obj = pressGestureScopeImpl$tryAwaitRelease$1.j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = pressGestureScopeImpl$tryAwaitRelease$1.l;
        if (i2 == 0) {
            ResultKt.b(obj);
            if (!this.g && !this.h) {
                pressGestureScopeImpl$tryAwaitRelease$1.i = this;
                pressGestureScopeImpl$tryAwaitRelease$1.l = 1;
                if (this.i.a(pressGestureScopeImpl$tryAwaitRelease$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
            return Boolean.valueOf(this.g);
        }
        if (i2 != 1) {
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        this = (PressGestureScopeImpl) pressGestureScopeImpl$tryAwaitRelease$1.i;
        ResultKt.b(obj);
        this.i.d(null);
        return Boolean.valueOf(this.g);
    }

    @Override // androidx.compose.ui.unit.Density
    public final int U0(long j) {
        return this.f.U0(j);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(ContinuationImpl continuationImpl) {
        PressGestureScopeImpl$reset$1 pressGestureScopeImpl$reset$1;
        if (continuationImpl instanceof PressGestureScopeImpl$reset$1) {
            pressGestureScopeImpl$reset$1 = (PressGestureScopeImpl$reset$1) continuationImpl;
            int i = pressGestureScopeImpl$reset$1.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                pressGestureScopeImpl$reset$1.l = i - Integer.MIN_VALUE;
            } else {
                pressGestureScopeImpl$reset$1 = new PressGestureScopeImpl$reset$1(this, continuationImpl);
            }
        } else {
            pressGestureScopeImpl$reset$1 = new PressGestureScopeImpl$reset$1(this, continuationImpl);
        }
        Object obj = pressGestureScopeImpl$reset$1.j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = pressGestureScopeImpl$reset$1.l;
        if (i2 == 0) {
            ResultKt.b(obj);
            pressGestureScopeImpl$reset$1.i = this;
            pressGestureScopeImpl$reset$1.l = 1;
            if (this.i.a(pressGestureScopeImpl$reset$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = (PressGestureScopeImpl) pressGestureScopeImpl$reset$1.i;
            ResultKt.b(obj);
        }
        this.g = false;
        this.h = false;
        return Unit.a;
    }

    @Override // androidx.compose.ui.unit.Density
    public final int b1(float f) {
        return this.f.b1(f);
    }

    @Override // androidx.compose.ui.unit.FontScaling
    public final long d(float f) {
        return this.f.d(f);
    }

    @Override // androidx.compose.ui.unit.Density
    public final long f(long j) {
        return this.f.f(j);
    }

    @Override // androidx.compose.ui.unit.Density
    /* JADX INFO: renamed from: getDensity */
    public final float getF() {
        return this.f.getF();
    }

    @Override // androidx.compose.ui.unit.FontScaling
    public final float h(long j) {
        return this.f.h(j);
    }

    @Override // androidx.compose.ui.unit.Density
    public final long l(float f) {
        return this.f.l(f);
    }

    @Override // androidx.compose.ui.unit.Density
    public final float n(int i) {
        return this.f.n(i);
    }

    @Override // androidx.compose.ui.unit.Density
    public final float o(float f) {
        return this.f.o(f);
    }

    @Override // androidx.compose.ui.unit.Density
    public final float p1(long j) {
        return this.f.p1(j);
    }

    @Override // androidx.compose.ui.unit.Density
    public final long w(long j) {
        return this.f.w(j);
    }
}
