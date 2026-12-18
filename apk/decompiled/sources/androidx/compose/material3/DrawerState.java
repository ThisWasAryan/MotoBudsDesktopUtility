package androidx.compose.material3;

import androidx.compose.animation.core.TweenSpec;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.Stable;
import androidx.compose.runtime.StructuralEqualityPolicy;
import androidx.compose.ui.unit.Density;
import defpackage.h9;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Stable
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/material3/DrawerState;", "", "Companion", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class DrawerState {
    public final AnchoredDraggableState a;
    public final ParcelableSnapshotMutableState b;

    /* JADX INFO: renamed from: androidx.compose.material3.DrawerState$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"<anonymous>", "", "it", "Landroidx/compose/material3/DrawerValue;", "invoke", "(Landroidx/compose/material3/DrawerValue;)Ljava/lang/Boolean;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    final class AnonymousClass1 extends Lambda implements Function1<DrawerValue, Boolean> {
        @Override // kotlin.jvm.functions.Function1
        public final /* bridge */ /* synthetic */ Object i(Object obj) {
            return Boolean.TRUE;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/material3/DrawerState$Companion;", "", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    public DrawerState(DrawerValue drawerValue) {
        TweenSpec tweenSpec = NavigationDrawerKt.a;
        this.a = new AnchoredDraggableState(drawerValue, DrawerState$anchoredDraggableState$1.g, new Function0<Float>() { // from class: androidx.compose.material3.DrawerState$anchoredDraggableState$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                DrawerState drawerState = this.g;
                Density density = (Density) drawerState.b.getF();
                if (density != null) {
                    TweenSpec tweenSpec2 = NavigationDrawerKt.a;
                    return Float.valueOf(density.G0(400.0f));
                }
                h9.j(drawerState, ") was not set. Did you use BottomDrawer with the BottomDrawer composable?", "The density on BottomDrawerState (");
                return null;
            }
        }, tweenSpec, NavigationDrawerKt$rememberDrawerState$1.g);
        this.b = SnapshotStateKt.e(null, StructuralEqualityPolicy.a);
    }

    public final Object a(SuspendLambda suspendLambda) {
        TweenSpec tweenSpec = NavigationDrawerKt.a;
        AnchoredDraggableState anchoredDraggableState = this.a;
        Object objB = anchoredDraggableState.b(DrawerValue.f, MutatePriority.f, new DrawerState$animateTo$3(this, anchoredDraggableState.l.d(), tweenSpec, null), suspendLambda);
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        Unit unit = Unit.a;
        if (objB != coroutineSingletons) {
            objB = unit;
        }
        return objB == coroutineSingletons ? objB : unit;
    }
}
