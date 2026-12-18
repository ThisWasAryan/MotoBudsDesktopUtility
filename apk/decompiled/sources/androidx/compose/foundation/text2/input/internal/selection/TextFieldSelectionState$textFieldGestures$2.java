package androidx.compose.foundation.text2.input.internal.selection;

import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.text.Handle;
import androidx.compose.foundation.text.selection.SelectionAdjustment;
import androidx.compose.foundation.text2.input.TextFieldCharSequenceKt;
import androidx.compose.foundation.text2.input.internal.TextLayoutState;
import androidx.compose.foundation.text2.input.internal.TransformedTextFieldState;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.hapticfeedback.HapticFeedback;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Lkotlinx/coroutines/Job;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$textFieldGestures$2", f = "TextFieldSelectionState.kt", l = {}, m = "invokeSuspend")
final class TextFieldSelectionState$textFieldGestures$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Job>, Object> {
    public /* synthetic */ Object j;
    public final /* synthetic */ TextFieldSelectionState k;
    public final /* synthetic */ PointerInputScope l;
    public final /* synthetic */ Function0 m;
    public final /* synthetic */ Function0 n;

    /* JADX INFO: renamed from: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$textFieldGestures$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$textFieldGestures$2$1", f = "TextFieldSelectionState.kt", l = {344}, m = "invokeSuspend")
    final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int j;
        public final /* synthetic */ TextFieldSelectionState k;
        public final /* synthetic */ PointerInputScope l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(TextFieldSelectionState textFieldSelectionState, PointerInputScope pointerInputScope, Continuation continuation) {
            super(2, continuation);
            this.k = textFieldSelectionState;
            this.l = pointerInputScope;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.k, this.l, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
            int i = this.j;
            if (i == 0) {
                ResultKt.b(obj);
                this.j = 1;
                if (TextFieldSelectionState.c(this.k, this.l, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.b(obj);
            }
            return Unit.a;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$textFieldGestures$2$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$textFieldGestures$2$2", f = "TextFieldSelectionState.kt", l = {347}, m = "invokeSuspend")
    final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int j;
        public final /* synthetic */ TextFieldSelectionState k;
        public final /* synthetic */ PointerInputScope l;
        public final /* synthetic */ Function0 m;
        public final /* synthetic */ Function0 n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(TextFieldSelectionState textFieldSelectionState, PointerInputScope pointerInputScope, Function0 function0, Function0 function1, Continuation continuation) {
            super(2, continuation);
            this.k = textFieldSelectionState;
            this.l = pointerInputScope;
            this.m = function0;
            this.n = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.k, this.l, this.m, this.n, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
            int i = this.j;
            Unit unit = Unit.a;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.b(obj);
                    return unit;
                }
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.b(obj);
            this.j = 1;
            Function0 function0 = this.m;
            TextFieldSelectionState textFieldSelectionState = this.k;
            Object objC = CoroutineScopeKt.c(new TapAndDoubleTapGestureKt$detectTapAndDoubleTap$2(this.l, new TextFieldSelectionState$detectTextFieldTapGestures$2(function0, textFieldSelectionState, this.n), new TextFieldSelectionState$detectTextFieldTapGestures$3(textFieldSelectionState), null), this);
            if (objC != coroutineSingletons) {
                objC = unit;
            }
            if (objC != coroutineSingletons) {
                objC = unit;
            }
            return objC == coroutineSingletons ? coroutineSingletons : unit;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$textFieldGestures$2$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$textFieldGestures$2$3", f = "TextFieldSelectionState.kt", l = {350}, m = "invokeSuspend")
    final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int j;
        public final /* synthetic */ TextFieldSelectionState k;
        public final /* synthetic */ PointerInputScope l;
        public final /* synthetic */ Function0 m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(TextFieldSelectionState textFieldSelectionState, PointerInputScope pointerInputScope, Function0 function0, Continuation continuation) {
            super(2, continuation);
            this.k = textFieldSelectionState;
            this.l = pointerInputScope;
            this.m = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass3(this.k, this.l, this.m, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
            int i = this.j;
            Unit unit = Unit.a;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.b(obj);
                    return unit;
                }
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.b(obj);
            this.j = 1;
            final Ref.IntRef intRef = new Ref.IntRef();
            intRef.f = -1;
            final Ref.LongRef longRef = new Ref.LongRef();
            longRef.f = Offset.d;
            final Ref.LongRef longRef2 = new Ref.LongRef();
            longRef2.f = Offset.b;
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.f = Handle.h;
            final Function0 function0 = this.m;
            final TextFieldSelectionState textFieldSelectionState = this.k;
            Object objE = DragGestureDetectorKt.e(this.l, new Function1<Offset, Unit>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$detectTextFieldLongPressAndAfterDrag$2

                /* JADX INFO: renamed from: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$detectTextFieldLongPressAndAfterDrag$2$1, reason: invalid class name */
                /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                final class AnonymousClass1 extends Lambda implements Function0<String> {
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        throw null;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final Object i(Object obj2) {
                    long j = ((Offset) obj2).a;
                    function0.invoke();
                    Handle handle = (Handle) objectRef.f;
                    TextFieldSelectionState textFieldSelectionState2 = textFieldSelectionState;
                    TextFieldSelectionState.e(textFieldSelectionState2, handle, j);
                    TransformedTextFieldState transformedTextFieldState = textFieldSelectionState2.a;
                    longRef.f = j;
                    longRef2.f = Offset.b;
                    textFieldSelectionState2.q = -1;
                    TextLayoutState textLayoutState = textFieldSelectionState2.b;
                    if (!textLayoutState.e(j)) {
                        int iC = textLayoutState.c(j, true);
                        HapticFeedback hapticFeedback = textFieldSelectionState2.g;
                        if (hapticFeedback != null) {
                            hapticFeedback.a();
                        }
                        transformedTextFieldState.getClass();
                        transformedTextFieldState.g(TextRangeKt.a(iC, iC));
                        textFieldSelectionState2.v(true);
                        textFieldSelectionState2.w(TextToolbarState.g);
                    } else if (transformedTextFieldState.c().length() != 0) {
                        int iC2 = textLayoutState.c(j, true);
                        long jY = textFieldSelectionState2.y(TextFieldCharSequenceKt.b(transformedTextFieldState.c(), TextRange.b), iC2, iC2, false, SelectionAdjustment.Companion.e);
                        transformedTextFieldState.g(jY);
                        textFieldSelectionState2.w(TextToolbarState.h);
                        intRef.f = (int) (jY >> 32);
                    }
                    return Unit.a;
                }
            }, new Function0<Unit>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$detectTextFieldLongPressAndAfterDrag$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Ref.LongRef longRef3 = longRef;
                    if (OffsetKt.c(longRef3.f)) {
                        TextFieldSelectionState textFieldSelectionState2 = textFieldSelectionState;
                        textFieldSelectionState2.f();
                        intRef.f = -1;
                        longRef3.f = Offset.d;
                        longRef2.f = Offset.b;
                        textFieldSelectionState2.q = -1;
                    }
                    return Unit.a;
                }
            }, new Function0<Unit>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$detectTextFieldLongPressAndAfterDrag$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Ref.LongRef longRef3 = longRef;
                    if (OffsetKt.c(longRef3.f)) {
                        TextFieldSelectionState textFieldSelectionState2 = textFieldSelectionState;
                        textFieldSelectionState2.f();
                        intRef.f = -1;
                        longRef3.f = Offset.d;
                        longRef2.f = Offset.b;
                        textFieldSelectionState2.q = -1;
                    }
                    return Unit.a;
                }
            }, new Function2<PointerInputChange, Offset, Unit>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$detectTextFieldLongPressAndAfterDrag$5

                /* JADX INFO: renamed from: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$detectTextFieldLongPressAndAfterDrag$5$1, reason: invalid class name */
                /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
                @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
                final class AnonymousClass1 extends Lambda implements Function0<String> {
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        throw null;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    int iIntValue;
                    int iC;
                    long j = ((Offset) obj3).a;
                    TextFieldSelectionState textFieldSelectionState2 = textFieldSelectionState;
                    TransformedTextFieldState transformedTextFieldState = textFieldSelectionState2.a;
                    TextLayoutState textLayoutState = textFieldSelectionState2.b;
                    if (transformedTextFieldState.c().length() != 0) {
                        Ref.LongRef longRef3 = longRef2;
                        long jG = Offset.g(longRef3.f, j);
                        longRef3.f = jG;
                        Ref.LongRef longRef4 = longRef;
                        long jG2 = Offset.g(longRef4.f, jG);
                        Ref.IntRef intRef2 = intRef;
                        int i2 = intRef2.f;
                        SelectionAdjustment selectionAdjustment = SelectionAdjustment.Companion.c;
                        if (i2 >= 0 || textLayoutState.e(jG2)) {
                            int i3 = intRef2.f;
                            Integer numValueOf = Integer.valueOf(i3);
                            if (i3 < 0) {
                                numValueOf = null;
                            }
                            iIntValue = numValueOf != null ? numValueOf.intValue() : textLayoutState.c(longRef4.f, false);
                            iC = textLayoutState.c(jG2, false);
                            if (intRef2.f >= 0 || iIntValue != iC) {
                            }
                        } else {
                            iIntValue = textLayoutState.c(longRef4.f, true);
                            iC = textLayoutState.c(jG2, true);
                            if (iIntValue == iC) {
                                selectionAdjustment = SelectionAdjustment.Companion.a;
                            }
                        }
                        int i4 = iC;
                        SelectionAdjustment selectionAdjustment2 = selectionAdjustment;
                        long g = transformedTextFieldState.c().getG();
                        long jY = textFieldSelectionState2.y(transformedTextFieldState.c(), iIntValue, i4, false, selectionAdjustment2);
                        if (TextRange.g(jY)) {
                            jY = TextRangeKt.a((int) (jY & 4294967295L), (int) (jY >> 32));
                        }
                        if (intRef2.f == -1 && !TextRange.c(jY)) {
                            intRef2.f = (int) (jY >> 32);
                        }
                        boolean zB = TextRange.b(jY, g);
                        Ref.ObjectRef objectRef2 = objectRef;
                        if (!zB) {
                            int i5 = (int) (jY >> 32);
                            int i6 = (int) (g >> 32);
                            Handle handle = Handle.g;
                            if (i5 == i6 || ((int) (jY & 4294967295L)) != ((int) (g & 4294967295L))) {
                                Handle handle2 = Handle.h;
                                if ((i5 == i6 && ((int) (jY & 4294967295L)) != ((int) (g & 4294967295L))) || (i5 + ((int) (jY & 4294967295L))) / 2.0f > (i6 + ((int) (g & 4294967295L))) / 2.0f) {
                                    handle = handle2;
                                }
                            }
                            objectRef2.f = handle;
                        }
                        if (TextRange.c(g) || !TextRange.c(jY)) {
                            transformedTextFieldState.g(jY);
                        }
                        TextFieldSelectionState.e(textFieldSelectionState2, (Handle) objectRef2.f, jG2);
                    }
                    return Unit.a;
                }
            }, this);
            if (objE != coroutineSingletons) {
                objE = unit;
            }
            return objE == coroutineSingletons ? coroutineSingletons : unit;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextFieldSelectionState$textFieldGestures$2(TextFieldSelectionState textFieldSelectionState, PointerInputScope pointerInputScope, Function0 function0, Function0 function1, Continuation continuation) {
        super(2, continuation);
        this.k = textFieldSelectionState;
        this.l = pointerInputScope;
        this.m = function0;
        this.n = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        TextFieldSelectionState$textFieldGestures$2 textFieldSelectionState$textFieldGestures$2 = new TextFieldSelectionState$textFieldGestures$2(this.k, this.l, this.m, this.n, continuation);
        textFieldSelectionState$textFieldGestures$2.j = obj;
        return textFieldSelectionState$textFieldGestures$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TextFieldSelectionState$textFieldGestures$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        ResultKt.b(obj);
        CoroutineScope coroutineScope = (CoroutineScope) this.j;
        CoroutineStart coroutineStart = CoroutineStart.i;
        TextFieldSelectionState textFieldSelectionState = this.k;
        PointerInputScope pointerInputScope = this.l;
        BuildersKt.c(coroutineScope, null, coroutineStart, new AnonymousClass1(textFieldSelectionState, pointerInputScope, null), 1);
        Function0 function0 = this.n;
        PointerInputScope pointerInputScope2 = this.l;
        Function0 function1 = this.m;
        BuildersKt.c(coroutineScope, null, coroutineStart, new AnonymousClass2(textFieldSelectionState, pointerInputScope2, function1, function0, null), 1);
        return BuildersKt.c(coroutineScope, null, coroutineStart, new AnonymousClass3(textFieldSelectionState, pointerInputScope, function1, null), 1);
    }
}
