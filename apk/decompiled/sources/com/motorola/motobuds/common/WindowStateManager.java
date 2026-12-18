package com.motorola.motobuds.common;

import android.graphics.Rect;
import android.view.WindowMetrics;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.lifecycle.LifecycleCoroutineScopeImpl;
import androidx.window.layout.DisplayFeature;
import androidx.window.layout.FoldingFeature;
import androidx.window.layout.WindowInfoTracker;
import androidx.window.layout.WindowInfoTrackerImpl;
import androidx.window.layout.WindowLayoutInfo;
import com.motorola.motobuds.ui.activity.BaseActivity;
import defpackage.e3;
import defpackage.l;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Lcom/motorola/motobuds/common/WindowStateManager;", "", "WindowState", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class WindowStateManager {
    public final BaseActivity a;
    public final MutableStateFlow b;
    public final StateFlow c;

    /* JADX INFO: renamed from: com.motorola.motobuds.common.WindowStateManager$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "layoutInfo", "Landroidx/window/layout/WindowLayoutInfo;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "com.motorola.motobuds.common.WindowStateManager$1", f = "WindowStateManager.kt", l = {}, m = "invokeSuspend", v = 2)
    final class AnonymousClass1 extends SuspendLambda implements Function2<WindowLayoutInfo, Continuation<? super Unit>, Object> {
        public /* synthetic */ Object j;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = WindowStateManager.this.new AnonymousClass1(continuation);
            anonymousClass1.j = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            AnonymousClass1 anonymousClass1 = (AnonymousClass1) create((WindowLayoutInfo) obj, (Continuation) obj2);
            Unit unit = Unit.a;
            anonymousClass1.invokeSuspend(unit);
            return unit;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            WindowLayoutInfo windowLayoutInfo = (WindowLayoutInfo) this.j;
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
            ResultKt.b(obj);
            WindowStateManager.this.a(windowLayoutInfo);
            return Unit.a;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @StabilityInferred
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/common/WindowStateManager$WindowState;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* data */ class WindowState {
        public final boolean a;
        public final boolean b;
        public final boolean c;
        public final boolean d;
        public final boolean e;
        public final float f;
        public final float g;
        public final float h;
        public final boolean i;
        public final boolean j;
        public final FoldingFeature.State k;
        public final WindowLayoutInfo l;
        public final boolean m;
        public final boolean n;
        public final boolean o;

        public WindowState(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, float f, float f2, float f3, boolean z6, boolean z7, FoldingFeature.State state, WindowLayoutInfo windowLayoutInfo, boolean z8, boolean z9, int i) {
            boolean z10 = (i & 1) != 0 ? false : z;
            boolean z11 = (i & 2) != 0 ? false : z2;
            boolean z12 = (i & 4) != 0 ? false : z3;
            boolean z13 = (i & 8) != 0 ? false : z4;
            boolean z14 = (i & 16) != 0 ? false : z5;
            float f4 = (i & 32) != 0 ? 0.0f : f;
            float f5 = (i & 64) != 0 ? 0.0f : f2;
            float f6 = (i & 128) == 0 ? f3 : 0.0f;
            boolean z15 = (i & 256) != 0 ? false : z6;
            boolean z16 = (i & 512) != 0 ? false : z7;
            FoldingFeature.State state2 = (i & 1024) != 0 ? null : state;
            WindowLayoutInfo windowLayoutInfo2 = (i & 2048) == 0 ? windowLayoutInfo : null;
            boolean z17 = (i & 4096) != 0 ? false : z8;
            boolean z18 = (i & 8192) != 0 ? false : z9;
            boolean z19 = (Intrinsics.a(state2, FoldingFeature.State.c) || Intrinsics.a(state2, FoldingFeature.State.b)) && (f6 > 600.0f || z16 || z15);
            this.a = z10;
            this.b = z11;
            this.c = z12;
            this.d = z13;
            this.e = z14;
            this.f = f4;
            this.g = f5;
            this.h = f6;
            this.i = z15;
            this.j = z16;
            this.k = state2;
            this.l = windowLayoutInfo2;
            this.m = z17;
            this.n = z18;
            this.o = z19;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof WindowState)) {
                return false;
            }
            WindowState windowState = (WindowState) obj;
            return this.a == windowState.a && this.b == windowState.b && this.c == windowState.c && this.d == windowState.d && this.e == windowState.e && Float.compare(this.f, windowState.f) == 0 && Float.compare(this.g, windowState.g) == 0 && Float.compare(this.h, windowState.h) == 0 && this.i == windowState.i && this.j == windowState.j && Intrinsics.a(this.k, windowState.k) && Intrinsics.a(this.l, windowState.l) && this.m == windowState.m && this.n == windowState.n && this.o == windowState.o;
        }

        public final int hashCode() {
            int iC = l.c(l.c(e3.b(this.h, e3.b(this.g, e3.b(this.f, l.c(l.c(l.c(l.c(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31), 31), 31), 31, this.i), 31, this.j);
            FoldingFeature.State state = this.k;
            int iHashCode = (iC + (state == null ? 0 : state.hashCode())) * 31;
            WindowLayoutInfo windowLayoutInfo = this.l;
            return Boolean.hashCode(this.o) + l.c(l.c((iHashCode + (windowLayoutInfo != null ? windowLayoutInfo.a.hashCode() : 0)) * 31, 31, this.m), 31, this.n);
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder("WindowState(isHostEmbeddingActive=");
            sb.append(this.a);
            sb.append(", isSystemSplitScreen=");
            sb.append(this.b);
            sb.append(", isFreeform=");
            e3.C(sb, this.c, ", isHorizontalOpen=", this.d, ", isVerticalOpen=");
            sb.append(this.e);
            sb.append(", widthDp=");
            sb.append(this.f);
            sb.append(", heightDp=");
            sb.append(this.g);
            sb.append(", smallestWidthDp=");
            sb.append(this.h);
            sb.append(", isFoldableFeature=");
            e3.C(sb, this.i, ", isViewWidthMoreThanHalfScreen=", this.j, ", foldingFeatureState=");
            sb.append(this.k);
            sb.append(", layoutInfo=");
            sb.append(this.l);
            sb.append(", isLandscape=");
            e3.C(sb, this.m, ", isPortrait=", this.n, ", isLargeScreenAndOpen=");
            sb.append(this.o);
            sb.append(")");
            return sb.toString();
        }
    }

    public WindowStateManager(BaseActivity baseActivity, LifecycleCoroutineScopeImpl lifecycleCoroutineScopeImpl) {
        this.a = baseActivity;
        WindowInfoTracker.a.getClass();
        WindowInfoTrackerImpl windowInfoTrackerImplA = WindowInfoTracker.Companion.a(baseActivity);
        MutableStateFlow mutableStateFlowA = StateFlowKt.a(new WindowState(false, false, false, false, false, 0.0f, 0.0f, 0.0f, false, false, null, null, false, false, 32767));
        this.b = mutableStateFlowA;
        this.c = mutableStateFlowA;
        FlowKt.s(new FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1(new AnonymousClass1(null), windowInfoTrackerImplA.a(baseActivity)), lifecycleCoroutineScopeImpl);
    }

    public final void a(WindowLayoutInfo windowLayoutInfo) {
        boolean z;
        BaseActivity baseActivity = this.a;
        WindowMetrics currentWindowMetrics = baseActivity.getWindowManager().getCurrentWindowMetrics();
        currentWindowMetrics.getClass();
        Rect bounds = currentWindowMetrics.getBounds();
        bounds.getClass();
        float f = baseActivity.getResources().getDisplayMetrics().density;
        WindowMetrics maximumWindowMetrics = baseActivity.getWindowManager().getMaximumWindowMetrics();
        maximumWindowMetrics.getClass();
        Rect bounds2 = maximumWindowMetrics.getBounds();
        bounds2.getClass();
        float fWidth = bounds2.width() / f;
        float fWidth2 = bounds.width() / f;
        float fHeight = bounds.height() / f;
        boolean z2 = bounds2.width() > bounds2.height();
        boolean z3 = !z2;
        boolean z4 = (fWidth2 / fWidth) * 100.0f > 50.0f;
        List list = windowLayoutInfo.a;
        boolean zIsEmpty = list.isEmpty();
        boolean z5 = !zIsEmpty;
        boolean zIsInMultiWindowMode = baseActivity.isInMultiWindowMode();
        boolean z6 = zIsInMultiWindowMode && bounds.width() < bounds2.width() && bounds.height() < bounds2.height();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof FoldingFeature) {
                arrayList.add(obj);
            }
        }
        FoldingFeature foldingFeature = (FoldingFeature) CollectionsKt.y(arrayList);
        boolean z7 = foldingFeature == null ? bounds2.width() > bounds2.height() : foldingFeature.d() == FoldingFeature.Orientation.b;
        boolean z8 = (!zIsEmpty || zIsInMultiWindowMode) && z7;
        boolean z9 = (!zIsEmpty || zIsInMultiWindowMode) && !z7;
        float fMin = Math.min(bounds2.width(), bounds2.height()) / f;
        if (list.isEmpty()) {
            z = false;
            break;
        }
        Iterator it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                if (((DisplayFeature) it.next()) instanceof FoldingFeature) {
                    z = true;
                    break;
                }
            } else {
                z = false;
                break;
            }
        }
        this.b.setValue(new WindowState(z5, zIsInMultiWindowMode, z6, z8, z9, fWidth2, fHeight, fMin, z, z4, foldingFeature != null ? foldingFeature.getC() : null, windowLayoutInfo, z2, z3, 16384));
    }
}
