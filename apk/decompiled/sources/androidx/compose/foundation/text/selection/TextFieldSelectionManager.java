package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.HandleState;
import androidx.compose.foundation.text.TextDragObserver;
import androidx.compose.foundation.text.TextFieldState;
import androidx.compose.foundation.text.TextLayoutResultProxy;
import androidx.compose.foundation.text.UndoManager;
import androidx.compose.foundation.text.ValidatingOffsetMappingKt;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.StructuralEqualityPolicy;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.focus.FocusRequester;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.platform.ClipboardManager;
import androidx.compose.ui.platform.TextToolbar;
import androidx.compose.ui.platform.TextToolbarStatus;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.PasswordVisualTransformation;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.TextFieldValueKt;
import androidx.compose.ui.text.input.VisualTransformation;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/text/selection/TextFieldSelectionManager;", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class TextFieldSelectionManager {
    public final UndoManager a;
    public TextFieldState d;
    public ClipboardManager g;
    public TextToolbar h;
    public HapticFeedback i;
    public FocusRequester j;
    public long l;
    public Integer m;
    public long n;
    public final ParcelableSnapshotMutableState o;
    public final ParcelableSnapshotMutableState p;
    public int q;
    public TextFieldValue r;
    public SelectionLayout s;
    public final TextFieldSelectionManager$touchSelectionObserver$1 t;
    public final TextFieldSelectionManager$mouseSelectionObserver$1 u;
    public OffsetMapping b = ValidatingOffsetMappingKt.a;
    public Function1 c = TextFieldSelectionManager$onValueChange$1.g;
    public final ParcelableSnapshotMutableState e = SnapshotStateKt.e(new TextFieldValue(0, 7, (String) null), StructuralEqualityPolicy.a);
    public VisualTransformation f = VisualTransformation.Companion.a;
    public final ParcelableSnapshotMutableState k = SnapshotStateKt.e(Boolean.TRUE, StructuralEqualityPolicy.a);

    /* JADX WARN: Type inference failed for: r7v12, types: [androidx.compose.foundation.text.selection.TextFieldSelectionManager$touchSelectionObserver$1] */
    /* JADX WARN: Type inference failed for: r7v13, types: [androidx.compose.foundation.text.selection.TextFieldSelectionManager$mouseSelectionObserver$1] */
    public TextFieldSelectionManager(UndoManager undoManager) {
        this.a = undoManager;
        long j = Offset.b;
        this.l = j;
        this.n = j;
        this.o = SnapshotStateKt.e(null, StructuralEqualityPolicy.a);
        this.p = SnapshotStateKt.e(null, StructuralEqualityPolicy.a);
        this.q = -1;
        this.r = new TextFieldValue(0L, 7, (String) null);
        this.t = new TextDragObserver() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManager$touchSelectionObserver$1
            @Override // androidx.compose.foundation.text.TextDragObserver
            public final void a(long j2) {
                long j3;
                TextLayoutResultProxy textLayoutResultProxyD;
                TextLayoutResultProxy textLayoutResultProxyD2;
                TextFieldSelectionManager textFieldSelectionManager = this.a;
                ParcelableSnapshotMutableState parcelableSnapshotMutableState = textFieldSelectionManager.o;
                if (((Handle) parcelableSnapshotMutableState.getF()) != null) {
                    return;
                }
                parcelableSnapshotMutableState.setValue(Handle.h);
                textFieldSelectionManager.q = -1;
                textFieldSelectionManager.j();
                TextFieldState textFieldState = textFieldSelectionManager.d;
                if (textFieldState == null || (textLayoutResultProxyD2 = textFieldState.d()) == null || !textLayoutResultProxyD2.c(j2)) {
                    j3 = j2;
                    TextFieldState textFieldState2 = textFieldSelectionManager.d;
                    if (textFieldState2 != null && (textLayoutResultProxyD = textFieldState2.d()) != null) {
                        int iA = textFieldSelectionManager.b.a(textLayoutResultProxyD.b(j3, true));
                        TextFieldValue textFieldValueC = TextFieldSelectionManager.c(textFieldSelectionManager.i().a, TextRangeKt.a(iA, iA));
                        textFieldSelectionManager.f(false);
                        textFieldSelectionManager.l(HandleState.h);
                        HapticFeedback hapticFeedback = textFieldSelectionManager.i;
                        if (hapticFeedback != null) {
                            hapticFeedback.a();
                        }
                        textFieldSelectionManager.c.i(textFieldValueC);
                    }
                } else {
                    if (textFieldSelectionManager.i().a.f.length() == 0) {
                        return;
                    }
                    textFieldSelectionManager.f(false);
                    j3 = j2;
                    textFieldSelectionManager.m = Integer.valueOf((int) (TextFieldSelectionManager.a(textFieldSelectionManager, TextFieldValue.a(textFieldSelectionManager.i(), null, TextRange.b, 5), j2, true, false, SelectionAdjustment.Companion.e, true) >> 32));
                }
                textFieldSelectionManager.l = j3;
                textFieldSelectionManager.p.setValue(new Offset(j3));
                textFieldSelectionManager.n = Offset.b;
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            public final void b() {
                TextFieldSelectionManager textFieldSelectionManager = this.a;
                textFieldSelectionManager.o.setValue(null);
                textFieldSelectionManager.p.setValue(null);
                textFieldSelectionManager.n(true);
                textFieldSelectionManager.m = null;
            }

            /* JADX WARN: Code duplicated, block: B:17:0x0084  */
            /* JADX WARN: Code duplicated, block: B:19:0x0088  */
            /* JADX WARN: Code duplicated, block: B:20:0x008d  */
            @Override // androidx.compose.foundation.text.TextDragObserver
            public final void e(long j2) {
                TextLayoutResultProxy textLayoutResultProxyD;
                Integer num;
                int iB;
                TextFieldSelectionManager textFieldSelectionManager = this.a;
                if (textFieldSelectionManager.i().a.f.length() == 0) {
                    return;
                }
                textFieldSelectionManager.n = Offset.g(textFieldSelectionManager.n, j2);
                TextFieldState textFieldState = textFieldSelectionManager.d;
                if (textFieldState != null && (textLayoutResultProxyD = textFieldState.d()) != null) {
                    textFieldSelectionManager.p.setValue(new Offset(Offset.g(textFieldSelectionManager.l, textFieldSelectionManager.n)));
                    Integer num2 = textFieldSelectionManager.m;
                    SelectionAdjustment selectionAdjustment = SelectionAdjustment.Companion.e;
                    if (num2 == null) {
                        Offset offsetG = textFieldSelectionManager.g();
                        offsetG.getClass();
                        if (textLayoutResultProxyD.c(offsetG.a)) {
                            num = textFieldSelectionManager.m;
                            if (num != null) {
                                iB = num.intValue();
                            } else {
                                iB = textLayoutResultProxyD.b(textFieldSelectionManager.l, false);
                            }
                            Offset offsetG2 = textFieldSelectionManager.g();
                            offsetG2.getClass();
                            int iB2 = textLayoutResultProxyD.b(offsetG2.a, false);
                            if (textFieldSelectionManager.m != null && iB == iB2) {
                                return;
                            }
                            TextFieldValue textFieldValueI = textFieldSelectionManager.i();
                            Offset offsetG3 = textFieldSelectionManager.g();
                            offsetG3.getClass();
                            TextFieldSelectionManager.a(textFieldSelectionManager, textFieldValueI, offsetG3.a, false, false, selectionAdjustment, true);
                        } else {
                            int iA = textFieldSelectionManager.b.a(textLayoutResultProxyD.b(textFieldSelectionManager.l, true));
                            OffsetMapping offsetMapping = textFieldSelectionManager.b;
                            Offset offsetG4 = textFieldSelectionManager.g();
                            offsetG4.getClass();
                            if (iA == offsetMapping.a(textLayoutResultProxyD.b(offsetG4.a, true))) {
                                selectionAdjustment = SelectionAdjustment.Companion.a;
                            }
                            TextFieldValue textFieldValueI2 = textFieldSelectionManager.i();
                            Offset offsetG5 = textFieldSelectionManager.g();
                            offsetG5.getClass();
                            TextFieldSelectionManager.a(textFieldSelectionManager, textFieldValueI2, offsetG5.a, false, false, selectionAdjustment, true);
                        }
                    } else {
                        num = textFieldSelectionManager.m;
                        if (num != null) {
                            iB = num.intValue();
                        } else {
                            iB = textLayoutResultProxyD.b(textFieldSelectionManager.l, false);
                        }
                        Offset offsetG6 = textFieldSelectionManager.g();
                        offsetG6.getClass();
                        int iB3 = textLayoutResultProxyD.b(offsetG6.a, false);
                        if (textFieldSelectionManager.m != null) {
                        }
                        TextFieldValue textFieldValueI3 = textFieldSelectionManager.i();
                        Offset offsetG7 = textFieldSelectionManager.g();
                        offsetG7.getClass();
                        TextFieldSelectionManager.a(textFieldSelectionManager, textFieldValueI3, offsetG7.a, false, false, selectionAdjustment, true);
                    }
                    int i = TextRange.c;
                }
                textFieldSelectionManager.n(false);
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            public final void c() {
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            public final void d() {
            }

            @Override // androidx.compose.foundation.text.TextDragObserver
            public final void onCancel() {
            }
        };
        this.u = new MouseSelectionObserver() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManager$mouseSelectionObserver$1
            @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
            public final boolean a(long j2, SelectionAdjustment selectionAdjustment) {
                TextFieldState textFieldState;
                TextFieldSelectionManager textFieldSelectionManager = this.a;
                if (textFieldSelectionManager.i().a.f.length() == 0 || (textFieldState = textFieldSelectionManager.d) == null || textFieldState.d() == null) {
                    return false;
                }
                FocusRequester focusRequester = textFieldSelectionManager.j;
                if (focusRequester != null) {
                    focusRequester.a();
                }
                textFieldSelectionManager.l = j2;
                textFieldSelectionManager.q = -1;
                textFieldSelectionManager.f(true);
                TextFieldSelectionManager.a(textFieldSelectionManager, textFieldSelectionManager.i(), textFieldSelectionManager.l, true, false, selectionAdjustment, false);
                return true;
            }

            @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
            public final boolean c(long j2, SelectionAdjustment selectionAdjustment) {
                TextFieldState textFieldState;
                TextFieldSelectionManager textFieldSelectionManager = this.a;
                if (textFieldSelectionManager.i().a.f.length() == 0 || (textFieldState = textFieldSelectionManager.d) == null || textFieldState.d() == null) {
                    return false;
                }
                TextFieldSelectionManager.a(textFieldSelectionManager, textFieldSelectionManager.i(), j2, false, false, selectionAdjustment, false);
                return true;
            }

            @Override // androidx.compose.foundation.text.selection.MouseSelectionObserver
            public final void b() {
            }
        };
    }

    public static final long a(TextFieldSelectionManager textFieldSelectionManager, TextFieldValue textFieldValue, long j, boolean z, boolean z2, SelectionAdjustment selectionAdjustment, boolean z3) {
        TextLayoutResultProxy textLayoutResultProxyD;
        char c;
        HapticFeedback hapticFeedback;
        TextFieldState textFieldState = textFieldSelectionManager.d;
        if (textFieldState == null || (textLayoutResultProxyD = textFieldState.d()) == null) {
            return TextRange.b;
        }
        OffsetMapping offsetMapping = textFieldSelectionManager.b;
        long j2 = textFieldValue.b;
        AnnotatedString annotatedString = textFieldValue.a;
        int i = TextRange.c;
        long jA = TextRangeKt.a(offsetMapping.b((int) (j2 >> 32)), textFieldSelectionManager.b.b((int) (j2 & 4294967295L)));
        int iB = textLayoutResultProxyD.b(j, false);
        int i2 = (z2 || z) ? iB : (int) (jA >> 32);
        int i3 = (!z2 || z) ? iB : (int) (jA & 4294967295L);
        SelectionLayout selectionLayout = textFieldSelectionManager.s;
        int i4 = -1;
        if (z || selectionLayout == null) {
            c = ' ';
        } else {
            c = ' ';
            int i5 = textFieldSelectionManager.q;
            if (i5 != -1) {
                i4 = i5;
            }
        }
        SelectionLayout selectionLayoutB = SelectionLayoutKt.b(textLayoutResultProxyD.a, i2, i3, i4, jA, z, z2);
        if (((SingleSelectionLayout) selectionLayoutB).g(selectionLayout)) {
            textFieldSelectionManager.s = selectionLayoutB;
            textFieldSelectionManager.q = iB;
            Selection selectionA = selectionAdjustment.a(selectionLayoutB);
            long jA2 = TextRangeKt.a(textFieldSelectionManager.b.a(selectionA.a.b), textFieldSelectionManager.b.a(selectionA.b.b));
            if (!TextRange.b(jA2, j2)) {
                boolean z4 = TextRange.g(jA2) != TextRange.g(j2) && TextRange.b(TextRangeKt.a((int) (4294967295L & jA2), (int) (jA2 >> c)), j2);
                boolean z5 = TextRange.c(jA2) && TextRange.c(j2);
                if (z3 && annotatedString.f.length() > 0 && !z4 && !z5 && (hapticFeedback = textFieldSelectionManager.i) != null) {
                    hapticFeedback.a();
                }
                TextFieldValue textFieldValueC = c(annotatedString, jA2);
                textFieldSelectionManager.c.i(textFieldValueC);
                textFieldSelectionManager.l(TextRange.c(textFieldValueC.b) ? HandleState.h : HandleState.g);
                TextFieldState textFieldState2 = textFieldSelectionManager.d;
                if (textFieldState2 != null) {
                    textFieldState2.q.setValue(Boolean.valueOf(z3));
                }
                TextFieldState textFieldState3 = textFieldSelectionManager.d;
                if (textFieldState3 != null) {
                    textFieldState3.m.setValue(Boolean.valueOf(TextFieldSelectionManagerKt.b(textFieldSelectionManager, true)));
                }
                TextFieldState textFieldState4 = textFieldSelectionManager.d;
                if (textFieldState4 == null) {
                    return jA2;
                }
                textFieldState4.n.setValue(Boolean.valueOf(TextFieldSelectionManagerKt.b(textFieldSelectionManager, false)));
                return jA2;
            }
        }
        return j2;
    }

    public static TextFieldValue c(AnnotatedString annotatedString, long j) {
        return new TextFieldValue(annotatedString, j, (TextRange) null);
    }

    public final void b(boolean z) {
        if (TextRange.c(i().b)) {
            return;
        }
        ClipboardManager clipboardManager = this.g;
        if (clipboardManager != null) {
            clipboardManager.b(TextFieldValueKt.a(i()));
        }
        if (z) {
            int iE = TextRange.e(i().b);
            this.c.i(c(i().a, TextRangeKt.a(iE, iE)));
            l(HandleState.f);
        }
    }

    public final void d() {
        if (TextRange.c(i().b)) {
            return;
        }
        ClipboardManager clipboardManager = this.g;
        if (clipboardManager != null) {
            clipboardManager.b(TextFieldValueKt.a(i()));
        }
        AnnotatedString annotatedStringC = TextFieldValueKt.c(i(), i().a.f.length());
        AnnotatedString annotatedStringB = TextFieldValueKt.b(i(), i().a.f.length());
        AnnotatedString.Builder builder = new AnnotatedString.Builder(annotatedStringC);
        builder.c(annotatedStringB);
        AnnotatedString annotatedStringD = builder.d();
        int iF = TextRange.f(i().b);
        this.c.i(c(annotatedStringD, TextRangeKt.a(iF, iF)));
        l(HandleState.f);
        this.a.e = true;
    }

    public final void e(Offset offset) {
        if (!TextRange.c(i().b)) {
            TextFieldState textFieldState = this.d;
            TextLayoutResultProxy textLayoutResultProxyD = textFieldState != null ? textFieldState.d() : null;
            int iE = (offset == null || textLayoutResultProxyD == null) ? TextRange.e(i().b) : this.b.a(textLayoutResultProxyD.b(offset.a, true));
            this.c.i(TextFieldValue.a(i(), null, TextRangeKt.a(iE, iE), 5));
        }
        l((offset == null || i().a.f.length() <= 0) ? HandleState.f : HandleState.h);
        n(false);
    }

    public final void f(boolean z) {
        FocusRequester focusRequester;
        TextFieldState textFieldState = this.d;
        if (textFieldState != null && !textFieldState.b() && (focusRequester = this.j) != null) {
            focusRequester.a();
        }
        this.r = i();
        n(z);
        l(HandleState.g);
    }

    public final Offset g() {
        return (Offset) this.p.getF();
    }

    public final long h(boolean z) {
        TextLayoutResultProxy textLayoutResultProxyD;
        long j;
        TextFieldState textFieldState = this.d;
        if (textFieldState == null || (textLayoutResultProxyD = textFieldState.d()) == null) {
            return Offset.d;
        }
        TextLayoutResult textLayoutResult = textLayoutResultProxyD.a;
        TextFieldState textFieldState2 = this.d;
        AnnotatedString annotatedString = textFieldState2 != null ? textFieldState2.a.a : null;
        if (annotatedString == null) {
            return Offset.d;
        }
        if (!Intrinsics.a(annotatedString.f, textLayoutResult.a.a.f)) {
            return Offset.d;
        }
        TextFieldValue textFieldValueI = i();
        if (z) {
            long j2 = textFieldValueI.b;
            int i = TextRange.c;
            j = j2 >> 32;
        } else {
            long j3 = textFieldValueI.b;
            int i2 = TextRange.c;
            j = j3 & 4294967295L;
        }
        return TextSelectionDelegateKt.a(textLayoutResult, this.b.b((int) j), z, TextRange.g(i().b));
    }

    public final TextFieldValue i() {
        return (TextFieldValue) this.e.getF();
    }

    public final void j() {
        TextToolbar textToolbar;
        TextToolbar textToolbar2 = this.h;
        if ((textToolbar2 != null ? textToolbar2.getStatus() : null) != TextToolbarStatus.f || (textToolbar = this.h) == null) {
            return;
        }
        textToolbar.b();
    }

    public final void k() {
        AnnotatedString text;
        ClipboardManager clipboardManager = this.g;
        if (clipboardManager == null || (text = clipboardManager.getText()) == null) {
            return;
        }
        AnnotatedString.Builder builder = new AnnotatedString.Builder(TextFieldValueKt.c(i(), i().a.f.length()));
        builder.c(text);
        AnnotatedString annotatedStringD = builder.d();
        AnnotatedString annotatedStringB = TextFieldValueKt.b(i(), i().a.f.length());
        AnnotatedString.Builder builder2 = new AnnotatedString.Builder(annotatedStringD);
        builder2.c(annotatedStringB);
        AnnotatedString annotatedStringD2 = builder2.d();
        int length = text.f.length() + TextRange.f(i().b);
        this.c.i(c(annotatedStringD2, TextRangeKt.a(length, length)));
        l(HandleState.f);
        this.a.e = true;
    }

    public final void l(HandleState handleState) {
        TextFieldState textFieldState = this.d;
        if (textFieldState != null) {
            if (textFieldState.a() == handleState) {
                textFieldState = null;
            }
            if (textFieldState != null) {
                textFieldState.k.setValue(handleState);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:73:0x0184  */
    public final void m() {
        Rect rect;
        float fE;
        LayoutCoordinates layoutCoordinatesC;
        LayoutCoordinates layoutCoordinatesC2;
        LayoutCoordinates layoutCoordinatesC3;
        LayoutCoordinates layoutCoordinatesC4;
        ClipboardManager clipboardManager;
        TextFieldState textFieldState = this.d;
        if (textFieldState == null || ((Boolean) textFieldState.q.getF()).booleanValue()) {
            boolean z = this.f instanceof PasswordVisualTransformation;
            Function0<Unit> function0 = (TextRange.c(i().b) || z) ? null : new Function0<Unit>() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManager$showSelectionToolbar$copy$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    TextFieldSelectionManager textFieldSelectionManager = this.g;
                    textFieldSelectionManager.b(true);
                    textFieldSelectionManager.j();
                    return Unit.a;
                }
            };
            boolean zC = TextRange.c(i().b);
            ParcelableSnapshotMutableState parcelableSnapshotMutableState = this.k;
            Function0<Unit> function1 = (zC || !((Boolean) parcelableSnapshotMutableState.getF()).booleanValue() || z) ? null : new Function0<Unit>() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManager$showSelectionToolbar$cut$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    TextFieldSelectionManager textFieldSelectionManager = this.g;
                    textFieldSelectionManager.d();
                    textFieldSelectionManager.j();
                    return Unit.a;
                }
            };
            Function0<Unit> function2 = (((Boolean) parcelableSnapshotMutableState.getF()).booleanValue() && (clipboardManager = this.g) != null && clipboardManager.a()) ? new Function0<Unit>() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManager$showSelectionToolbar$paste$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    TextFieldSelectionManager textFieldSelectionManager = this.g;
                    textFieldSelectionManager.k();
                    textFieldSelectionManager.j();
                    return Unit.a;
                }
            } : null;
            Function0<Unit> function3 = TextRange.d(i().b) != i().a.f.length() ? new Function0<Unit>() { // from class: androidx.compose.foundation.text.selection.TextFieldSelectionManager$showSelectionToolbar$selectAll$1
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    TextFieldSelectionManager textFieldSelectionManager = this.g;
                    TextFieldValue textFieldValueC = TextFieldSelectionManager.c(textFieldSelectionManager.i().a, TextRangeKt.a(0, textFieldSelectionManager.i().a.f.length()));
                    textFieldSelectionManager.c.i(textFieldValueC);
                    textFieldSelectionManager.r = TextFieldValue.a(textFieldSelectionManager.r, null, textFieldValueC.b, 5);
                    textFieldSelectionManager.f(true);
                    return Unit.a;
                }
            } : null;
            TextToolbar textToolbar = this.h;
            if (textToolbar != null) {
                TextFieldState textFieldState2 = this.d;
                if (textFieldState2 == null) {
                    function0 = function0;
                    function2 = function2;
                    rect = Rect.e;
                } else {
                    TextFieldState textFieldState3 = textFieldState2.p ? null : textFieldState2;
                    if (textFieldState3 != null) {
                        int iB = this.b.b((int) (i().b >> 32));
                        int iB2 = this.b.b((int) (i().b & 4294967295L));
                        TextFieldState textFieldState4 = this.d;
                        long jL = (textFieldState4 == null || (layoutCoordinatesC4 = textFieldState4.c()) == null) ? Offset.b : layoutCoordinatesC4.L(h(true));
                        TextFieldState textFieldState5 = this.d;
                        long jL2 = (textFieldState5 == null || (layoutCoordinatesC3 = textFieldState5.c()) == null) ? Offset.b : layoutCoordinatesC3.L(h(false));
                        TextFieldState textFieldState6 = this.d;
                        float fE2 = 0.0f;
                        if (textFieldState6 == null || (layoutCoordinatesC2 = textFieldState6.c()) == null) {
                            fE = 0.0f;
                        } else {
                            TextLayoutResultProxy textLayoutResultProxyD = textFieldState3.d();
                            fE = Offset.e(layoutCoordinatesC2.L(OffsetKt.a(0.0f, textLayoutResultProxyD != null ? textLayoutResultProxyD.a.c(iB).b : 0.0f)));
                        }
                        TextFieldState textFieldState7 = this.d;
                        if (textFieldState7 != null && (layoutCoordinatesC = textFieldState7.c()) != null) {
                            TextLayoutResultProxy textLayoutResultProxyD2 = textFieldState3.d();
                            fE2 = Offset.e(layoutCoordinatesC.L(OffsetKt.a(0.0f, textLayoutResultProxyD2 != null ? textLayoutResultProxyD2.a.c(iB2).b : 0.0f)));
                        }
                        rect = new Rect(Math.min(Offset.d(jL), Offset.d(jL2)), Math.min(fE, fE2), Math.max(Offset.d(jL), Offset.d(jL2)), (textFieldState3.a.g.getF() * 25.0f) + Math.max(Offset.e(jL), Offset.e(jL2)));
                    } else {
                        function0 = function0;
                        function2 = function2;
                        rect = Rect.e;
                    }
                }
                textToolbar.a(rect, function0, function2, function1, function3);
            }
        }
    }

    public final void n(boolean z) {
        TextFieldState textFieldState = this.d;
        if (textFieldState != null) {
            textFieldState.l.setValue(Boolean.valueOf(z));
        }
        if (z) {
            m();
        } else {
            j();
        }
    }
}
