package androidx.compose.foundation.text.modifiers;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.text.TextDragObserver;
import androidx.compose.foundation.text.selection.MouseSelectionObserver;
import androidx.compose.foundation.text.selection.MultiWidgetSelectionDelegate;
import androidx.compose.foundation.text.selection.Selectable;
import androidx.compose.foundation.text.selection.SelectionAdjustment;
import androidx.compose.foundation.text.selection.SelectionGesturesKt;
import androidx.compose.foundation.text.selection.SelectionRegistrar;
import androidx.compose.foundation.text.selection.SelectionRegistrarKt;
import androidx.compose.runtime.RememberObserver;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerHoverIconModifierElement;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.text.TextLayoutResult;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/text/modifiers/SelectionController;", "Landroidx/compose/runtime/RememberObserver;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class SelectionController implements RememberObserver {
    public final long f;
    public final SelectionRegistrar g;
    public final long h;
    public StaticTextSelectionParams i = StaticTextSelectionParams.c;
    public Selectable j;
    public final Modifier k;

    public SelectionController(final long j, final SelectionRegistrar selectionRegistrar, long j2) {
        this.f = j;
        this.g = selectionRegistrar;
        this.h = j2;
        final SelectionController$modifier$1 selectionController$modifier$1 = new SelectionController$modifier$1(this);
        TextDragObserver textDragObserver = new TextDragObserver() { // from class: androidx.compose.foundation.text.modifiers.SelectionControllerKt$makeSelectionModifier$longPressDragObserver$1
            public long a;
            public long b;

            {
                long j3 = Offset.b;
                this.a = j3;
                this.b = j3;
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            public final void a(long j3) {
                LayoutCoordinates layoutCoordinates = (LayoutCoordinates) ((SelectionController$modifier$1) selectionController$modifier$1).invoke();
                SelectionRegistrar selectionRegistrar2 = selectionRegistrar;
                if (layoutCoordinates != null) {
                    if (!layoutCoordinates.p()) {
                        return;
                    }
                    selectionRegistrar2.f(layoutCoordinates, j3, SelectionAdjustment.Companion.c, true);
                    this.a = j3;
                }
                if (SelectionRegistrarKt.a(selectionRegistrar2, j)) {
                    this.b = Offset.b;
                }
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            public final void b() {
                long j3 = j;
                SelectionRegistrar selectionRegistrar2 = selectionRegistrar;
                if (SelectionRegistrarKt.a(selectionRegistrar2, j3)) {
                    selectionRegistrar2.b();
                }
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            public final void e(long j3) {
                LayoutCoordinates layoutCoordinates = (LayoutCoordinates) ((SelectionController$modifier$1) selectionController$modifier$1).invoke();
                if (layoutCoordinates == null || !layoutCoordinates.p()) {
                    return;
                }
                SelectionRegistrar selectionRegistrar2 = selectionRegistrar;
                if (SelectionRegistrarKt.a(selectionRegistrar2, j)) {
                    long jG = Offset.g(this.b, j3);
                    this.b = jG;
                    long jG2 = Offset.g(this.a, jG);
                    if (selectionRegistrar2.h(layoutCoordinates, jG2, this.a, SelectionAdjustment.Companion.e, true)) {
                        this.a = jG2;
                        this.b = Offset.b;
                    }
                }
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            public final void onCancel() {
                long j3 = j;
                SelectionRegistrar selectionRegistrar2 = selectionRegistrar;
                if (SelectionRegistrarKt.a(selectionRegistrar2, j3)) {
                    selectionRegistrar2.b();
                }
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            public final void c() {
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            public final void d() {
            }
        };
        this.k = SelectionGesturesKt.e(Modifier.Companion.f, new MouseSelectionObserver() { // from class: androidx.compose.foundation.text.modifiers.SelectionControllerKt$makeSelectionModifier$mouseSelectionObserver$1
            public long a = Offset.b;

            @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
            public final boolean a(long j3, SelectionAdjustment selectionAdjustment) {
                LayoutCoordinates layoutCoordinates = (LayoutCoordinates) ((SelectionController$modifier$1) selectionController$modifier$1).invoke();
                if (layoutCoordinates == null || !layoutCoordinates.p()) {
                    return false;
                }
                SelectionRegistrar selectionRegistrar2 = selectionRegistrar;
                selectionRegistrar2.f(layoutCoordinates, j3, selectionAdjustment, false);
                this.a = j3;
                return SelectionRegistrarKt.a(selectionRegistrar2, j);
            }

            @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
            public final void b() {
                selectionRegistrar.b();
            }

            @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
            public final boolean c(long j3, SelectionAdjustment selectionAdjustment) {
                LayoutCoordinates layoutCoordinates = (LayoutCoordinates) ((SelectionController$modifier$1) selectionController$modifier$1).invoke();
                if (layoutCoordinates == null) {
                    return true;
                }
                if (!layoutCoordinates.p()) {
                    return false;
                }
                SelectionRegistrar selectionRegistrar2 = selectionRegistrar;
                if (!SelectionRegistrarKt.a(selectionRegistrar2, j)) {
                    return false;
                }
                if (!selectionRegistrar2.h(layoutCoordinates, j3, this.a, selectionAdjustment, false)) {
                    return true;
                }
                this.a = j3;
                return true;
            }
        }, textDragObserver).K(new PointerHoverIconModifierElement());
    }

    @Override // androidx.compose.runtime.RememberObserver
    public final void b() {
        Selectable selectable = this.j;
        if (selectable != null) {
            this.g.g(selectable);
            this.j = null;
        }
    }

    @Override // androidx.compose.runtime.RememberObserver
    public final void c() {
        Selectable selectable = this.j;
        if (selectable != null) {
            this.g.g(selectable);
            this.j = null;
        }
    }

    @Override // androidx.compose.runtime.RememberObserver
    public final void d() {
        this.j = this.g.d(new MultiWidgetSelectionDelegate(this.f, new Function0<LayoutCoordinates>() { // from class: androidx.compose.foundation.text.modifiers.SelectionController$onRemembered$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.g.i.a;
            }
        }, new Function0<TextLayoutResult>() { // from class: androidx.compose.foundation.text.modifiers.SelectionController$onRemembered$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.g.i.b;
            }
        }));
    }
}
