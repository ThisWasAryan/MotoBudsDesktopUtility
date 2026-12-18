package androidx.compose.foundation.relocation;

import androidx.compose.foundation.gestures.ContentInViewNode;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.modifier.ModifierLocalMap;
import androidx.compose.ui.modifier.ModifierLocalModifierNodeKt;
import androidx.compose.ui.modifier.SingleLocalMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/relocation/BringIntoViewResponderNode;", "Landroidx/compose/foundation/relocation/BringIntoViewChildNode;", "Landroidx/compose/foundation/relocation/BringIntoViewParent;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class BringIntoViewResponderNode extends BringIntoViewChildNode implements BringIntoViewParent {
    public BringIntoViewResponder u;
    public final SingleLocalMap v = ModifierLocalModifierNodeKt.a(new Pair(BringIntoViewKt.a, this));

    public BringIntoViewResponderNode(ContentInViewNode contentInViewNode) {
        this.u = contentInViewNode;
    }

    public static final Rect N1(BringIntoViewResponderNode bringIntoViewResponderNode, LayoutCoordinates layoutCoordinates, Function0 function0) {
        Rect rect;
        LayoutCoordinates layoutCoordinates2 = bringIntoViewResponderNode.t;
        if (layoutCoordinates2 == null || !layoutCoordinates2.p()) {
            layoutCoordinates2 = null;
        }
        if (layoutCoordinates2 != null) {
            if (!layoutCoordinates.p()) {
                layoutCoordinates = null;
            }
            if (layoutCoordinates != null && (rect = (Rect) function0.invoke()) != null) {
                return rect.k(layoutCoordinates2.r(layoutCoordinates, false).f());
            }
        }
        return null;
    }

    @Override // androidx.compose.foundation.relocation.BringIntoViewParent
    public final Object T(final LayoutCoordinates layoutCoordinates, final Function0 function0, ContinuationImpl continuationImpl) {
        Object objC = CoroutineScopeKt.c(new BringIntoViewResponderNode$bringChildIntoView$2(this, layoutCoordinates, function0, new Function0<Rect>() { // from class: androidx.compose.foundation.relocation.BringIntoViewResponderNode$bringChildIntoView$parentRect$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                LayoutCoordinates layoutCoordinates2 = layoutCoordinates;
                Function0 function1 = function0;
                BringIntoViewResponderNode bringIntoViewResponderNode = this.g;
                Rect rectN1 = BringIntoViewResponderNode.N1(bringIntoViewResponderNode, layoutCoordinates2, function1);
                if (rectN1 != null) {
                    return bringIntoViewResponderNode.u.p0(rectN1);
                }
                return null;
            }
        }, null), continuationImpl);
        return objC == CoroutineSingletons.f ? objC : Unit.a;
    }

    @Override // androidx.compose.ui.modifier.ModifierLocalModifierNode
    public final ModifierLocalMap x0() {
        return this.v;
    }
}
