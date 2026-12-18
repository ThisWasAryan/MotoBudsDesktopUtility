package androidx.compose.foundation.text2.input.internal;

import android.view.KeyEvent;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.text.KeyCommand;
import androidx.compose.foundation.text.KeyMapping_androidKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.foundation.text.StringHelpers_androidKt;
import androidx.compose.foundation.text2.input.InputTransformation;
import androidx.compose.foundation.text2.input.TextFieldCharSequence;
import androidx.compose.foundation.text2.input.TextFieldCharSequenceKt;
import androidx.compose.foundation.text2.input.TextFieldState;
import androidx.compose.foundation.text2.input.TextUndoManager;
import androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState;
import androidx.compose.foundation.text2.input.internal.selection.TextToolbarState;
import androidx.compose.foundation.text2.input.internal.undo.TextFieldEditUndoBehavior;
import androidx.compose.foundation.text2.input.internal.undo.TextUndoOperation;
import androidx.compose.foundation.text2.input.internal.undo.UndoManager;
import androidx.compose.runtime.StaticProvidableCompositionLocal;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.compose.ui.focus.FocusEventModifierNode;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.focus.FocusRequesterModifierNode;
import androidx.compose.ui.focus.FocusRequesterModifierNodeKt;
import androidx.compose.ui.focus.FocusStateImpl;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import androidx.compose.ui.input.key.KeyInputModifierNode;
import androidx.compose.ui.input.pointer.PointerEvent;
import androidx.compose.ui.input.pointer.PointerEventPass;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNode;
import androidx.compose.ui.input.pointer.SuspendingPointerInputModifierNodeImpl;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNode;
import androidx.compose.ui.node.CompositionLocalConsumerModifierNodeKt;
import androidx.compose.ui.node.DelegatingNode;
import androidx.compose.ui.node.GlobalPositionAwareModifierNode;
import androidx.compose.ui.node.NodeCoordinator;
import androidx.compose.ui.node.ObserverModifierNode;
import androidx.compose.ui.node.ObserverModifierNodeKt;
import androidx.compose.ui.node.PointerInputModifierNode;
import androidx.compose.ui.node.SemanticsModifierNode;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.platform.PlatformTextInputModifierNode;
import androidx.compose.ui.platform.SoftwareKeyboardController;
import androidx.compose.ui.platform.WindowInfo;
import androidx.compose.ui.semantics.AccessibilityAction;
import androidx.compose.ui.semantics.SemanticsActions;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyKey;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.input.ImeAction;
import androidx.datastore.preferences.protobuf.DescriptorProtos;
import defpackage.j;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\n¨\u0006\u000b"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/TextFieldDecoratorModifierNode;", "Landroidx/compose/ui/node/DelegatingNode;", "Landroidx/compose/ui/platform/PlatformTextInputModifierNode;", "Landroidx/compose/ui/node/SemanticsModifierNode;", "Landroidx/compose/ui/focus/FocusRequesterModifierNode;", "Landroidx/compose/ui/focus/FocusEventModifierNode;", "Landroidx/compose/ui/node/GlobalPositionAwareModifierNode;", "Landroidx/compose/ui/node/PointerInputModifierNode;", "Landroidx/compose/ui/input/key/KeyInputModifierNode;", "Landroidx/compose/ui/node/CompositionLocalConsumerModifierNode;", "Landroidx/compose/ui/node/ObserverModifierNode;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class TextFieldDecoratorModifierNode extends DelegatingNode implements PlatformTextInputModifierNode, SemanticsModifierNode, FocusRequesterModifierNode, FocusEventModifierNode, GlobalPositionAwareModifierNode, PointerInputModifierNode, KeyInputModifierNode, CompositionLocalConsumerModifierNode, ObserverModifierNode {
    public KeyboardActions A;
    public boolean B;
    public final SuspendingPointerInputModifierNode C;
    public KeyboardOptions D;
    public boolean E;
    public WindowInfo F;
    public final AndroidTextFieldKeyEventHandler G;
    public final TextFieldDecoratorModifierNode$keyboardActionScope$1 H;
    public final Function1 I;
    public Job J;
    public TransformedTextFieldState u;
    public TextLayoutState v;
    public TextFieldSelectionState w;
    public InputTransformation x;
    public boolean y;
    public boolean z;

    public TextFieldDecoratorModifierNode(TransformedTextFieldState transformedTextFieldState, TextLayoutState textLayoutState, TextFieldSelectionState textFieldSelectionState, InputTransformation inputTransformation, boolean z, boolean z2, KeyboardOptions keyboardOptions, KeyboardActions keyboardActions, boolean z3) {
        this.u = transformedTextFieldState;
        this.v = textLayoutState;
        this.w = textFieldSelectionState;
        this.x = inputTransformation;
        this.y = z;
        this.z = z2;
        this.A = keyboardActions;
        this.B = z3;
        TextFieldDecoratorModifierNode$pointerInputNode$1 textFieldDecoratorModifierNode$pointerInputNode$1 = new TextFieldDecoratorModifierNode$pointerInputNode$1(this, null);
        PointerEvent pointerEvent = SuspendingPointerInputFilterKt.a;
        SuspendingPointerInputModifierNodeImpl suspendingPointerInputModifierNodeImpl = new SuspendingPointerInputModifierNodeImpl(textFieldDecoratorModifierNode$pointerInputNode$1);
        N1(suspendingPointerInputModifierNodeImpl);
        this.C = suspendingPointerInputModifierNodeImpl;
        InputTransformation inputTransformation2 = this.x;
        this.D = TextFieldDecoratorModifierKt.a(keyboardOptions, inputTransformation2 != null ? inputTransformation2.b() : null);
        this.G = new AndroidTextFieldKeyEventHandler();
        this.H = new TextFieldDecoratorModifierNode$keyboardActionScope$1(this);
        this.I = new TextFieldDecoratorModifierNode$onImeActionPerformed$1(this);
    }

    @Override // androidx.compose.ui.input.key.KeyInputModifierNode
    public final boolean A(KeyEvent keyEvent) {
        return this.G.a(keyEvent, this.u, this.w, (FocusManager) CompositionLocalConsumerModifierNodeKt.a(this, CompositionLocalsKt.f), P1());
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void G1() {
        T0();
    }

    @Override // androidx.compose.ui.Modifier.Node
    public final void H1() {
        Job job = this.J;
        if (job != null) {
            job.i(null);
        }
        this.J = null;
    }

    public final boolean O1() {
        WindowInfo windowInfo;
        return this.E && (windowInfo = this.F) != null && windowInfo.a();
    }

    public final SoftwareKeyboardController P1() {
        SoftwareKeyboardController softwareKeyboardController = (SoftwareKeyboardController) CompositionLocalConsumerModifierNodeKt.a(this, CompositionLocalsKt.m);
        if (softwareKeyboardController != null) {
            return softwareKeyboardController;
        }
        j.m("No software keyboard controller");
        return null;
    }

    public final void Q1() {
        this.J = BuildersKt.c(B1(), null, null, new TextFieldDecoratorModifierNode$startInputSession$1(this, null), 3);
    }

    @Override // androidx.compose.ui.node.ObserverModifierNode
    public final void T0() {
        ObserverModifierNodeKt.a(this, new Function0<Unit>() { // from class: androidx.compose.foundation.text2.input.internal.TextFieldDecoratorModifierNode$onObservedReadsChanged$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                StaticProvidableCompositionLocal staticProvidableCompositionLocal = CompositionLocalsKt.q;
                TextFieldDecoratorModifierNode textFieldDecoratorModifierNode = this.g;
                WindowInfo windowInfo = (WindowInfo) CompositionLocalConsumerModifierNodeKt.a(textFieldDecoratorModifierNode, staticProvidableCompositionLocal);
                textFieldDecoratorModifierNode.F = windowInfo;
                if (windowInfo != null) {
                    if (windowInfo.a() && textFieldDecoratorModifierNode.E) {
                        textFieldDecoratorModifierNode.Q1();
                    } else {
                        Job job = textFieldDecoratorModifierNode.J;
                        if (job != null) {
                            job.i(null);
                        }
                        textFieldDecoratorModifierNode.J = null;
                    }
                }
                return Unit.a;
            }
        });
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:315:0x06f6  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:55:0x00f1  */
    @Override // androidx.compose.ui.input.key.KeyInputModifierNode
    public final boolean e0(KeyEvent keyEvent) {
        Float fValueOf;
        Rect rectR;
        Integer numA;
        TransformedTextFieldState transformedTextFieldState = this.u;
        TextLayoutState textLayoutState = this.v;
        TextFieldSelectionState textFieldSelectionState = this.w;
        boolean z = false;
        boolean z2 = this.y && !this.z;
        boolean z3 = this.B;
        Function0<Unit> function0 = new Function0<Unit>() { // from class: androidx.compose.foundation.text2.input.internal.TextFieldDecoratorModifierNode$onKeyEvent$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                TextFieldDecoratorModifierNode textFieldDecoratorModifierNode = this.g;
                ((TextFieldDecoratorModifierNode$onImeActionPerformed$1) textFieldDecoratorModifierNode.I).i(new ImeAction(textFieldDecoratorModifierNode.D.d));
                return Unit.a;
            }
        };
        AndroidTextFieldKeyEventHandler androidTextFieldKeyEventHandler = this.G;
        TextFieldPreparedSelectionState textFieldPreparedSelectionState = androidTextFieldKeyEventHandler.a;
        if (KeyEvent_androidKt.b(keyEvent) == 2) {
            int action = keyEvent.getAction();
            TextFieldEditUndoBehavior textFieldEditUndoBehavior = TextFieldEditUndoBehavior.f;
            if (action != 0 || Character.isISOControl(keyEvent.getUnicodeChar()) || (numA = androidTextFieldKeyEventHandler.b.a(keyEvent)) == null) {
                KeyCommand keyCommandA = KeyMapping_androidKt.a.a(keyEvent);
                if (keyCommandA != null && (!keyCommandA.f || z2)) {
                    TextLayoutResult textLayoutResultB = textLayoutState.b();
                    if (textLayoutResultB != null) {
                        LayoutCoordinates layoutCoordinatesD = textLayoutState.d();
                        if (layoutCoordinatesD == null) {
                            fValueOf = null;
                        } else {
                            if (!layoutCoordinatesD.p()) {
                                layoutCoordinatesD = null;
                            }
                            if (layoutCoordinatesD == null) {
                                fValueOf = null;
                            } else {
                                LayoutCoordinates layoutCoordinates = (LayoutCoordinates) textLayoutState.f.getF();
                                if (layoutCoordinates == null) {
                                    rectR = null;
                                } else {
                                    if (!layoutCoordinates.p()) {
                                        layoutCoordinates = null;
                                    }
                                    if (layoutCoordinates != null) {
                                        rectR = layoutCoordinates.r(layoutCoordinatesD, true);
                                    } else {
                                        rectR = null;
                                    }
                                }
                                if (rectR != null) {
                                    fValueOf = Float.valueOf(Size.b(rectR.e()));
                                } else {
                                    fValueOf = null;
                                }
                            }
                        }
                        if (fValueOf != null) {
                            TextFieldPreparedSelection textFieldPreparedSelection = new TextFieldPreparedSelection(transformedTextFieldState, textLayoutResultB, fValueOf.floatValue(), textFieldPreparedSelectionState);
                            InputTransformation inputTransformation = transformedTextFieldState.b;
                            TextFieldState textFieldState = transformedTextFieldState.a;
                            int iOrdinal = keyCommandA.ordinal();
                            String str = textFieldPreparedSelection.f;
                            switch (iOrdinal) {
                                case 0:
                                    textFieldPreparedSelectionState.a = Float.NaN;
                                    if (str.length() > 0) {
                                        if (TextRange.c(textFieldPreparedSelection.e)) {
                                            TextFieldKeyEventHandler$onKeyEvent$2$1.g.i(textFieldPreparedSelection);
                                        } else {
                                            boolean zC = textFieldPreparedSelection.c();
                                            long j = textFieldPreparedSelection.e;
                                            if (zC) {
                                                textFieldPreparedSelection.k(TextRange.f(j));
                                            } else {
                                                textFieldPreparedSelection.k(TextRange.e(j));
                                            }
                                        }
                                    }
                                    z = true;
                                    if (!TextRange.b(textFieldPreparedSelection.e, textFieldPreparedSelection.d.getG())) {
                                        transformedTextFieldState.g(textFieldPreparedSelection.e);
                                    }
                                    return z;
                                case 1:
                                    textFieldPreparedSelectionState.a = Float.NaN;
                                    if (str.length() > 0) {
                                        if (TextRange.c(textFieldPreparedSelection.e)) {
                                            TextFieldKeyEventHandler$onKeyEvent$2$2.g.i(textFieldPreparedSelection);
                                        } else {
                                            boolean zC2 = textFieldPreparedSelection.c();
                                            long j2 = textFieldPreparedSelection.e;
                                            if (zC2) {
                                                textFieldPreparedSelection.k(TextRange.e(j2));
                                            } else {
                                                textFieldPreparedSelection.k(TextRange.f(j2));
                                            }
                                        }
                                    }
                                    z = true;
                                    if (!TextRange.b(textFieldPreparedSelection.e, textFieldPreparedSelection.d.getG())) {
                                        transformedTextFieldState.g(textFieldPreparedSelection.e);
                                    }
                                    return z;
                                case 2:
                                    textFieldPreparedSelectionState.a = Float.NaN;
                                    if (str.length() > 0) {
                                        if (textFieldPreparedSelection.c()) {
                                            textFieldPreparedSelectionState.a = Float.NaN;
                                            if (str.length() > 0) {
                                                textFieldPreparedSelection.k(textFieldPreparedSelection.a());
                                            }
                                        } else {
                                            textFieldPreparedSelectionState.a = Float.NaN;
                                            if (str.length() > 0) {
                                                textFieldPreparedSelection.k(textFieldPreparedSelection.b());
                                            }
                                        }
                                    }
                                    z = true;
                                    if (!TextRange.b(textFieldPreparedSelection.e, textFieldPreparedSelection.d.getG())) {
                                        transformedTextFieldState.g(textFieldPreparedSelection.e);
                                    }
                                    return z;
                                case 3:
                                    textFieldPreparedSelectionState.a = Float.NaN;
                                    if (str.length() > 0) {
                                        if (textFieldPreparedSelection.c()) {
                                            textFieldPreparedSelectionState.a = Float.NaN;
                                            if (str.length() > 0) {
                                                textFieldPreparedSelection.k(textFieldPreparedSelection.b());
                                            }
                                        } else {
                                            textFieldPreparedSelectionState.a = Float.NaN;
                                            if (str.length() > 0) {
                                                textFieldPreparedSelection.k(textFieldPreparedSelection.a());
                                            }
                                        }
                                    }
                                    z = true;
                                    if (!TextRange.b(textFieldPreparedSelection.e, textFieldPreparedSelection.d.getG())) {
                                        transformedTextFieldState.g(textFieldPreparedSelection.e);
                                    }
                                    return z;
                                case 4:
                                    textFieldPreparedSelection.f();
                                    z = true;
                                    if (!TextRange.b(textFieldPreparedSelection.e, textFieldPreparedSelection.d.getG())) {
                                        transformedTextFieldState.g(textFieldPreparedSelection.e);
                                    }
                                    return z;
                                case 5:
                                    textFieldPreparedSelection.g();
                                    z = true;
                                    if (!TextRange.b(textFieldPreparedSelection.e, textFieldPreparedSelection.d.getG())) {
                                        transformedTextFieldState.g(textFieldPreparedSelection.e);
                                    }
                                    return z;
                                case 6:
                                    textFieldPreparedSelection.i();
                                    z = true;
                                    if (!TextRange.b(textFieldPreparedSelection.e, textFieldPreparedSelection.d.getG())) {
                                        transformedTextFieldState.g(textFieldPreparedSelection.e);
                                    }
                                    return z;
                                case 7:
                                    textFieldPreparedSelection.h();
                                    z = true;
                                    if (!TextRange.b(textFieldPreparedSelection.e, textFieldPreparedSelection.d.getG())) {
                                        transformedTextFieldState.g(textFieldPreparedSelection.e);
                                    }
                                    return z;
                                case 8:
                                    textFieldPreparedSelectionState.a = Float.NaN;
                                    if (str.length() > 0) {
                                        if (textFieldPreparedSelection.c()) {
                                            textFieldPreparedSelection.i();
                                        } else {
                                            textFieldPreparedSelection.h();
                                        }
                                    }
                                    z = true;
                                    if (!TextRange.b(textFieldPreparedSelection.e, textFieldPreparedSelection.d.getG())) {
                                        transformedTextFieldState.g(textFieldPreparedSelection.e);
                                    }
                                    return z;
                                case 9:
                                    textFieldPreparedSelectionState.a = Float.NaN;
                                    if (str.length() > 0) {
                                        if (textFieldPreparedSelection.c()) {
                                            textFieldPreparedSelection.h();
                                        } else {
                                            textFieldPreparedSelection.i();
                                        }
                                    }
                                    z = true;
                                    if (!TextRange.b(textFieldPreparedSelection.e, textFieldPreparedSelection.d.getG())) {
                                        transformedTextFieldState.g(textFieldPreparedSelection.e);
                                    }
                                    return z;
                                case 10:
                                    if (str.length() > 0) {
                                        textFieldPreparedSelection.k(textFieldPreparedSelection.d(textLayoutResultB, -1));
                                    }
                                    z = true;
                                    if (!TextRange.b(textFieldPreparedSelection.e, textFieldPreparedSelection.d.getG())) {
                                        transformedTextFieldState.g(textFieldPreparedSelection.e);
                                    }
                                    return z;
                                case 11:
                                    if (str.length() > 0) {
                                        textFieldPreparedSelection.k(textFieldPreparedSelection.d(textLayoutResultB, 1));
                                    }
                                    z = true;
                                    if (!TextRange.b(textFieldPreparedSelection.e, textFieldPreparedSelection.d.getG())) {
                                        transformedTextFieldState.g(textFieldPreparedSelection.e);
                                    }
                                    return z;
                                case 12:
                                    if (str.length() > 0) {
                                        textFieldPreparedSelection.k(textFieldPreparedSelection.e(-1));
                                    }
                                    z = true;
                                    if (!TextRange.b(textFieldPreparedSelection.e, textFieldPreparedSelection.d.getG())) {
                                        transformedTextFieldState.g(textFieldPreparedSelection.e);
                                    }
                                    return z;
                                case 13:
                                    if (str.length() > 0) {
                                        textFieldPreparedSelection.k(textFieldPreparedSelection.e(1));
                                    }
                                    z = true;
                                    if (!TextRange.b(textFieldPreparedSelection.e, textFieldPreparedSelection.d.getG())) {
                                        transformedTextFieldState.g(textFieldPreparedSelection.e);
                                    }
                                    return z;
                                case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                                    textFieldPreparedSelectionState.a = Float.NaN;
                                    if (str.length() > 0) {
                                        textFieldPreparedSelection.k(0);
                                    }
                                    z = true;
                                    if (!TextRange.b(textFieldPreparedSelection.e, textFieldPreparedSelection.d.getG())) {
                                        transformedTextFieldState.g(textFieldPreparedSelection.e);
                                    }
                                    return z;
                                case DescriptorProtos.FieldOptions.UNVERIFIED_LAZY_FIELD_NUMBER /* 15 */:
                                    textFieldPreparedSelectionState.a = Float.NaN;
                                    if (str.length() > 0) {
                                        textFieldPreparedSelection.k(str.length());
                                    }
                                    z = true;
                                    if (!TextRange.b(textFieldPreparedSelection.e, textFieldPreparedSelection.d.getG())) {
                                        transformedTextFieldState.g(textFieldPreparedSelection.e);
                                    }
                                    return z;
                                case 16:
                                    textFieldSelectionState.g(false);
                                    z = true;
                                    if (!TextRange.b(textFieldPreparedSelection.e, textFieldPreparedSelection.d.getG())) {
                                        transformedTextFieldState.g(textFieldPreparedSelection.e);
                                    }
                                    return z;
                                case 17:
                                    textFieldSelectionState.t();
                                    z = true;
                                    if (!TextRange.b(textFieldPreparedSelection.e, textFieldPreparedSelection.d.getG())) {
                                        transformedTextFieldState.g(textFieldPreparedSelection.e);
                                    }
                                    return z;
                                case DescriptorProtos.FileOptions.PY_GENERIC_SERVICES_FIELD_NUMBER /* 18 */:
                                    textFieldSelectionState.i();
                                    z = true;
                                    if (!TextRange.b(textFieldPreparedSelection.e, textFieldPreparedSelection.d.getG())) {
                                        transformedTextFieldState.g(textFieldPreparedSelection.e);
                                    }
                                    return z;
                                case DescriptorProtos.FieldOptions.TARGETS_FIELD_NUMBER /* 19 */:
                                    if (TextRange.c(textFieldPreparedSelection.e)) {
                                        int iB = StringHelpers_androidKt.b((int) (textFieldPreparedSelection.e & 4294967295L), str);
                                        Integer numValueOf = Integer.valueOf(iB);
                                        if (iB == -1) {
                                            numValueOf = null;
                                        }
                                        TextRange textRange = numValueOf != null ? new TextRange(TextRangeKt.a(numValueOf.intValue(), (int) (textFieldPreparedSelection.e & 4294967295L))) : null;
                                        if (textRange != null) {
                                            TransformedTextFieldState.f(transformedTextFieldState, textRange.a);
                                        }
                                    } else {
                                        TransformedTextFieldState.f(transformedTextFieldState, textFieldPreparedSelection.e);
                                    }
                                    z = true;
                                    if (!TextRange.b(textFieldPreparedSelection.e, textFieldPreparedSelection.d.getG())) {
                                        transformedTextFieldState.g(textFieldPreparedSelection.e);
                                    }
                                    return z;
                                case 20:
                                    if (TextRange.c(textFieldPreparedSelection.e)) {
                                        int iA = StringHelpers_androidKt.a((int) (textFieldPreparedSelection.e & 4294967295L), str);
                                        Integer numValueOf2 = Integer.valueOf(iA);
                                        if (iA == -1) {
                                            numValueOf2 = null;
                                        }
                                        TextRange textRange2 = numValueOf2 != null ? new TextRange(TextRangeKt.a((int) (textFieldPreparedSelection.e >> 32), numValueOf2.intValue())) : null;
                                        if (textRange2 != null) {
                                            TransformedTextFieldState.f(transformedTextFieldState, textRange2.a);
                                        }
                                    } else {
                                        TransformedTextFieldState.f(transformedTextFieldState, textFieldPreparedSelection.e);
                                    }
                                    z = true;
                                    if (!TextRange.b(textFieldPreparedSelection.e, textFieldPreparedSelection.d.getG())) {
                                        transformedTextFieldState.g(textFieldPreparedSelection.e);
                                    }
                                    return z;
                                case DescriptorProtos.FieldOptions.FEATURES_FIELD_NUMBER /* 21 */:
                                    if (TextRange.c(textFieldPreparedSelection.e)) {
                                        TransformedTextFieldState.f(transformedTextFieldState, TextRangeKt.a(textFieldPreparedSelection.b(), (int) (textFieldPreparedSelection.e & 4294967295L)));
                                    } else {
                                        TransformedTextFieldState.f(transformedTextFieldState, textFieldPreparedSelection.e);
                                    }
                                    z = true;
                                    if (!TextRange.b(textFieldPreparedSelection.e, textFieldPreparedSelection.d.getG())) {
                                        transformedTextFieldState.g(textFieldPreparedSelection.e);
                                    }
                                    return z;
                                case DescriptorProtos.FieldOptions.FEATURE_SUPPORT_FIELD_NUMBER /* 22 */:
                                    boolean zC3 = TextRange.c(textFieldPreparedSelection.e);
                                    long j3 = textFieldPreparedSelection.e;
                                    if (zC3) {
                                        TransformedTextFieldState.f(transformedTextFieldState, TextRangeKt.a((int) (j3 >> 32), textFieldPreparedSelection.a()));
                                    } else {
                                        TransformedTextFieldState.f(transformedTextFieldState, j3);
                                    }
                                    z = true;
                                    if (!TextRange.b(textFieldPreparedSelection.e, textFieldPreparedSelection.d.getG())) {
                                        transformedTextFieldState.g(textFieldPreparedSelection.e);
                                    }
                                    return z;
                                case DescriptorProtos.FileOptions.DEPRECATED_FIELD_NUMBER /* 23 */:
                                    boolean zC4 = TextRange.c(textFieldPreparedSelection.e);
                                    long j4 = textFieldPreparedSelection.e;
                                    if (zC4) {
                                        TransformedTextFieldState.f(transformedTextFieldState, TextRangeKt.a(textLayoutResultB.k(textLayoutResultB.g(TextRange.f(j4))), (int) (textFieldPreparedSelection.e & 4294967295L)));
                                    } else {
                                        TransformedTextFieldState.f(transformedTextFieldState, j4);
                                    }
                                    z = true;
                                    if (!TextRange.b(textFieldPreparedSelection.e, textFieldPreparedSelection.d.getG())) {
                                        transformedTextFieldState.g(textFieldPreparedSelection.e);
                                    }
                                    return z;
                                case 24:
                                    boolean zC5 = TextRange.c(textFieldPreparedSelection.e);
                                    long j5 = textFieldPreparedSelection.e;
                                    if (zC5) {
                                        TransformedTextFieldState.f(transformedTextFieldState, TextRangeKt.a((int) (j5 >> 32), textLayoutResultB.f(textLayoutResultB.g(TextRange.e(j5)), true)));
                                    } else {
                                        TransformedTextFieldState.f(transformedTextFieldState, j5);
                                    }
                                    z = true;
                                    if (!TextRange.b(textFieldPreparedSelection.e, textFieldPreparedSelection.d.getG())) {
                                        transformedTextFieldState.g(textFieldPreparedSelection.e);
                                    }
                                    return z;
                                case 25:
                                    textFieldPreparedSelectionState.a = Float.NaN;
                                    if (str.length() > 0) {
                                        textFieldPreparedSelection.e = TextRangeKt.a(0, str.length());
                                    }
                                    z = true;
                                    if (!TextRange.b(textFieldPreparedSelection.e, textFieldPreparedSelection.d.getG())) {
                                        transformedTextFieldState.g(textFieldPreparedSelection.e);
                                    }
                                    return z;
                                case 26:
                                    textFieldPreparedSelectionState.a = Float.NaN;
                                    if (str.length() > 0) {
                                        if (textFieldPreparedSelection.c()) {
                                            textFieldPreparedSelectionState.a = Float.NaN;
                                            if (str.length() > 0) {
                                                long j6 = textFieldPreparedSelection.e;
                                                int i = TextRange.c;
                                                int iB2 = StringHelpers_androidKt.b((int) (j6 & 4294967295L), str);
                                                if (iB2 != -1) {
                                                    textFieldPreparedSelection.k(iB2);
                                                }
                                            }
                                        } else {
                                            textFieldPreparedSelectionState.a = Float.NaN;
                                            if (str.length() > 0) {
                                                long j7 = textFieldPreparedSelection.e;
                                                int i2 = TextRange.c;
                                                int iA2 = StringHelpers_androidKt.a((int) (j7 & 4294967295L), str);
                                                if (iA2 != -1) {
                                                    textFieldPreparedSelection.k(iA2);
                                                }
                                            }
                                        }
                                    }
                                    textFieldPreparedSelection.j();
                                    z = true;
                                    if (!TextRange.b(textFieldPreparedSelection.e, textFieldPreparedSelection.d.getG())) {
                                        transformedTextFieldState.g(textFieldPreparedSelection.e);
                                    }
                                    return z;
                                case DescriptorProtos.FileOptions.JAVA_STRING_CHECK_UTF8_FIELD_NUMBER /* 27 */:
                                    textFieldPreparedSelectionState.a = Float.NaN;
                                    if (str.length() > 0) {
                                        if (textFieldPreparedSelection.c()) {
                                            textFieldPreparedSelectionState.a = Float.NaN;
                                            if (str.length() > 0) {
                                                long j8 = textFieldPreparedSelection.e;
                                                int i3 = TextRange.c;
                                                int iA3 = StringHelpers_androidKt.a((int) (j8 & 4294967295L), str);
                                                if (iA3 != -1) {
                                                    textFieldPreparedSelection.k(iA3);
                                                }
                                            }
                                        } else {
                                            textFieldPreparedSelectionState.a = Float.NaN;
                                            if (str.length() > 0) {
                                                long j9 = textFieldPreparedSelection.e;
                                                int i4 = TextRange.c;
                                                int iB3 = StringHelpers_androidKt.b((int) (j9 & 4294967295L), str);
                                                if (iB3 != -1) {
                                                    textFieldPreparedSelection.k(iB3);
                                                }
                                            }
                                        }
                                    }
                                    textFieldPreparedSelection.j();
                                    z = true;
                                    if (!TextRange.b(textFieldPreparedSelection.e, textFieldPreparedSelection.d.getG())) {
                                        transformedTextFieldState.g(textFieldPreparedSelection.e);
                                    }
                                    return z;
                                case 28:
                                    if (str.length() > 0) {
                                        textFieldPreparedSelection.k(textFieldPreparedSelection.d(textLayoutResultB, -1));
                                    }
                                    textFieldPreparedSelection.j();
                                    z = true;
                                    if (!TextRange.b(textFieldPreparedSelection.e, textFieldPreparedSelection.d.getG())) {
                                        transformedTextFieldState.g(textFieldPreparedSelection.e);
                                    }
                                    return z;
                                case 29:
                                    if (str.length() > 0) {
                                        textFieldPreparedSelection.k(textFieldPreparedSelection.d(textLayoutResultB, 1));
                                    }
                                    textFieldPreparedSelection.j();
                                    z = true;
                                    if (!TextRange.b(textFieldPreparedSelection.e, textFieldPreparedSelection.d.getG())) {
                                        transformedTextFieldState.g(textFieldPreparedSelection.e);
                                    }
                                    return z;
                                case 30:
                                    if (str.length() > 0) {
                                        textFieldPreparedSelection.k(textFieldPreparedSelection.e(-1));
                                    }
                                    textFieldPreparedSelection.j();
                                    z = true;
                                    if (!TextRange.b(textFieldPreparedSelection.e, textFieldPreparedSelection.d.getG())) {
                                        transformedTextFieldState.g(textFieldPreparedSelection.e);
                                    }
                                    return z;
                                case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                                    if (str.length() > 0) {
                                        textFieldPreparedSelection.k(textFieldPreparedSelection.e(1));
                                    }
                                    textFieldPreparedSelection.j();
                                    z = true;
                                    if (!TextRange.b(textFieldPreparedSelection.e, textFieldPreparedSelection.d.getG())) {
                                        transformedTextFieldState.g(textFieldPreparedSelection.e);
                                    }
                                    return z;
                                case 32:
                                    textFieldPreparedSelectionState.a = Float.NaN;
                                    if (str.length() > 0) {
                                        textFieldPreparedSelection.k(0);
                                    }
                                    textFieldPreparedSelection.j();
                                    z = true;
                                    if (!TextRange.b(textFieldPreparedSelection.e, textFieldPreparedSelection.d.getG())) {
                                        transformedTextFieldState.g(textFieldPreparedSelection.e);
                                    }
                                    return z;
                                case 33:
                                    textFieldPreparedSelectionState.a = Float.NaN;
                                    if (str.length() > 0) {
                                        textFieldPreparedSelection.k(str.length());
                                    }
                                    textFieldPreparedSelection.j();
                                    z = true;
                                    if (!TextRange.b(textFieldPreparedSelection.e, textFieldPreparedSelection.d.getG())) {
                                        transformedTextFieldState.g(textFieldPreparedSelection.e);
                                    }
                                    return z;
                                case 34:
                                    textFieldPreparedSelectionState.a = Float.NaN;
                                    if (str.length() > 0) {
                                        if (textFieldPreparedSelection.c()) {
                                            textFieldPreparedSelectionState.a = Float.NaN;
                                            if (str.length() > 0) {
                                                textFieldPreparedSelection.k(textFieldPreparedSelection.b());
                                            }
                                        } else {
                                            textFieldPreparedSelectionState.a = Float.NaN;
                                            if (str.length() > 0) {
                                                textFieldPreparedSelection.k(textFieldPreparedSelection.a());
                                            }
                                        }
                                    }
                                    textFieldPreparedSelection.j();
                                    z = true;
                                    if (!TextRange.b(textFieldPreparedSelection.e, textFieldPreparedSelection.d.getG())) {
                                        transformedTextFieldState.g(textFieldPreparedSelection.e);
                                    }
                                    return z;
                                case DescriptorProtos.MethodOptions.FEATURES_FIELD_NUMBER /* 35 */:
                                    textFieldPreparedSelectionState.a = Float.NaN;
                                    if (str.length() > 0) {
                                        if (textFieldPreparedSelection.c()) {
                                            textFieldPreparedSelectionState.a = Float.NaN;
                                            if (str.length() > 0) {
                                                textFieldPreparedSelection.k(textFieldPreparedSelection.a());
                                            }
                                        } else {
                                            textFieldPreparedSelectionState.a = Float.NaN;
                                            if (str.length() > 0) {
                                                textFieldPreparedSelection.k(textFieldPreparedSelection.b());
                                            }
                                        }
                                    }
                                    textFieldPreparedSelection.j();
                                    z = true;
                                    if (!TextRange.b(textFieldPreparedSelection.e, textFieldPreparedSelection.d.getG())) {
                                        transformedTextFieldState.g(textFieldPreparedSelection.e);
                                    }
                                    return z;
                                case DescriptorProtos.FileOptions.OBJC_CLASS_PREFIX_FIELD_NUMBER /* 36 */:
                                    textFieldPreparedSelection.f();
                                    textFieldPreparedSelection.j();
                                    z = true;
                                    if (!TextRange.b(textFieldPreparedSelection.e, textFieldPreparedSelection.d.getG())) {
                                        transformedTextFieldState.g(textFieldPreparedSelection.e);
                                    }
                                    return z;
                                case DescriptorProtos.FileOptions.CSHARP_NAMESPACE_FIELD_NUMBER /* 37 */:
                                    textFieldPreparedSelection.g();
                                    textFieldPreparedSelection.j();
                                    z = true;
                                    if (!TextRange.b(textFieldPreparedSelection.e, textFieldPreparedSelection.d.getG())) {
                                        transformedTextFieldState.g(textFieldPreparedSelection.e);
                                    }
                                    return z;
                                case 38:
                                    textFieldPreparedSelection.i();
                                    textFieldPreparedSelection.j();
                                    z = true;
                                    if (!TextRange.b(textFieldPreparedSelection.e, textFieldPreparedSelection.d.getG())) {
                                        transformedTextFieldState.g(textFieldPreparedSelection.e);
                                    }
                                    return z;
                                case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                                    textFieldPreparedSelection.h();
                                    textFieldPreparedSelection.j();
                                    z = true;
                                    if (!TextRange.b(textFieldPreparedSelection.e, textFieldPreparedSelection.d.getG())) {
                                        transformedTextFieldState.g(textFieldPreparedSelection.e);
                                    }
                                    return z;
                                case DescriptorProtos.FileOptions.PHP_CLASS_PREFIX_FIELD_NUMBER /* 40 */:
                                    textFieldPreparedSelectionState.a = Float.NaN;
                                    if (str.length() > 0) {
                                        if (textFieldPreparedSelection.c()) {
                                            textFieldPreparedSelection.i();
                                        } else {
                                            textFieldPreparedSelection.h();
                                        }
                                    }
                                    textFieldPreparedSelection.j();
                                    z = true;
                                    if (!TextRange.b(textFieldPreparedSelection.e, textFieldPreparedSelection.d.getG())) {
                                        transformedTextFieldState.g(textFieldPreparedSelection.e);
                                    }
                                    return z;
                                case DescriptorProtos.FileOptions.PHP_NAMESPACE_FIELD_NUMBER /* 41 */:
                                    textFieldPreparedSelectionState.a = Float.NaN;
                                    if (str.length() > 0) {
                                        if (textFieldPreparedSelection.c()) {
                                            textFieldPreparedSelection.h();
                                        } else {
                                            textFieldPreparedSelection.i();
                                        }
                                    }
                                    textFieldPreparedSelection.j();
                                    z = true;
                                    if (!TextRange.b(textFieldPreparedSelection.e, textFieldPreparedSelection.d.getG())) {
                                        transformedTextFieldState.g(textFieldPreparedSelection.e);
                                    }
                                    return z;
                                case 42:
                                    textFieldPreparedSelectionState.a = Float.NaN;
                                    if (str.length() > 0) {
                                        long j10 = textFieldPreparedSelection.e;
                                        int i5 = TextRange.c;
                                        textFieldPreparedSelection.k((int) (j10 & 4294967295L));
                                    }
                                    z = true;
                                    if (!TextRange.b(textFieldPreparedSelection.e, textFieldPreparedSelection.d.getG())) {
                                        transformedTextFieldState.g(textFieldPreparedSelection.e);
                                    }
                                    return z;
                                case 43:
                                    if (z3) {
                                        function0.invoke();
                                    } else {
                                        TextFieldCharSequence textFieldCharSequenceB = textFieldState.b();
                                        textFieldState.b.b.e();
                                        EditingBuffer editingBuffer = textFieldState.b;
                                        editingBuffer.b();
                                        EditCommandKt.a(editingBuffer, "\n", 1);
                                        if (textFieldState.b.b.a.h != 0 || !TextRange.b(textFieldCharSequenceB.getG(), textFieldState.b.e()) || !Intrinsics.a(textFieldCharSequenceB.getH(), textFieldState.b.d())) {
                                            TextFieldState.a(textFieldState, textFieldCharSequenceB, inputTransformation, true, textFieldEditUndoBehavior);
                                        }
                                    }
                                    z = true;
                                    if (!TextRange.b(textFieldPreparedSelection.e, textFieldPreparedSelection.d.getG())) {
                                        transformedTextFieldState.g(textFieldPreparedSelection.e);
                                    }
                                    return z;
                                case DescriptorProtos.FileOptions.PHP_METADATA_NAMESPACE_FIELD_NUMBER /* 44 */:
                                    if (!z3) {
                                        TextFieldCharSequence textFieldCharSequenceB2 = textFieldState.b();
                                        textFieldState.b.b.e();
                                        EditingBuffer editingBuffer2 = textFieldState.b;
                                        editingBuffer2.b();
                                        EditCommandKt.a(editingBuffer2, "\t", 1);
                                        if (textFieldState.b.b.a.h != 0 || !TextRange.b(textFieldCharSequenceB2.getG(), textFieldState.b.e()) || !Intrinsics.a(textFieldCharSequenceB2.getH(), textFieldState.b.d())) {
                                            TextFieldState.a(textFieldState, textFieldCharSequenceB2, inputTransformation, true, textFieldEditUndoBehavior);
                                        }
                                        z = true;
                                    }
                                    if (!TextRange.b(textFieldPreparedSelection.e, textFieldPreparedSelection.d.getG())) {
                                        transformedTextFieldState.g(textFieldPreparedSelection.e);
                                    }
                                    return z;
                                case DescriptorProtos.FileOptions.RUBY_PACKAGE_FIELD_NUMBER /* 45 */:
                                    TextFieldState textFieldState2 = textFieldState.d.a;
                                    TextUndoManager textUndoManager = textFieldState2.a;
                                    UndoManager undoManager = textUndoManager.a;
                                    SnapshotStateList snapshotStateList = undoManager.b;
                                    if (!snapshotStateList.isEmpty() || ((TextUndoOperation) textUndoManager.b.getF()) != null) {
                                        textUndoManager.a();
                                        if (snapshotStateList.isEmpty()) {
                                            j.m("It's an error to call undo while there is nothing to undo. Please first check `canUndo` value before calling the `undo` function.");
                                            return false;
                                        }
                                        Object objU = CollectionsKt.U(snapshotStateList);
                                        undoManager.c.add(objU);
                                        TextUndoOperation textUndoOperation = (TextUndoOperation) objU;
                                        TextFieldCharSequence textFieldCharSequenceB3 = textFieldState2.b();
                                        textFieldState2.b.b.e();
                                        EditingBuffer editingBuffer3 = textFieldState2.b;
                                        int i6 = textUndoOperation.a;
                                        editingBuffer3.f(i6, textUndoOperation.c.length() + i6, textUndoOperation.b);
                                        long j11 = textUndoOperation.d;
                                        int i7 = TextRange.c;
                                        editingBuffer3.h((int) (j11 >> 32), (int) (j11 & 4294967295L));
                                        TextFieldCharSequence textFieldCharSequenceA = TextFieldCharSequenceKt.a(textFieldState2.b.a.toString(), textFieldState2.b.e(), textFieldState2.b.d());
                                        textFieldState2.e(textFieldCharSequenceA);
                                        textFieldState2.c(textFieldCharSequenceB3, textFieldCharSequenceA);
                                    }
                                    z = true;
                                    if (!TextRange.b(textFieldPreparedSelection.e, textFieldPreparedSelection.d.getG())) {
                                        transformedTextFieldState.g(textFieldPreparedSelection.e);
                                    }
                                    return z;
                                case 46:
                                    TextFieldState textFieldState3 = textFieldState.d.a;
                                    TextUndoManager textUndoManager2 = textFieldState3.a;
                                    UndoManager undoManager2 = textUndoManager2.a;
                                    SnapshotStateList snapshotStateList2 = undoManager2.c;
                                    if (!snapshotStateList2.isEmpty() && ((TextUndoOperation) textUndoManager2.b.getF()) == null) {
                                        if (snapshotStateList2.isEmpty()) {
                                            j.m("It's an error to call redo while there is nothing to redo. Please first check `canRedo` value before calling the `redo` function.");
                                            return false;
                                        }
                                        Object objU2 = CollectionsKt.U(snapshotStateList2);
                                        undoManager2.b.add(objU2);
                                        TextUndoOperation textUndoOperation2 = (TextUndoOperation) objU2;
                                        TextFieldCharSequence textFieldCharSequenceB4 = textFieldState3.b();
                                        textFieldState3.b.b.e();
                                        EditingBuffer editingBuffer4 = textFieldState3.b;
                                        int i8 = textUndoOperation2.a;
                                        editingBuffer4.f(i8, textUndoOperation2.b.length() + i8, textUndoOperation2.c);
                                        long j12 = textUndoOperation2.e;
                                        int i9 = TextRange.c;
                                        editingBuffer4.h((int) (j12 >> 32), (int) (j12 & 4294967295L));
                                        TextFieldCharSequence textFieldCharSequenceA2 = TextFieldCharSequenceKt.a(textFieldState3.b.a.toString(), textFieldState3.b.e(), textFieldState3.b.d());
                                        textFieldState3.e(textFieldCharSequenceA2);
                                        textFieldState3.c(textFieldCharSequenceB4, textFieldCharSequenceA2);
                                    }
                                    z = true;
                                    if (!TextRange.b(textFieldPreparedSelection.e, textFieldPreparedSelection.d.getG())) {
                                        transformedTextFieldState.g(textFieldPreparedSelection.e);
                                    }
                                    return z;
                                default:
                                    z = true;
                                    if (!TextRange.b(textFieldPreparedSelection.e, textFieldPreparedSelection.d.getG())) {
                                        transformedTextFieldState.g(textFieldPreparedSelection.e);
                                    }
                                    return z;
                            }
                        }
                    }
                    return true;
                }
            } else {
                String string = new StringBuilder(2).appendCodePoint(numA.intValue()).toString();
                if (z2) {
                    TextFieldState textFieldState4 = transformedTextFieldState.a;
                    InputTransformation inputTransformation2 = transformedTextFieldState.b;
                    TextFieldCharSequence textFieldCharSequenceB5 = textFieldState4.b();
                    textFieldState4.b.b.e();
                    EditingBuffer editingBuffer5 = textFieldState4.b;
                    editingBuffer5.b();
                    EditCommandKt.a(editingBuffer5, string, 1);
                    if (textFieldState4.b.b.a.h != 0 || !TextRange.b(textFieldCharSequenceB5.getG(), textFieldState4.b.e()) || !Intrinsics.a(textFieldCharSequenceB5.getH(), textFieldState4.b.d())) {
                        TextFieldState.a(textFieldState4, textFieldCharSequenceB5, inputTransformation2, true, textFieldEditUndoBehavior);
                    }
                    textFieldPreparedSelectionState.a = Float.NaN;
                    return true;
                }
            }
        }
        return false;
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public final void k0(PointerEvent pointerEvent, PointerEventPass pointerEventPass, long j) {
        this.C.k0(pointerEvent, pointerEventPass, j);
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    public final void m1(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        TextFieldCharSequence textFieldCharSequenceB = this.u.a.b();
        long g = textFieldCharSequenceB.getG();
        AnnotatedString annotatedString = new AnnotatedString(6, textFieldCharSequenceB.toString(), null);
        KProperty[] kPropertyArr = SemanticsPropertiesKt.a;
        SemanticsPropertyKey semanticsPropertyKey = SemanticsProperties.x;
        KProperty[] kPropertyArr2 = SemanticsPropertiesKt.a;
        KProperty kProperty = kPropertyArr2[14];
        semanticsPropertyKey.getClass();
        semanticsPropertyReceiver.b(semanticsPropertyKey, annotatedString);
        SemanticsPropertyKey semanticsPropertyKey2 = SemanticsProperties.y;
        KProperty kProperty2 = kPropertyArr2[15];
        TextRange textRange = new TextRange(g);
        semanticsPropertyKey2.getClass();
        semanticsPropertyReceiver.b(semanticsPropertyKey2, textRange);
        SemanticsPropertiesKt.f(semanticsPropertyReceiver, new Function1<List<TextLayoutResult>, Boolean>() { // from class: androidx.compose.foundation.text2.input.internal.TextFieldDecoratorModifierNode$applySemantics$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                List list = (List) obj;
                TextLayoutResult textLayoutResultB = this.g.v.b();
                return Boolean.valueOf(textLayoutResultB != null ? list.add(textLayoutResultB) : false);
            }
        });
        if (!this.y) {
            SemanticsPropertiesKt.e(semanticsPropertyReceiver);
        }
        semanticsPropertyReceiver.b(SemanticsActions.h, new AccessibilityAction(null, new Function1<AnnotatedString, Boolean>() { // from class: androidx.compose.foundation.text2.input.internal.TextFieldDecoratorModifierNode$applySemantics$2
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                AnnotatedString annotatedString2 = (AnnotatedString) obj;
                TextFieldDecoratorModifierNode textFieldDecoratorModifierNode = this.g;
                if (textFieldDecoratorModifierNode.z || !textFieldDecoratorModifierNode.y) {
                    return Boolean.FALSE;
                }
                TransformedTextFieldState transformedTextFieldState = textFieldDecoratorModifierNode.u;
                TextFieldState textFieldState = transformedTextFieldState.a;
                InputTransformation inputTransformation = transformedTextFieldState.b;
                TextFieldCharSequence textFieldCharSequenceB2 = textFieldState.b();
                textFieldState.b.b.e();
                EditingBuffer editingBuffer = textFieldState.b;
                editingBuffer.f(0, editingBuffer.a.length(), "");
                EditCommandKt.a(editingBuffer, annotatedString2.f, 1);
                if (textFieldState.b.b.a.h != 0 || !TextRange.b(textFieldCharSequenceB2.getG(), textFieldState.b.e()) || !Intrinsics.a(textFieldCharSequenceB2.getH(), textFieldState.b.d())) {
                    TextFieldState.a(textFieldState, textFieldCharSequenceB2, inputTransformation, true, TextFieldEditUndoBehavior.f);
                }
                return Boolean.TRUE;
            }
        }));
        semanticsPropertyReceiver.b(SemanticsActions.g, new AccessibilityAction(null, new Function3<Integer, Integer, Boolean, Boolean>() { // from class: androidx.compose.foundation.text2.input.internal.TextFieldDecoratorModifierNode$applySemantics$3
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object g(Object obj, Object obj2, Object obj3) {
                int iIntValue = ((Number) obj).intValue();
                int iIntValue2 = ((Number) obj2).intValue();
                boolean zBooleanValue = ((Boolean) obj3).booleanValue();
                TextFieldDecoratorModifierNode textFieldDecoratorModifierNode = this.g;
                TransformedTextFieldState transformedTextFieldState = textFieldDecoratorModifierNode.u;
                TextFieldCharSequence textFieldCharSequenceB2 = zBooleanValue ? transformedTextFieldState.a.b() : transformedTextFieldState.c();
                long g2 = textFieldCharSequenceB2.getG();
                if (!textFieldDecoratorModifierNode.y || Math.min(iIntValue, iIntValue2) < 0 || Math.max(iIntValue, iIntValue2) > textFieldCharSequenceB2.length()) {
                    return Boolean.FALSE;
                }
                int i = TextRange.c;
                if (iIntValue == ((int) (g2 >> 32)) && iIntValue2 == ((int) (g2 & 4294967295L))) {
                    return Boolean.TRUE;
                }
                long jA = TextRangeKt.a(iIntValue, iIntValue2);
                if (zBooleanValue || iIntValue == iIntValue2) {
                    textFieldDecoratorModifierNode.w.w(TextToolbarState.f);
                } else {
                    textFieldDecoratorModifierNode.w.w(TextToolbarState.h);
                }
                TransformedTextFieldState transformedTextFieldState2 = textFieldDecoratorModifierNode.u;
                if (zBooleanValue) {
                    transformedTextFieldState2.h(jA);
                } else {
                    transformedTextFieldState2.g(jA);
                }
                return Boolean.TRUE;
            }
        }));
        semanticsPropertyReceiver.b(SemanticsActions.l, new AccessibilityAction(null, new Function1<AnnotatedString, Boolean>() { // from class: androidx.compose.foundation.text2.input.internal.TextFieldDecoratorModifierNode$applySemantics$4
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                AnnotatedString annotatedString2 = (AnnotatedString) obj;
                TextFieldDecoratorModifierNode textFieldDecoratorModifierNode = this.g;
                if (textFieldDecoratorModifierNode.z || !textFieldDecoratorModifierNode.y) {
                    return Boolean.FALSE;
                }
                TransformedTextFieldState.e(textFieldDecoratorModifierNode.u, annotatedString2, 4);
                return Boolean.TRUE;
            }
        }));
        SemanticsPropertiesKt.h(semanticsPropertyReceiver, this.D.d, new Function0<Boolean>() { // from class: androidx.compose.foundation.text2.input.internal.TextFieldDecoratorModifierNode$applySemantics$5
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                TextFieldDecoratorModifierNode textFieldDecoratorModifierNode = this.g;
                ((TextFieldDecoratorModifierNode$onImeActionPerformed$1) textFieldDecoratorModifierNode.I).i(new ImeAction(textFieldDecoratorModifierNode.D.d));
                return Boolean.TRUE;
            }
        });
        SemanticsPropertiesKt.g(semanticsPropertyReceiver, new Function0<Boolean>() { // from class: androidx.compose.foundation.text2.input.internal.TextFieldDecoratorModifierNode$applySemantics$6
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                TextFieldDecoratorModifierNode textFieldDecoratorModifierNode = this.g;
                if (!textFieldDecoratorModifierNode.O1()) {
                    FocusRequesterModifierNodeKt.a(textFieldDecoratorModifierNode);
                } else if (!textFieldDecoratorModifierNode.z) {
                    textFieldDecoratorModifierNode.P1().a();
                }
                return Boolean.TRUE;
            }
        });
        SemanticsPropertiesKt.i(semanticsPropertyReceiver, null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text2.input.internal.TextFieldDecoratorModifierNode$applySemantics$7
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                TextFieldDecoratorModifierNode textFieldDecoratorModifierNode = this.g;
                if (!textFieldDecoratorModifierNode.O1()) {
                    FocusRequesterModifierNodeKt.a(textFieldDecoratorModifierNode);
                }
                textFieldDecoratorModifierNode.w.w(TextToolbarState.h);
                return Boolean.TRUE;
            }
        });
        if (!TextRange.c(g)) {
            SemanticsPropertiesKt.c(semanticsPropertyReceiver, new Function0<Boolean>() { // from class: androidx.compose.foundation.text2.input.internal.TextFieldDecoratorModifierNode$applySemantics$8
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    this.g.w.g(true);
                    return Boolean.TRUE;
                }
            });
            if (this.y && !this.z) {
                SemanticsPropertiesKt.d(semanticsPropertyReceiver, new Function0<Boolean>() { // from class: androidx.compose.foundation.text2.input.internal.TextFieldDecoratorModifierNode$applySemantics$9
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        this.g.w.i();
                        return Boolean.TRUE;
                    }
                });
            }
        }
        if (!this.y || this.z) {
            return;
        }
        semanticsPropertyReceiver.b(SemanticsActions.p, new AccessibilityAction(null, new Function0<Boolean>() { // from class: androidx.compose.foundation.text2.input.internal.TextFieldDecoratorModifierNode$applySemantics$10
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                this.g.w.t();
                return Boolean.TRUE;
            }
        }));
    }

    @Override // androidx.compose.ui.node.PointerInputModifierNode
    public final void n0() {
        this.C.n0();
    }

    @Override // androidx.compose.ui.focus.FocusEventModifierNode
    public final void s(FocusStateImpl focusStateImpl) {
        if (this.E == focusStateImpl.a()) {
            return;
        }
        this.E = focusStateImpl.a();
        this.w.f = O1();
        if (focusStateImpl.a()) {
            if (!this.y || this.z) {
                return;
            }
            Q1();
            return;
        }
        Job job = this.J;
        if (job != null) {
            job.i(null);
        }
        this.J = null;
        this.u.a();
    }

    @Override // androidx.compose.ui.node.SemanticsModifierNode
    /* JADX INFO: renamed from: s1 */
    public final boolean getS() {
        return true;
    }

    @Override // androidx.compose.ui.node.GlobalPositionAwareModifierNode
    public final void x(NodeCoordinator nodeCoordinator) {
        this.v.f.setValue(nodeCoordinator);
    }
}
