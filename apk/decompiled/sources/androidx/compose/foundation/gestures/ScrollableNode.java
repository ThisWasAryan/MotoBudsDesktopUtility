package androidx.compose.foundation.gestures;

import android.view.KeyEvent;
import androidx.compose.animation.SplineBasedFloatDecayAnimationSpec;
import androidx.compose.animation.core.DecayAnimationSpecKt;
import androidx.compose.foundation.FocusedBoundsObserverNode;
import androidx.compose.foundation.OverscrollEffect;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.relocation.BringIntoViewResponderNode;
import androidx.compose.ui.focus.FocusProperties;
import androidx.compose.ui.focus.FocusPropertiesModifierNode;
import androidx.compose.ui.focus.FocusTargetNode;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import androidx.compose.ui.input.key.KeyInputModifierNode;
import androidx.compose.ui.input.key.Key_androidKt;
import androidx.compose.ui.input.nestedscroll.NestedScrollDispatcher;
import androidx.compose.ui.input.nestedscroll.NestedScrollNode;
import androidx.compose.ui.input.nestedscroll.NestedScrollNodeKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.modifier.ProvidableModifierLocal;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.ObserverModifierNode;
import androidx.compose.ui.node.ObserverModifierNodeKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.Density;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.BuildersKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u0005¨\u0006\u0006"}, d2 = {"Landroidx/compose/foundation/gestures/ScrollableNode;", "Landroidx/compose/ui/node/DelegatingNode;", "Landroidx/compose/ui/node/ObserverModifierNode;", "Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "Landroidx/compose/ui/focus/FocusPropertiesModifierNode;", "Landroidx/compose/ui/input/key/KeyInputModifierNode;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class ScrollableNode extends DelegatingNode implements ObserverModifierNode, CompositionLocalConsumerModifierNode, FocusPropertiesModifierNode, KeyInputModifierNode {
    public MutableInteractionSource A;
    public final NestedScrollDispatcher B;
    public final DefaultFlingBehavior C;
    public final ScrollingLogic D;
    public final ScrollableNestedScrollConnection E;
    public final ContentInViewNode F;
    public final ModifierLocalScrollableContainerProvider G;
    public final ScrollableGesturesNode H;
    public ScrollableState u;
    public Orientation v;
    public OverscrollEffect w;
    public boolean x;
    public boolean y;
    public FlingBehavior z;

    public ScrollableNode(ScrollableState scrollableState, Orientation orientation, OverscrollEffect overscrollEffect, boolean z, boolean z2, FlingBehavior flingBehavior, MutableInteractionSource mutableInteractionSource, BringIntoViewSpec bringIntoViewSpec) {
        this.u = scrollableState;
        this.v = orientation;
        this.w = overscrollEffect;
        this.x = z;
        this.y = z2;
        this.z = flingBehavior;
        this.A = mutableInteractionSource;
        NestedScrollDispatcher nestedScrollDispatcher = new NestedScrollDispatcher();
        this.B = nestedScrollDispatcher;
        DefaultFlingBehavior defaultFlingBehavior = new DefaultFlingBehavior(DecayAnimationSpecKt.c(new SplineBasedFloatDecayAnimationSpec(ScrollableKt.f)));
        this.C = defaultFlingBehavior;
        ScrollableState scrollableState2 = this.u;
        Orientation orientation2 = this.v;
        FlingBehavior flingBehavior2 = defaultFlingBehavior;
        OverscrollEffect overscrollEffect2 = this.w;
        boolean z3 = this.y;
        FlingBehavior flingBehavior3 = this.z;
        ScrollingLogic scrollingLogic = new ScrollingLogic(scrollableState2, orientation2, overscrollEffect2, z3, flingBehavior3 != null ? flingBehavior3 : flingBehavior2, nestedScrollDispatcher);
        this.D = scrollingLogic;
        ScrollableNestedScrollConnection scrollableNestedScrollConnection = new ScrollableNestedScrollConnection(scrollingLogic, this.x);
        this.E = scrollableNestedScrollConnection;
        ContentInViewNode contentInViewNode = new ContentInViewNode(this.v, this.u, this.y, bringIntoViewSpec);
        N1(contentInViewNode);
        this.F = contentInViewNode;
        ModifierLocalScrollableContainerProvider modifierLocalScrollableContainerProvider = new ModifierLocalScrollableContainerProvider(this.x);
        N1(modifierLocalScrollableContainerProvider);
        this.G = modifierLocalScrollableContainerProvider;
        ProvidableModifierLocal providableModifierLocal = NestedScrollNodeKt.a;
        N1(new NestedScrollNode(scrollableNestedScrollConnection, nestedScrollDispatcher));
        N1(new FocusTargetNode());
        N1(new BringIntoViewResponderNode(contentInViewNode));
        N1(new FocusedBoundsObserverNode(new Function1<LayoutCoordinates, Unit>() { // from class: androidx.compose.foundation.gestures.ScrollableNode.1
            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                ScrollableNode.this.F.y = (LayoutCoordinates) obj;
                return Unit.a;
            }
        }));
        ScrollableGesturesNode scrollableGesturesNode = new ScrollableGesturesNode(scrollingLogic, this.v, this.x, nestedScrollDispatcher, this.A);
        N1(scrollableGesturesNode);
        this.H = scrollableGesturesNode;
    }

    @Override // androidx.compose.ui.input.key.KeyInputModifierNode
    public final boolean A(KeyEvent keyEvent) {
        return false;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void G1() {
        this.C.a = DecayAnimationSpecKt.c(new SplineBasedFloatDecayAnimationSpec((Density) CompositionLocalConsumerModifierNodeKt.a(this, CompositionLocalsKt.e)));
        ObserverModifierNodeKt.a(this, new Function0<Unit>() { // from class: androidx.compose.foundation.gestures.ScrollableNode$onAttach$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                CompositionLocalConsumerModifierNodeKt.a(this.g, CompositionLocalsKt.e);
                return Unit.a;
            }
        });
    }

    @Override // androidx.compose.ui.node.ObserverModifierNode
    public final void T0() {
        this.C.a = DecayAnimationSpecKt.c(new SplineBasedFloatDecayAnimationSpec((Density) CompositionLocalConsumerModifierNodeKt.a(this, CompositionLocalsKt.e)));
    }

    @Override // androidx.compose.ui.focus.FocusPropertiesModifierNode
    public final void W(FocusProperties focusProperties) {
        focusProperties.d(false);
    }

    @Override // androidx.compose.ui.input.key.KeyInputModifierNode
    public final boolean e0(KeyEvent keyEvent) {
        long jA;
        if (!this.x) {
            return false;
        }
        if ((!Key.a(Key_androidKt.a(keyEvent.getKeyCode()), Key.l) && !Key.a(Key_androidKt.a(keyEvent.getKeyCode()), Key.k)) || KeyEvent_androidKt.b(keyEvent) != 2 || keyEvent.isCtrlPressed()) {
            return false;
        }
        Orientation orientation = this.v;
        Orientation orientation2 = Orientation.f;
        ContentInViewNode contentInViewNode = this.F;
        if (orientation == orientation2) {
            int i = (int) (contentInViewNode.B & 4294967295L);
            jA = OffsetKt.a(0.0f, Key.a(Key_androidKt.a(keyEvent.getKeyCode()), Key.k) ? i : -i);
        } else {
            int i2 = (int) (contentInViewNode.B >> 32);
            jA = OffsetKt.a(Key.a(Key_androidKt.a(keyEvent.getKeyCode()), Key.k) ? i2 : -i2, 0.0f);
        }
        BuildersKt.c(B1(), null, null, new ScrollableNode$onKeyEvent$1$1(this.D, jA, null), 3);
        return true;
    }
}
