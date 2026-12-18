package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.TextDragObserver;
import androidx.compose.foundation.text.TextFieldState;
import androidx.compose.foundation.text.TextLayoutResultProxy;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerImpl;
import androidx.compose.runtime.RecomposeScopeImpl;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"foundation_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class TextFieldSelectionManagerKt {

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Handle.values().length];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[2] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public static final void a(final boolean z, final ResolvedTextDirection resolvedTextDirection, final TextFieldSelectionManager textFieldSelectionManager, Composer composer, final int i) {
        ComposerImpl composerImplO = composer.o(-1344558920);
        Boolean boolValueOf = Boolean.valueOf(z);
        composerImplO.e(511388516);
        boolean zI = composerImplO.I(boolValueOf) | composerImplO.I(textFieldSelectionManager);
        Object objF = composerImplO.f();
        if (zI || objF == Composer.Companion.a) {
            objF = new TextDragObserver() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManager$handleDragObserver$1
                @Override // androidx.compose.foundation.text.TextDragObserver
                public final void b() {
                    TextFieldSelectionManager textFieldSelectionManager2 = textFieldSelectionManager;
                    textFieldSelectionManager2.o.setValue(null);
                    textFieldSelectionManager2.p.setValue(null);
                    textFieldSelectionManager2.n(true);
                }

                @Override // androidx.compose.foundation.text.TextDragObserver
                public final void c() {
                    TextFieldSelectionManager textFieldSelectionManager2 = textFieldSelectionManager;
                    textFieldSelectionManager2.o.setValue(null);
                    textFieldSelectionManager2.p.setValue(null);
                    textFieldSelectionManager2.n(true);
                }

                @Override // androidx.compose.foundation.text.TextDragObserver
                public final void d() {
                    TextLayoutResultProxy textLayoutResultProxyD;
                    boolean z2 = z;
                    Handle handle = z2 ? Handle.g : Handle.h;
                    TextFieldSelectionManager textFieldSelectionManager2 = textFieldSelectionManager;
                    textFieldSelectionManager2.o.setValue(handle);
                    long jA = SelectionHandlesKt.a(textFieldSelectionManager2.h(z2));
                    TextFieldState textFieldState = textFieldSelectionManager2.d;
                    if (textFieldState == null || (textLayoutResultProxyD = textFieldState.d()) == null) {
                        return;
                    }
                    long jE = textLayoutResultProxyD.e(jA);
                    textFieldSelectionManager2.l = jE;
                    textFieldSelectionManager2.p.setValue(new Offset(jE));
                    textFieldSelectionManager2.n = Offset.b;
                    textFieldSelectionManager2.q = -1;
                    TextFieldState textFieldState2 = textFieldSelectionManager2.d;
                    if (textFieldState2 != null) {
                        textFieldState2.q.setValue(Boolean.TRUE);
                    }
                    textFieldSelectionManager2.n(false);
                }

                @Override // androidx.compose.foundation.text.TextDragObserver
                public final void e(long j) {
                    TextFieldSelectionManager textFieldSelectionManager2 = textFieldSelectionManager;
                    long jG = Offset.g(textFieldSelectionManager2.n, j);
                    textFieldSelectionManager2.n = jG;
                    textFieldSelectionManager2.p.setValue(new Offset(Offset.g(textFieldSelectionManager2.l, jG)));
                    TextFieldValue textFieldValueI = textFieldSelectionManager2.i();
                    Offset offsetG = textFieldSelectionManager2.g();
                    offsetG.getClass();
                    TextFieldSelectionManager.a(textFieldSelectionManager2, textFieldValueI, offsetG.a, false, z, SelectionAdjustment.Companion.e, true);
                    textFieldSelectionManager2.n(false);
                }

                @Override // androidx.compose.foundation.text.TextDragObserver
                public final void onCancel() {
                }

                @Override // androidx.compose.foundation.text.TextDragObserver
                public final void a(long j) {
                }
            };
            composerImplO.C(objF);
        }
        composerImplO.T(false);
        TextDragObserver textDragObserver = (TextDragObserver) objF;
        AndroidSelectionHandles_androidKt.b(new OffsetProvider() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManagerKt$TextFieldSelectionHandle$1
            @Override // androidx.compose.foundation.text.selection.OffsetProvider
            public final long b() {
                return textFieldSelectionManager.h(z);
            }
        }, z, resolvedTextDirection, TextRange.g(textFieldSelectionManager.i().b), SuspendingPointerInputFilterKt.a(Modifier.Companion.f, textDragObserver, new TextFieldSelectionManagerKt$TextFieldSelectionHandle$2(textDragObserver, null)), composerImplO, 48);
        RecomposeScopeImpl recomposeScopeImplV = composerImplO.V();
        if (recomposeScopeImplV != null) {
            recomposeScopeImplV.d = new Function2<Composer, Integer, Unit>(z, resolvedTextDirection, textFieldSelectionManager, i) { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManagerKt$TextFieldSelectionHandle$3
                public final /* synthetic */ boolean g;
                public final /* synthetic */ ResolvedTextDirection h;
                public final /* synthetic */ TextFieldSelectionManager i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    ((Number) obj2).intValue();
                    int iA = RecomposeScopeImplKt.a(519);
                    TextFieldSelectionManagerKt.a(this.g, this.h, this.i, (Composer) obj, iA);
                    return Unit.a;
                }
            };
        }
    }

    public static final boolean b(TextFieldSelectionManager textFieldSelectionManager, boolean z) {
        LayoutCoordinates layoutCoordinatesC;
        TextFieldState textFieldState = textFieldSelectionManager.d;
        if (textFieldState == null || (layoutCoordinatesC = textFieldState.c()) == null) {
            return false;
        }
        return SelectionManagerKt.a(textFieldSelectionManager.h(z), SelectionManagerKt.c(layoutCoordinatesC));
    }
}
