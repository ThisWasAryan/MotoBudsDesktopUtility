package androidx.compose.foundation.text2.input.internal.selection;

import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.TextFieldCursorKt;
import androidx.compose.foundation.text.selection.Selection;
import androidx.compose.foundation.text.selection.SelectionAdjustment;
import androidx.compose.foundation.text.selection.SelectionHandlesKt;
import androidx.compose.foundation.text.selection.SelectionLayout;
import androidx.compose.foundation.text.selection.SelectionLayoutKt;
import androidx.compose.foundation.text.selection.SelectionManagerKt;
import androidx.compose.foundation.text.selection.TextSelectionDelegateKt;
import androidx.compose.foundation.text2.input.InputTransformation;
import androidx.compose.foundation.text2.input.TextFieldCharSequence;
import androidx.compose.foundation.text2.input.TextFieldState;
import androidx.compose.foundation.text2.input.internal.EditingBuffer;
import androidx.compose.foundation.text2.input.internal.TextLayoutState;
import androidx.compose.foundation.text2.input.internal.TextLayoutStateKt;
import androidx.compose.foundation.text2.input.internal.TransformedTextFieldState;
import androidx.compose.foundation.text2.input.internal.undo.TextFieldEditUndoBehavior;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.StructuralEqualityPolicy;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.snapshots.Snapshot;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.platform.ClipboardManager;
import androidx.compose.ui.platform.TextToolbar;
import androidx.compose.ui.platform.TextToolbarStatus;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.MultiParagraph;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.style.ResolvedTextDirection;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/selection/TextFieldSelectionState;", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class TextFieldSelectionState {
    public final TransformedTextFieldState a;
    public final TextLayoutState b;
    public Density c;
    public boolean d;
    public boolean e;
    public boolean f;
    public HapticFeedback g;
    public TextToolbar h;
    public ClipboardManager i;
    public final ParcelableSnapshotMutableState j = SnapshotStateKt.e(Boolean.TRUE, StructuralEqualityPolicy.a);
    public final ParcelableSnapshotMutableState k;
    public final ParcelableSnapshotMutableState l;
    public final ParcelableSnapshotMutableState m;
    public final ParcelableSnapshotMutableState n;
    public final ParcelableSnapshotMutableState o;
    public SelectionLayout p;
    public int q;
    public final State r;
    public final State s;
    public final State t;
    public final State u;
    public final State v;

    public TextFieldSelectionState(TransformedTextFieldState transformedTextFieldState, TextLayoutState textLayoutState, Density density, boolean z, boolean z2, boolean z3) {
        this.a = transformedTextFieldState;
        this.b = textLayoutState;
        this.c = density;
        this.d = z;
        this.e = z2;
        this.f = z3;
        long j = Offset.d;
        this.k = SnapshotStateKt.e(new Offset(j), StructuralEqualityPolicy.a);
        this.l = SnapshotStateKt.e(new Offset(j), StructuralEqualityPolicy.a);
        this.m = SnapshotStateKt.e(null, StructuralEqualityPolicy.a);
        this.n = SnapshotStateKt.e(Boolean.FALSE, StructuralEqualityPolicy.a);
        this.o = SnapshotStateKt.e(TextToolbarState.f, StructuralEqualityPolicy.a);
        this.q = -1;
        this.r = SnapshotStateKt.d(new Function0<TextFieldHandleState>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$cursorHandle$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                TextFieldSelectionState textFieldSelectionState = this.g;
                TextFieldCharSequence textFieldCharSequenceC = textFieldSelectionState.a.c();
                return (((Boolean) textFieldSelectionState.n.getF()).booleanValue() && TextRange.c(textFieldCharSequenceC.getG()) && textFieldCharSequenceC.length() > 0 && (textFieldSelectionState.m() == Handle.f || ((Boolean) textFieldSelectionState.s.getF()).booleanValue())) ? new TextFieldHandleState(true, textFieldSelectionState.l().b(), ResolvedTextDirection.f, false) : TextFieldHandleState.e;
            }
        });
        this.s = SnapshotStateKt.c(SnapshotStateKt.l(), new Function0<Boolean>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$cursorHandleInBounds$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                TextFieldSelectionState textFieldSelectionState = this.g;
                Snapshot snapshotA = Snapshot.Companion.a();
                try {
                    Snapshot snapshotJ = snapshotA.j();
                    try {
                        long jB = textFieldSelectionState.l().b();
                        Snapshot.p(snapshotJ);
                        snapshotA.c();
                        LayoutCoordinates layoutCoordinatesP = textFieldSelectionState.p();
                        return Boolean.valueOf(layoutCoordinatesP != null ? SelectionManagerKt.a(jB, SelectionManagerKt.c(layoutCoordinatesP)) : false);
                    } catch (Throwable th) {
                        Snapshot.p(snapshotJ);
                        throw th;
                    }
                } catch (Throwable th2) {
                    snapshotA.c();
                    throw th2;
                }
            }
        });
        this.t = SnapshotStateKt.d(new Function0<Rect>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$cursorRect$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                float f;
                TextFieldSelectionState textFieldSelectionState = this.g;
                TextLayoutResult textLayoutResultB = textFieldSelectionState.b.b();
                if (textLayoutResultB != null) {
                    TextFieldCharSequence textFieldCharSequenceC = textFieldSelectionState.a.c();
                    if (TextRange.c(textFieldCharSequenceC.getG())) {
                        Rect rectC = textLayoutResultB.c((int) (textFieldCharSequenceC.getG() >> 32));
                        float fG0 = textFieldSelectionState.c.G0(TextFieldCursorKt.b);
                        if (textLayoutResultB.a.h == LayoutDirection.f) {
                            f = (fG0 / 2.0f) + rectC.a;
                        } else {
                            f = rectC.c - (fG0 / 2.0f);
                        }
                        float f2 = fG0 / 2.0f;
                        float f3 = ((int) (textLayoutResultB.c >> 32)) - f2;
                        if (f > f3) {
                            f = f3;
                        }
                        if (f < f2) {
                            f = f2;
                        }
                        return new Rect(f - f2, rectC.b, f + f2, rectC.d);
                    }
                }
                return Rect.e;
            }
        });
        this.u = SnapshotStateKt.d(new Function0<TextFieldHandleState>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$startSelectionHandle$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TextFieldSelectionState.d(this.g, true);
            }
        });
        this.v = SnapshotStateKt.d(new Function0<TextFieldHandleState>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$endSelectionHandle$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TextFieldSelectionState.d(this.g, false);
            }
        });
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static final Object a(final TextFieldSelectionState textFieldSelectionState, PointerInputScope pointerInputScope, ContinuationImpl continuationImpl) throws Throwable {
        TextFieldSelectionState$detectCursorHandleDragGestures$1 textFieldSelectionState$detectCursorHandleDragGestures$1;
        Throwable th;
        Ref.LongRef longRef;
        TextFieldSelectionState textFieldSelectionState2;
        Ref.LongRef longRef2;
        if (continuationImpl instanceof TextFieldSelectionState$detectCursorHandleDragGestures$1) {
            textFieldSelectionState$detectCursorHandleDragGestures$1 = (TextFieldSelectionState$detectCursorHandleDragGestures$1) continuationImpl;
            int i = textFieldSelectionState$detectCursorHandleDragGestures$1.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                textFieldSelectionState$detectCursorHandleDragGestures$1.n = i - Integer.MIN_VALUE;
            } else {
                textFieldSelectionState$detectCursorHandleDragGestures$1 = new TextFieldSelectionState$detectCursorHandleDragGestures$1(textFieldSelectionState, continuationImpl);
            }
        } else {
            textFieldSelectionState$detectCursorHandleDragGestures$1 = new TextFieldSelectionState$detectCursorHandleDragGestures$1(textFieldSelectionState, continuationImpl);
        }
        TextFieldSelectionState$detectCursorHandleDragGestures$1 textFieldSelectionState$detectCursorHandleDragGestures$2 = textFieldSelectionState$detectCursorHandleDragGestures$1;
        Object obj = textFieldSelectionState$detectCursorHandleDragGestures$2.l;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = textFieldSelectionState$detectCursorHandleDragGestures$2.n;
        if (i2 != 0) {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            longRef2 = textFieldSelectionState$detectCursorHandleDragGestures$2.k;
            longRef = textFieldSelectionState$detectCursorHandleDragGestures$2.j;
            textFieldSelectionState2 = textFieldSelectionState$detectCursorHandleDragGestures$2.i;
            try {
                ResultKt.b(obj);
                j(textFieldSelectionState2, longRef, longRef2);
                return Unit.a;
            } catch (Throwable th2) {
                th = th2;
                j(textFieldSelectionState2, longRef, longRef2);
                throw th;
            }
        }
        ResultKt.b(obj);
        final Ref.LongRef longRef3 = new Ref.LongRef();
        long j = Offset.d;
        longRef3.f = j;
        final Ref.LongRef longRef4 = new Ref.LongRef();
        longRef4.f = j;
        try {
            Function1<Offset, Unit> function1 = new Function1<Offset, Unit>(textFieldSelectionState) { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$detectCursorHandleDragGestures$2
                public final /* synthetic */ TextFieldSelectionState h;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                    this.h = textFieldSelectionState;
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object i(Object obj2) {
                    long j2 = ((Offset) obj2).a;
                    TextFieldSelectionState textFieldSelectionState3 = this.h;
                    long jA = SelectionHandlesKt.a(textFieldSelectionState3.l().b());
                    Ref.LongRef longRef5 = longRef3;
                    longRef5.f = jA;
                    longRef4.f = Offset.b;
                    textFieldSelectionState3.j.setValue(Boolean.TRUE);
                    LayoutCoordinates layoutCoordinatesP = textFieldSelectionState3.p();
                    textFieldSelectionState3.k.setValue(new Offset(layoutCoordinatesP != null ? SelectionManagerKt.c(layoutCoordinatesP).f() : Offset.d));
                    TextFieldSelectionState.e(textFieldSelectionState3, Handle.f, longRef5.f);
                    return Unit.a;
                }
            };
            Function0<Unit> function0 = new Function0<Unit>(textFieldSelectionState) { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$detectCursorHandleDragGestures$3
                public final /* synthetic */ TextFieldSelectionState i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                    this.i = textFieldSelectionState;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    TextFieldSelectionState.j(this.i, longRef3, longRef4);
                    return Unit.a;
                }
            };
            Function0<Unit> function2 = new Function0<Unit>(textFieldSelectionState) { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$detectCursorHandleDragGestures$4
                public final /* synthetic */ TextFieldSelectionState i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                    this.i = textFieldSelectionState;
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    TextFieldSelectionState.j(this.i, longRef3, longRef4);
                    return Unit.a;
                }
            };
            Function2<PointerInputChange, Offset, Unit> function3 = new Function2<PointerInputChange, Offset, Unit>(textFieldSelectionState) { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$detectCursorHandleDragGestures$5
                public final /* synthetic */ TextFieldSelectionState h;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                    this.h = textFieldSelectionState;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    PointerInputChange pointerInputChange = (PointerInputChange) obj2;
                    long j2 = ((Offset) obj3).a;
                    Ref.LongRef longRef5 = longRef4;
                    long jG = Offset.g(longRef5.f, j2);
                    longRef5.f = jG;
                    long jG2 = Offset.g(longRef3.f, jG);
                    TextFieldSelectionState textFieldSelectionState3 = this.h;
                    TextFieldSelectionState.e(textFieldSelectionState3, Handle.f, jG2);
                    TransformedTextFieldState transformedTextFieldState = textFieldSelectionState3.a;
                    TextLayoutResult textLayoutResultB = textFieldSelectionState3.b.b();
                    if (textLayoutResultB != null) {
                        int iB = textLayoutResultB.b.b(textFieldSelectionState3.n());
                        long jA = TextRangeKt.a(iB, iB);
                        if (!TextRange.b(jA, transformedTextFieldState.c().getG())) {
                            pointerInputChange.a();
                            HapticFeedback hapticFeedback = textFieldSelectionState3.g;
                            if (hapticFeedback != null) {
                                hapticFeedback.a();
                            }
                            transformedTextFieldState.g(jA);
                        }
                    }
                    return Unit.a;
                }
            };
            textFieldSelectionState$detectCursorHandleDragGestures$2.i = textFieldSelectionState;
            textFieldSelectionState$detectCursorHandleDragGestures$2.j = longRef3;
            textFieldSelectionState$detectCursorHandleDragGestures$2.k = longRef4;
            textFieldSelectionState$detectCursorHandleDragGestures$2.n = 1;
            if (DragGestureDetectorKt.c(pointerInputScope, function1, function0, function2, function3, textFieldSelectionState$detectCursorHandleDragGestures$2) == coroutineSingletons) {
                return coroutineSingletons;
            }
            textFieldSelectionState2 = textFieldSelectionState;
            longRef = longRef3;
            longRef2 = longRef4;
            j(textFieldSelectionState2, longRef, longRef2);
            return Unit.a;
        } catch (Throwable th3) {
            th = th3;
            longRef = longRef3;
            textFieldSelectionState2 = textFieldSelectionState;
            longRef2 = longRef4;
            j(textFieldSelectionState2, longRef, longRef2);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:34:0x009f  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:8:0x0016  */
    public static final Object b(final TextFieldSelectionState textFieldSelectionState, PointerInputScope pointerInputScope, final boolean z, ContinuationImpl continuationImpl) throws Throwable {
        TextFieldSelectionState$detectSelectionHandleDragGestures$1 textFieldSelectionState$detectSelectionHandleDragGestures$1;
        final Handle handle;
        Ref.LongRef longRef;
        Ref.LongRef longRef2;
        if (continuationImpl instanceof TextFieldSelectionState$detectSelectionHandleDragGestures$1) {
            textFieldSelectionState$detectSelectionHandleDragGestures$1 = (TextFieldSelectionState$detectSelectionHandleDragGestures$1) continuationImpl;
            int i = textFieldSelectionState$detectSelectionHandleDragGestures$1.o;
            if ((i & Integer.MIN_VALUE) != 0) {
                textFieldSelectionState$detectSelectionHandleDragGestures$1.o = i - Integer.MIN_VALUE;
            } else {
                textFieldSelectionState$detectSelectionHandleDragGestures$1 = new TextFieldSelectionState$detectSelectionHandleDragGestures$1(textFieldSelectionState, continuationImpl);
            }
        } else {
            textFieldSelectionState$detectSelectionHandleDragGestures$1 = new TextFieldSelectionState$detectSelectionHandleDragGestures$1(textFieldSelectionState, continuationImpl);
        }
        TextFieldSelectionState$detectSelectionHandleDragGestures$1 textFieldSelectionState$detectSelectionHandleDragGestures$2 = textFieldSelectionState$detectSelectionHandleDragGestures$1;
        Object obj = textFieldSelectionState$detectSelectionHandleDragGestures$2.m;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = textFieldSelectionState$detectSelectionHandleDragGestures$2.o;
        if (i2 != 0) {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Handle handle2 = textFieldSelectionState$detectSelectionHandleDragGestures$2.l;
            longRef = textFieldSelectionState$detectSelectionHandleDragGestures$2.k;
            longRef2 = textFieldSelectionState$detectSelectionHandleDragGestures$2.j;
            TextFieldSelectionState textFieldSelectionState2 = textFieldSelectionState$detectSelectionHandleDragGestures$2.i;
            try {
                ResultKt.b(obj);
                handle = handle2;
                textFieldSelectionState = textFieldSelectionState2;
                if (textFieldSelectionState.m() == handle) {
                    k(textFieldSelectionState, longRef2, longRef);
                }
                return Unit.a;
            } catch (Throwable th) {
                th = th;
                handle = handle2;
                textFieldSelectionState = textFieldSelectionState2;
                if (textFieldSelectionState.m() == handle) {
                    k(textFieldSelectionState, longRef2, longRef);
                }
                throw th;
            }
        }
        ResultKt.b(obj);
        final Ref.LongRef longRef3 = new Ref.LongRef();
        longRef3.f = Offset.d;
        final Ref.LongRef longRef4 = new Ref.LongRef();
        longRef4.f = Offset.b;
        handle = z ? Handle.g : Handle.h;
        try {
            try {
                Function1<Offset, Unit> function1 = new Function1<Offset, Unit>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$detectSelectionHandleDragGestures$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public final Object i(Object obj2) {
                        long j = ((Offset) obj2).a;
                        boolean z2 = z;
                        TextFieldSelectionState textFieldSelectionState3 = textFieldSelectionState;
                        long jA = SelectionHandlesKt.a(textFieldSelectionState3.o(z2));
                        longRef3.f = jA;
                        TextFieldSelectionState.e(textFieldSelectionState3, handle, jA);
                        longRef4.f = Offset.b;
                        textFieldSelectionState3.q = -1;
                        return Unit.a;
                    }
                };
                longRef3 = longRef3;
                longRef4 = longRef4;
                Function0<Unit> function0 = new Function0<Unit>(textFieldSelectionState) { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$detectSelectionHandleDragGestures$3
                    public final /* synthetic */ TextFieldSelectionState h;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                        this.h = textFieldSelectionState;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        TextFieldSelectionState.k(this.h, longRef3, longRef4);
                        return Unit.a;
                    }
                };
                Function0<Unit> function2 = new Function0<Unit>(textFieldSelectionState) { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$detectSelectionHandleDragGestures$4
                    public final /* synthetic */ TextFieldSelectionState h;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                        this.h = textFieldSelectionState;
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        TextFieldSelectionState.k(this.h, longRef3, longRef4);
                        return Unit.a;
                    }
                };
                Function2<PointerInputChange, Offset, Unit> function3 = new Function2<PointerInputChange, Offset, Unit>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$detectSelectionHandleDragGestures$5
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        int iB;
                        int iB2;
                        long j = ((Offset) obj3).a;
                        Ref.LongRef longRef5 = longRef4;
                        longRef5.f = Offset.g(longRef5.f, j);
                        TextFieldSelectionState textFieldSelectionState3 = textFieldSelectionState;
                        TextLayoutState textLayoutState = textFieldSelectionState3.b;
                        TransformedTextFieldState transformedTextFieldState = textFieldSelectionState3.a;
                        TextLayoutResult textLayoutResultB = textLayoutState.b();
                        if (textLayoutResultB != null) {
                            MultiParagraph multiParagraph = textLayoutResultB.b;
                            TextFieldSelectionState.e(textFieldSelectionState3, handle, Offset.g(longRef3.f, longRef5.f));
                            boolean z2 = z;
                            if (z2) {
                                iB = multiParagraph.b(textFieldSelectionState3.n());
                            } else {
                                long g = transformedTextFieldState.c().getG();
                                int i3 = TextRange.c;
                                iB = (int) (g >> 32);
                            }
                            int i4 = iB;
                            if (z2) {
                                long g2 = transformedTextFieldState.c().getG();
                                int i5 = TextRange.c;
                                iB2 = (int) (g2 & 4294967295L);
                            } else {
                                iB2 = multiParagraph.b(textFieldSelectionState3.n());
                            }
                            int i6 = iB2;
                            long g3 = transformedTextFieldState.c().getG();
                            long jY = textFieldSelectionState3.y(transformedTextFieldState.c(), i4, i6, z, SelectionAdjustment.Companion.e);
                            if (TextRange.c(g3) || !TextRange.c(jY)) {
                                transformedTextFieldState.g(jY);
                            }
                        }
                        return Unit.a;
                    }
                };
                textFieldSelectionState$detectSelectionHandleDragGestures$2.i = textFieldSelectionState;
                textFieldSelectionState$detectSelectionHandleDragGestures$2.j = longRef3;
                textFieldSelectionState$detectSelectionHandleDragGestures$2.k = longRef4;
                textFieldSelectionState$detectSelectionHandleDragGestures$2.l = handle;
                textFieldSelectionState$detectSelectionHandleDragGestures$2.o = 1;
                if (DragGestureDetectorKt.c(pointerInputScope, function1, function0, function2, function3, textFieldSelectionState$detectSelectionHandleDragGestures$2) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                longRef = longRef4;
                longRef2 = longRef3;
                if (textFieldSelectionState.m() == handle) {
                    k(textFieldSelectionState, longRef2, longRef);
                }
                return Unit.a;
            } catch (Throwable th2) {
                th = th2;
                longRef3 = longRef3;
                longRef4 = longRef4;
                longRef = longRef4;
                longRef2 = longRef3;
                if (textFieldSelectionState.m() == handle) {
                    k(textFieldSelectionState, longRef2, longRef);
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public static final Object c(TextFieldSelectionState textFieldSelectionState, PointerInputScope pointerInputScope, SuspendLambda suspendLambda) {
        Object objF0 = pointerInputScope.f0(new TextFieldSelectionState$detectTouchMode$2(textFieldSelectionState, null), suspendLambda);
        return objF0 == CoroutineSingletons.f ? objF0 : Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0046  */
    public static final TextFieldHandleState d(TextFieldSelectionState textFieldSelectionState, boolean z) {
        boolean z2;
        Handle handle = z ? Handle.g : Handle.h;
        TextLayoutResult textLayoutResultB = textFieldSelectionState.b.b();
        if (textLayoutResultB == null) {
            return TextFieldHandleState.e;
        }
        long g = textFieldSelectionState.a.c().getG();
        if (TextRange.c(g)) {
            return TextFieldHandleState.e;
        }
        long jO = textFieldSelectionState.o(z);
        if (textFieldSelectionState.m() == handle) {
            z2 = true;
        } else {
            LayoutCoordinates layoutCoordinatesP = textFieldSelectionState.p();
            if (layoutCoordinatesP != null ? SelectionManagerKt.a(jO, SelectionManagerKt.c(layoutCoordinatesP)) : false) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        if (!z2) {
            return TextFieldHandleState.e;
        }
        ResolvedTextDirection resolvedTextDirectionA = textLayoutResultB.a(z ? (int) (g >> 32) : Math.max(((int) (4294967295L & g)) - 1, 0));
        boolean zG = TextRange.g(g);
        LayoutCoordinates layoutCoordinatesP2 = textFieldSelectionState.p();
        if (layoutCoordinatesP2 != null) {
            jO = TextLayoutStateKt.a(jO, SelectionManagerKt.c(layoutCoordinatesP2));
        }
        return new TextFieldHandleState(true, jO, resolvedTextDirectionA, zG);
    }

    public static final void e(TextFieldSelectionState textFieldSelectionState, Handle handle, long j) {
        textFieldSelectionState.m.setValue(handle);
        textFieldSelectionState.l.setValue(new Offset(j));
    }

    public static final void j(TextFieldSelectionState textFieldSelectionState, Ref.LongRef longRef, Ref.LongRef longRef2) {
        if (OffsetKt.c(longRef.f)) {
            int i = Offset.e;
            long j = Offset.d;
            longRef.f = j;
            longRef2.f = j;
            textFieldSelectionState.f();
        }
    }

    public static final void k(TextFieldSelectionState textFieldSelectionState, Ref.LongRef longRef, Ref.LongRef longRef2) {
        if (OffsetKt.c(longRef.f)) {
            textFieldSelectionState.f();
            longRef.f = Offset.d;
            longRef2.f = Offset.b;
            textFieldSelectionState.q = -1;
        }
    }

    public final void f() {
        this.m.setValue(null);
        long j = Offset.d;
        this.l.setValue(new Offset(j));
        this.k.setValue(new Offset(j));
    }

    public final void g(boolean z) {
        TransformedTextFieldState transformedTextFieldState = this.a;
        TextFieldCharSequence textFieldCharSequenceC = transformedTextFieldState.c();
        if (TextRange.c(textFieldCharSequenceC.getG())) {
            return;
        }
        ClipboardManager clipboardManager = this.i;
        if (clipboardManager != null) {
            clipboardManager.b(new AnnotatedString(6, textFieldCharSequenceC.subSequence(TextRange.f(textFieldCharSequenceC.getG()), TextRange.e(textFieldCharSequenceC.getG())).toString(), null));
        }
        if (z) {
            transformedTextFieldState.a();
        }
    }

    public final Object h(PointerInputScope pointerInputScope, Continuation continuation) {
        Object objC = CoroutineScopeKt.c(new TextFieldSelectionState$cursorHandleGestures$2(this, pointerInputScope, null), continuation);
        return objC == CoroutineSingletons.f ? objC : Unit.a;
    }

    public final void i() {
        TransformedTextFieldState transformedTextFieldState = this.a;
        TextFieldCharSequence textFieldCharSequenceC = transformedTextFieldState.c();
        if (TextRange.c(textFieldCharSequenceC.getG())) {
            return;
        }
        ClipboardManager clipboardManager = this.i;
        if (clipboardManager != null) {
            clipboardManager.b(new AnnotatedString(6, textFieldCharSequenceC.subSequence(TextRange.f(textFieldCharSequenceC.getG()), TextRange.e(textFieldCharSequenceC.getG())).toString(), null));
        }
        TextFieldState textFieldState = transformedTextFieldState.a;
        InputTransformation inputTransformation = transformedTextFieldState.b;
        TextFieldCharSequence textFieldCharSequenceB = textFieldState.b();
        textFieldState.b.b.e();
        EditingBuffer editingBuffer = textFieldState.b;
        editingBuffer.c(TextRange.f(editingBuffer.e()), TextRange.e(editingBuffer.e()));
        editingBuffer.h(TextRange.f(editingBuffer.e()), TextRange.f(editingBuffer.e()));
        if (textFieldState.b.b.a.h == 0 && TextRange.b(textFieldCharSequenceB.getG(), textFieldState.b.e()) && Intrinsics.a(textFieldCharSequenceB.getH(), textFieldState.b.d())) {
            return;
        }
        TextFieldState.a(textFieldState, textFieldCharSequenceB, inputTransformation, true, TextFieldEditUndoBehavior.g);
    }

    public final Rect l() {
        return (Rect) this.t.getF();
    }

    public final Handle m() {
        return (Handle) this.m.getF();
    }

    public final long n() {
        ParcelableSnapshotMutableState parcelableSnapshotMutableState = this.l;
        if (OffsetKt.d(((Offset) parcelableSnapshotMutableState.getF()).a)) {
            return Offset.d;
        }
        ParcelableSnapshotMutableState parcelableSnapshotMutableState2 = this.k;
        if (OffsetKt.d(((Offset) parcelableSnapshotMutableState2.getF()).a)) {
            return TextLayoutStateKt.b(this.b, ((Offset) parcelableSnapshotMutableState.getF()).a);
        }
        long j = ((Offset) parcelableSnapshotMutableState.getF()).a;
        LayoutCoordinates layoutCoordinatesP = p();
        return Offset.f(Offset.g(j, layoutCoordinatesP != null ? SelectionManagerKt.c(layoutCoordinatesP).f() : Offset.d), ((Offset) parcelableSnapshotMutableState2.getF()).a);
    }

    public final long o(boolean z) {
        long j;
        TextLayoutResult textLayoutResultB = this.b.b();
        if (textLayoutResultB == null) {
            return Offset.b;
        }
        long g = this.a.c().getG();
        if (z) {
            int i = TextRange.c;
            j = g >> 32;
        } else {
            int i2 = TextRange.c;
            j = 4294967295L & g;
        }
        return TextSelectionDelegateKt.a(textLayoutResultB, (int) j, z, TextRange.g(g));
    }

    public final LayoutCoordinates p() {
        LayoutCoordinates layoutCoordinatesD = this.b.d();
        if (layoutCoordinatesD == null || !layoutCoordinatesD.p()) {
            return null;
        }
        return layoutCoordinatesD;
    }

    public final TextToolbarState q() {
        return (TextToolbarState) this.o.getF();
    }

    public final void r() {
        TextToolbar textToolbar;
        TextToolbar textToolbar2 = this.h;
        if ((textToolbar2 != null ? textToolbar2.getStatus() : null) != TextToolbarStatus.f || (textToolbar = this.h) == null) {
            return;
        }
        textToolbar.b();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object s(ContinuationImpl continuationImpl) {
        TextFieldSelectionState$observeChanges$1 textFieldSelectionState$observeChanges$1;
        if (continuationImpl instanceof TextFieldSelectionState$observeChanges$1) {
            textFieldSelectionState$observeChanges$1 = (TextFieldSelectionState$observeChanges$1) continuationImpl;
            int i = textFieldSelectionState$observeChanges$1.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                textFieldSelectionState$observeChanges$1.l = i - Integer.MIN_VALUE;
            } else {
                textFieldSelectionState$observeChanges$1 = new TextFieldSelectionState$observeChanges$1(this, continuationImpl);
            }
        } else {
            textFieldSelectionState$observeChanges$1 = new TextFieldSelectionState$observeChanges$1(this, continuationImpl);
        }
        Object obj = textFieldSelectionState$observeChanges$1.j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = textFieldSelectionState$observeChanges$1.l;
        TextToolbarState textToolbarState = TextToolbarState.f;
        try {
            if (i2 == 0) {
                ResultKt.b(obj);
                TextFieldSelectionState$observeChanges$2 textFieldSelectionState$observeChanges$2 = new TextFieldSelectionState$observeChanges$2(this, null);
                textFieldSelectionState$observeChanges$1.i = this;
                textFieldSelectionState$observeChanges$1.l = 1;
                if (CoroutineScopeKt.c(textFieldSelectionState$observeChanges$2, textFieldSelectionState$observeChanges$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i2 != 1) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                this = textFieldSelectionState$observeChanges$1.i;
                ResultKt.b(obj);
            }
            this.v(false);
            if (this.q() != textToolbarState) {
                this.r();
            }
            return Unit.a;
        } catch (Throwable th) {
            this.v(false);
            if (this.q() != textToolbarState) {
                this.r();
            }
            throw th;
        }
    }

    public final void t() {
        AnnotatedString text;
        String str;
        ClipboardManager clipboardManager = this.i;
        if (clipboardManager == null || (text = clipboardManager.getText()) == null || (str = text.f) == null) {
            return;
        }
        TransformedTextFieldState.e(this.a, str, 2);
    }

    public final Object u(PointerInputScope pointerInputScope, boolean z, SuspendLambda suspendLambda) {
        Object objC = CoroutineScopeKt.c(new TextFieldSelectionState$selectionHandleGestures$2(this, pointerInputScope, null, z), suspendLambda);
        return objC == CoroutineSingletons.f ? objC : Unit.a;
    }

    public final void v(boolean z) {
        this.n.setValue(Boolean.valueOf(z));
    }

    public final void w(TextToolbarState textToolbarState) {
        this.o.setValue(textToolbarState);
    }

    public final Object x(PointerInputScope pointerInputScope, Function0 function0, Function0 function1, Continuation continuation) {
        Object objC = CoroutineScopeKt.c(new TextFieldSelectionState$textFieldGestures$2(this, pointerInputScope, function0, function1, null), continuation);
        return objC == CoroutineSingletons.f ? objC : Unit.a;
    }

    public final long y(TextFieldCharSequence textFieldCharSequence, int i, int i2, boolean z, SelectionAdjustment selectionAdjustment) {
        long jA;
        HapticFeedback hapticFeedback;
        long g = textFieldCharSequence.getG();
        TextRange textRange = new TextRange(g);
        if (TextRange.c(g)) {
            textRange = null;
        }
        TextLayoutResult textLayoutResultB = this.b.b();
        boolean z2 = false;
        if (textLayoutResultB == null) {
            jA = TextRange.b;
        } else if (textRange == null && selectionAdjustment.equals(SelectionAdjustment.Companion.b)) {
            jA = TextRangeKt.a(i, i2);
        } else {
            SelectionLayout selectionLayoutB = SelectionLayoutKt.b(textLayoutResultB, i, i2, this.q, textRange != null ? textRange.a : TextRange.b, textRange == null, z);
            if (textRange == null || selectionLayoutB.g(this.p)) {
                Selection selectionA = selectionAdjustment.a(selectionLayoutB);
                long jA2 = TextRangeKt.a(selectionA.a.b, selectionA.b.b);
                this.p = selectionLayoutB;
                if (!z) {
                    i = i2;
                }
                this.q = i;
                jA = jA2;
            } else {
                jA = textRange.a;
            }
        }
        if (!TextRange.b(jA, textFieldCharSequence.getG())) {
            if (TextRange.g(jA) != TextRange.g(textFieldCharSequence.getG()) && TextRange.b(TextRangeKt.a((int) (4294967295L & jA), (int) (jA >> 32)), textFieldCharSequence.getG())) {
                z2 = true;
            }
            if (((Boolean) this.j.getF()).booleanValue() && !z2 && (hapticFeedback = this.g) != null) {
                hapticFeedback.a();
            }
        }
        return jA;
    }
}
