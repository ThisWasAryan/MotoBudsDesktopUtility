package androidx.compose.foundation.text2.input.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.text2.input.CodepointTransformation;
import androidx.compose.foundation.text2.input.InputTransformation;
import androidx.compose.foundation.text2.input.TextFieldCharSequence;
import androidx.compose.foundation.text2.input.TextFieldCharSequenceKt;
import androidx.compose.foundation.text2.input.TextFieldState;
import androidx.compose.foundation.text2.input.internal.undo.TextFieldEditUndoBehavior;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.Stable;
import androidx.compose.runtime.State;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import defpackage.j;
import defpackage.w0;
import defpackage.wa;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Stable
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/TransformedTextFieldState;", "", "Companion", "TransformedText", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class TransformedTextFieldState {
    public final TextFieldState a;
    public final InputTransformation b;
    public final CodepointTransformation c;
    public final State d;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/TransformedTextFieldState$Companion;", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public static long a(long j, OffsetMappingCalculator offsetMappingCalculator) {
            int i = TextRange.c;
            long jA = offsetMappingCalculator.a((int) (j >> 32), true);
            long jA2 = TextRange.c(j) ? jA : offsetMappingCalculator.a((int) (4294967295L & j), true);
            int iMin = Math.min(TextRange.f(jA), TextRange.f(jA2));
            int iMax = Math.max(TextRange.e(jA), TextRange.e(jA2));
            return TextRange.g(j) ? TextRangeKt.a(iMax, iMin) : TextRangeKt.a(iMin, iMax);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/text2/input/internal/TransformedTextFieldState$TransformedText;", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final /* data */ class TransformedText {
        public final TextFieldCharSequence a;
        public final OffsetMappingCalculator b;

        public TransformedText(TextFieldCharSequence textFieldCharSequence, OffsetMappingCalculator offsetMappingCalculator) {
            this.a = textFieldCharSequence;
            this.b = offsetMappingCalculator;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof TransformedText) {
                TransformedText transformedText = (TransformedText) obj;
                return this.a.equals(transformedText.a) && this.b == transformedText.b;
            }
            return false;
        }

        public final int hashCode() {
            return this.b.hashCode() + (this.a.hashCode() * 31);
        }

        public final String toString() {
            return "TransformedText(text=" + ((Object) this.a) + ", offsetMapping=" + this.b + ')';
        }
    }

    public TransformedTextFieldState(TextFieldState textFieldState, InputTransformation inputTransformation, final CodepointTransformation codepointTransformation) {
        this.a = textFieldState;
        this.b = inputTransformation;
        this.c = codepointTransformation;
        this.d = codepointTransformation != null ? SnapshotStateKt.d(new Function0<TransformedText>() { // from class: androidx.compose.foundation.text2.input.internal.TransformedTextFieldState$transformedText$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                TextFieldCharSequence textFieldCharSequenceB = this.g.a.b();
                OffsetMappingCalculator offsetMappingCalculator = new OffsetMappingCalculator();
                offsetMappingCalculator.a = new int[30];
                StringBuilder sb = new StringBuilder();
                int i = 0;
                boolean z = false;
                int i2 = 0;
                while (true) {
                    if (i >= textFieldCharSequenceB.length()) {
                        CharSequence string = sb.toString();
                        if (!z) {
                            string = textFieldCharSequenceB;
                        }
                        if (string == textFieldCharSequenceB) {
                            return null;
                        }
                        long jA = TransformedTextFieldState.Companion.a(textFieldCharSequenceB.getG(), offsetMappingCalculator);
                        TextRange h = textFieldCharSequenceB.getH();
                        return new TransformedTextFieldState.TransformedText(TextFieldCharSequenceKt.a(string, jA, h != null ? new TextRange(TransformedTextFieldState.Companion.a(h.a, offsetMappingCalculator)) : null), offsetMappingCalculator);
                    }
                    int iCodePointAt = Character.codePointAt(textFieldCharSequenceB, i);
                    int iF = codepointTransformation.f(i2, iCodePointAt);
                    int iCharCount = Character.charCount(iCodePointAt);
                    if (iF != iCodePointAt) {
                        int iCharCount2 = Character.charCount(iF);
                        int length = sb.length();
                        int length2 = sb.length() + iCharCount;
                        if (iCharCount2 < 0) {
                            j.v(wa.e(iCharCount2, "Expected newLen to be ≥ 0, was "));
                            return null;
                        }
                        int iMin = Math.min(length, length2);
                        int iMax = Math.max(iMin, length2) - iMin;
                        if (iMax >= 2 || iMax != iCharCount2) {
                            int i3 = offsetMappingCalculator.b + 1;
                            int[] iArr = offsetMappingCalculator.a;
                            if (i3 > iArr.length / 3) {
                                offsetMappingCalculator.a = Arrays.copyOf(offsetMappingCalculator.a, Math.max(i3 * 2, (iArr.length / 3) * 2) * 3);
                            }
                            int[] iArr2 = offsetMappingCalculator.a;
                            int i4 = offsetMappingCalculator.b * 3;
                            iArr2[i4] = iMin;
                            iArr2[i4 + 1] = iMax;
                            iArr2[i4 + 2] = iCharCount2;
                            offsetMappingCalculator.b = i3;
                        }
                        z = true;
                    }
                    sb.appendCodePoint(iF);
                    i += iCharCount;
                    i2++;
                }
            }
        }) : null;
    }

    public static void e(TransformedTextFieldState transformedTextFieldState, CharSequence charSequence, int i) {
        boolean z = (i & 2) == 0;
        TextFieldEditUndoBehavior textFieldEditUndoBehavior = (i & 4) != 0 ? TextFieldEditUndoBehavior.f : TextFieldEditUndoBehavior.g;
        TextFieldState textFieldState = transformedTextFieldState.a;
        InputTransformation inputTransformation = transformedTextFieldState.b;
        TextFieldCharSequence textFieldCharSequenceB = textFieldState.b();
        textFieldState.b.b.e();
        EditingBuffer editingBuffer = textFieldState.b;
        if (z) {
            editingBuffer.b();
        }
        long jE = editingBuffer.e();
        editingBuffer.f(TextRange.f(jE), TextRange.e(jE), charSequence);
        int length = charSequence.length() + TextRange.f(jE);
        editingBuffer.h(length, length);
        if (textFieldState.b.b.a.h == 0 && TextRange.b(textFieldCharSequenceB.getG(), textFieldState.b.e()) && Intrinsics.a(textFieldCharSequenceB.getH(), textFieldState.b.d())) {
            return;
        }
        TextFieldState.a(textFieldState, textFieldCharSequenceB, inputTransformation, true, textFieldEditUndoBehavior);
    }

    public static void f(TransformedTextFieldState transformedTextFieldState, long j) {
        TextFieldState textFieldState = transformedTextFieldState.a;
        InputTransformation inputTransformation = transformedTextFieldState.b;
        TextFieldCharSequence textFieldCharSequenceB = textFieldState.b();
        textFieldState.b.b.e();
        EditingBuffer editingBuffer = textFieldState.b;
        long jD = transformedTextFieldState.d(j);
        editingBuffer.f(TextRange.f(jD), TextRange.e(jD), "");
        int iF = TextRange.f(jD);
        editingBuffer.h(iF, iF);
        if (textFieldState.b.b.a.h == 0 && TextRange.b(textFieldCharSequenceB.getG(), textFieldState.b.e()) && Intrinsics.a(textFieldCharSequenceB.getH(), textFieldState.b.d())) {
            return;
        }
        TextFieldState.a(textFieldState, textFieldCharSequenceB, inputTransformation, true, TextFieldEditUndoBehavior.f);
    }

    public final void a() {
        TextFieldState textFieldState = this.a;
        TextFieldCharSequence textFieldCharSequenceB = textFieldState.b();
        textFieldState.b.b.e();
        EditingBuffer editingBuffer = textFieldState.b;
        editingBuffer.h(TextRange.e(editingBuffer.e()), TextRange.e(editingBuffer.e()));
        if (textFieldState.b.b.a.h == 0 && TextRange.b(textFieldCharSequenceB.getG(), textFieldState.b.e()) && Intrinsics.a(textFieldCharSequenceB.getH(), textFieldState.b.d())) {
            return;
        }
        TextFieldState.a(textFieldState, textFieldCharSequenceB, this.b, true, TextFieldEditUndoBehavior.f);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final void b(final w0 w0Var, ContinuationImpl continuationImpl) {
        TransformedTextFieldState$collectImeNotifications$1 transformedTextFieldState$collectImeNotifications$1;
        if (continuationImpl instanceof TransformedTextFieldState$collectImeNotifications$1) {
            transformedTextFieldState$collectImeNotifications$1 = (TransformedTextFieldState$collectImeNotifications$1) continuationImpl;
            int i = transformedTextFieldState$collectImeNotifications$1.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                transformedTextFieldState$collectImeNotifications$1.k = i - Integer.MIN_VALUE;
            } else {
                transformedTextFieldState$collectImeNotifications$1 = new TransformedTextFieldState$collectImeNotifications$1(this, continuationImpl);
            }
        } else {
            transformedTextFieldState$collectImeNotifications$1 = new TransformedTextFieldState$collectImeNotifications$1(this, continuationImpl);
        }
        Object obj = transformedTextFieldState$collectImeNotifications$1.i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = transformedTextFieldState$collectImeNotifications$1.k;
        if (i2 == 0) {
            ResultKt.b(obj);
            transformedTextFieldState$collectImeNotifications$1.k = 1;
            CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, IntrinsicsKt.b(transformedTextFieldState$collectImeNotifications$1));
            cancellableContinuationImpl.r();
            this.a.e.c(w0Var);
            cancellableContinuationImpl.t(new Function1<Throwable, Unit>() { // from class: androidx.compose.foundation.text2.input.internal.TransformedTextFieldState$collectImeNotifications$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object i(Object obj2) {
                    TextFieldState textFieldState = this.g.a;
                    textFieldState.e.o(w0Var);
                    return Unit.a;
                }
            });
            if (cancellableContinuationImpl.q() == coroutineSingletons) {
                return;
            }
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return;
            }
            ResultKt.b(obj);
        }
        j.t();
    }

    public final TextFieldCharSequence c() {
        TransformedText transformedText;
        State state = this.d;
        return (state == null || (transformedText = (TransformedText) state.getF()) == null) ? this.a.b() : transformedText.a;
    }

    public final long d(long j) {
        TransformedText transformedText;
        State state = this.d;
        if (state == null || (transformedText = (TransformedText) state.getF()) == null) {
            return j;
        }
        OffsetMappingCalculator offsetMappingCalculator = transformedText.b;
        int i = TextRange.c;
        long jA = offsetMappingCalculator.a((int) (j >> 32), false);
        long jA2 = TextRange.c(j) ? jA : offsetMappingCalculator.a((int) (4294967295L & j), false);
        int iMin = Math.min(TextRange.f(jA), TextRange.f(jA2));
        int iMax = Math.max(TextRange.e(jA), TextRange.e(jA2));
        return TextRange.g(j) ? TextRangeKt.a(iMax, iMin) : TextRangeKt.a(iMin, iMax);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TransformedTextFieldState)) {
            return false;
        }
        TransformedTextFieldState transformedTextFieldState = (TransformedTextFieldState) obj;
        if (Intrinsics.a(this.a, transformedTextFieldState.a)) {
            return Intrinsics.a(this.c, transformedTextFieldState.c);
        }
        return false;
    }

    public final void g(long j) {
        h(d(j));
    }

    public final void h(long j) {
        TextFieldState textFieldState = this.a;
        TextFieldCharSequence textFieldCharSequenceB = textFieldState.b();
        textFieldState.b.b.e();
        EditingBuffer editingBuffer = textFieldState.b;
        int i = TextRange.c;
        editingBuffer.h((int) (j >> 32), (int) (j & 4294967295L));
        if (textFieldState.b.b.a.h == 0 && TextRange.b(textFieldCharSequenceB.getG(), textFieldState.b.e()) && Intrinsics.a(textFieldCharSequenceB.getH(), textFieldState.b.d())) {
            return;
        }
        TextFieldState.a(textFieldState, textFieldCharSequenceB, this.b, true, TextFieldEditUndoBehavior.f);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        CodepointTransformation codepointTransformation = this.c;
        return iHashCode + (codepointTransformation != null ? codepointTransformation.hashCode() : 0);
    }

    public final String toString() {
        return "TransformedTextFieldState(textFieldState=" + this.a + ", codepointTransformation=" + this.c + ", transformedText=" + this.d + ", text=\"" + ((Object) c()) + "\")";
    }
}
