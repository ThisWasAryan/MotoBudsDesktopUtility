package androidx.compose.foundation.text2.input.internal.selection;

import androidx.compose.animation.core.Animatable;
import androidx.compose.foundation.MagnifierNode;
import androidx.compose.foundation.Magnifier_androidKt;
import androidx.compose.foundation.PlatformMagnifierFactoryApi29Impl;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.text.selection.SelectionMagnifierKt;
import androidx.compose.foundation.text2.input.internal.TextLayoutState;
import androidx.compose.foundation.text2.input.internal.TransformedTextFieldState;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.StructuralEqualityPolicy;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DpSize;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobSupport;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/selection/TextFieldMagnifierNodeImpl28;", "Landroidx/compose/foundation/text2/input/internal/selection/TextFieldMagnifierNode;", "Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class TextFieldMagnifierNodeImpl28 extends TextFieldMagnifierNode implements CompositionLocalConsumerModifierNode {
    public final MagnifierNode A;
    public Job B;
    public TransformedTextFieldState u;
    public TextFieldSelectionState v;
    public TextLayoutState w;
    public boolean x;
    public final ParcelableSnapshotMutableState y;
    public final Animatable z;

    public TextFieldMagnifierNodeImpl28(TransformedTextFieldState transformedTextFieldState, TextFieldSelectionState textFieldSelectionState, TextLayoutState textLayoutState, boolean z) {
        this.u = transformedTextFieldState;
        this.v = textFieldSelectionState;
        this.w = textLayoutState;
        this.x = z;
        ParcelableSnapshotMutableState parcelableSnapshotMutableStateE = SnapshotStateKt.e(new IntSize(0L), StructuralEqualityPolicy.a);
        this.y = parcelableSnapshotMutableStateE;
        this.z = new Animatable(new Offset(TextFieldMagnifierKt.a(this.u, this.v, this.w, ((IntSize) parcelableSnapshotMutableStateE.getF()).a)), SelectionMagnifierKt.b, new Offset(SelectionMagnifierKt.c), 8);
        Function1<Density, Offset> function1 = new Function1<Density, Offset>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldMagnifierNodeImpl28$magnifierNode$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                return new Offset(((Offset) this.g.z.d()).a);
            }
        };
        Function1<DpSize, Unit> function2 = new Function1<DpSize, Unit>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldMagnifierNodeImpl28$magnifierNode$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                long j = ((DpSize) obj).a;
                StaticProvidableCompositionLocal staticProvidableCompositionLocal = CompositionLocalsKt.e;
                TextFieldMagnifierNodeImpl28 textFieldMagnifierNodeImpl28 = this.g;
                Density density = (Density) CompositionLocalConsumerModifierNodeKt.a(textFieldMagnifierNodeImpl28, staticProvidableCompositionLocal);
                textFieldMagnifierNodeImpl28.y.setValue(new IntSize(IntSizeKt.a(density.b1(DpSize.b(j)), density.b1(DpSize.a(j)))));
                return Unit.a;
            }
        };
        long j = DpSize.c;
        SemanticsPropertyKey semanticsPropertyKey = Magnifier_androidKt.a;
        MagnifierNode magnifierNode = new MagnifierNode(function1, function2, j, PlatformMagnifierFactoryApi29Impl.a);
        N1(magnifierNode);
        this.A = magnifierNode;
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void G1() {
        P1();
    }

    @Override // androidx.compose.foundation.text2.input.internal.selection.TextFieldMagnifierNode
    public final void O1(TransformedTextFieldState transformedTextFieldState, TextFieldSelectionState textFieldSelectionState, TextLayoutState textLayoutState, boolean z) {
        TransformedTextFieldState transformedTextFieldState2 = this.u;
        TextFieldSelectionState textFieldSelectionState2 = this.v;
        TextLayoutState textLayoutState2 = this.w;
        boolean z2 = this.x;
        this.u = transformedTextFieldState;
        this.v = textFieldSelectionState;
        this.w = textLayoutState;
        this.x = z;
        if (Intrinsics.a(transformedTextFieldState, transformedTextFieldState2) && Intrinsics.a(textFieldSelectionState, textFieldSelectionState2) && Intrinsics.a(textLayoutState, textLayoutState2) && z == z2) {
            return;
        }
        P1();
    }

    public final void P1() {
        Job job = this.B;
        if (job != null) {
            ((JobSupport) job).i(null);
        }
        this.B = null;
        if (this.x) {
            SemanticsPropertyKey semanticsPropertyKey = Magnifier_androidKt.a;
            this.B = BuildersKt.c(B1(), null, null, new TextFieldMagnifierNodeImpl28$restartAnimationJob$1(this, null), 3);
        }
    }

    @Override // androidx.compose.foundation.text2.input.internal.selection.TextFieldMagnifierNode, androidx.compose.ui.node.SemanticsModifierNode
    public final void m1(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        this.A.m1(semanticsPropertyReceiver);
    }

    @Override // androidx.compose.foundation.text2.input.internal.selection.TextFieldMagnifierNode, androidx.compose.ui.node.DrawModifierNode
    public final void r(LayoutNodeDrawScope layoutNodeDrawScope) {
        layoutNodeDrawScope.v1();
        this.A.r(layoutNodeDrawScope);
    }

    @Override // androidx.compose.foundation.text2.input.internal.selection.TextFieldMagnifierNode, androidx.compose.ui.layout.OnGloballyPositionedModifier
    public final void x(NodeCoordinator nodeCoordinator) {
        this.A.x(nodeCoordinator);
    }
}
