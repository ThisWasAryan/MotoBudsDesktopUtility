package androidx.compose.foundation.text;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.RecomposeScope;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.StructuralEqualityPolicy;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.graphics.AndroidPaint;
import androidx.compose.ui.graphics.AndroidPaint_androidKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.platform.SoftwareKeyboardController;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.AnnotatedStringKt;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.EditProcessor;
import androidx.compose.ui.text.input.EditingBuffer;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.TextInputSession;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/text/TextFieldState;", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class TextFieldState {
    public TextDelegate a;
    public final RecomposeScope b;
    public final SoftwareKeyboardController c;
    public final EditProcessor d;
    public TextInputSession e;
    public final ParcelableSnapshotMutableState f;
    public final ParcelableSnapshotMutableState g;
    public LayoutCoordinates h;
    public final ParcelableSnapshotMutableState i;
    public AnnotatedString j;
    public final ParcelableSnapshotMutableState k;
    public final ParcelableSnapshotMutableState l;
    public final ParcelableSnapshotMutableState m;
    public final ParcelableSnapshotMutableState n;
    public final ParcelableSnapshotMutableState o;
    public boolean p;
    public final ParcelableSnapshotMutableState q;
    public final KeyboardActionRunner r;
    public Function1 s;
    public final Function1 t;
    public final Function1 u;
    public final AndroidPaint v;

    public TextFieldState(TextDelegate textDelegate, RecomposeScope recomposeScope, SoftwareKeyboardController softwareKeyboardController) {
        this.a = textDelegate;
        this.b = recomposeScope;
        this.c = softwareKeyboardController;
        EditProcessor editProcessor = new EditProcessor();
        AnnotatedString annotatedString = AnnotatedStringKt.a;
        TextFieldValue textFieldValue = new TextFieldValue(annotatedString, TextRange.b, (TextRange) null);
        editProcessor.a = textFieldValue;
        editProcessor.b = new EditingBuffer(annotatedString, textFieldValue.b);
        this.d = editProcessor;
        Boolean bool = Boolean.FALSE;
        this.f = SnapshotStateKt.e(bool, StructuralEqualityPolicy.a);
        this.g = SnapshotStateKt.e(new Dp(0.0f), StructuralEqualityPolicy.a);
        this.i = SnapshotStateKt.e(null, StructuralEqualityPolicy.a);
        this.k = SnapshotStateKt.e(HandleState.f, StructuralEqualityPolicy.a);
        this.l = SnapshotStateKt.e(bool, StructuralEqualityPolicy.a);
        this.m = SnapshotStateKt.e(bool, StructuralEqualityPolicy.a);
        this.n = SnapshotStateKt.e(bool, StructuralEqualityPolicy.a);
        this.o = SnapshotStateKt.e(bool, StructuralEqualityPolicy.a);
        this.p = true;
        this.q = SnapshotStateKt.e(Boolean.TRUE, StructuralEqualityPolicy.a);
        this.r = new KeyboardActionRunner(softwareKeyboardController);
        this.s = TextFieldState$onValueChangeOriginal$1.g;
        this.t = new TextFieldState$onValueChange$1(this);
        this.u = new TextFieldState$onImeActionPerformed$1(this);
        this.v = AndroidPaint_androidKt.a();
    }

    public final HandleState a() {
        return (HandleState) this.k.getF();
    }

    public final boolean b() {
        return ((Boolean) this.f.getF()).booleanValue();
    }

    public final LayoutCoordinates c() {
        LayoutCoordinates layoutCoordinates = this.h;
        if (layoutCoordinates == null || !layoutCoordinates.p()) {
            return null;
        }
        return layoutCoordinates;
    }

    public final TextLayoutResultProxy d() {
        return (TextLayoutResultProxy) this.i.getF();
    }
}
