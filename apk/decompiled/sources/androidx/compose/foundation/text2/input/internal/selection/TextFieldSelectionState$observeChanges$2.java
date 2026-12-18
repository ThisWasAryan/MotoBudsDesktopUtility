package androidx.compose.foundation.text2.input.internal.selection;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.text.selection.SelectionManagerKt;
import androidx.compose.foundation.text2.input.InputTransformation;
import androidx.compose.foundation.text2.input.TextFieldCharSequence;
import androidx.compose.foundation.text2.input.TextFieldState;
import androidx.compose.foundation.text2.input.internal.EditingBuffer;
import androidx.compose.foundation.text2.input.internal.TextLayoutState;
import androidx.compose.foundation.text2.input.internal.TransformedTextFieldState;
import androidx.compose.foundation.text2.input.internal.undo.TextFieldEditUndoBehavior;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.RectKt;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.platform.ClipboardManager;
import androidx.compose.ui.platform.TextToolbar;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextRange;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.AbstractFlow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "Lkotlinx/coroutines/Job;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$observeChanges$2", f = "TextFieldSelectionState.kt", l = {}, m = "invokeSuspend")
final class TextFieldSelectionState$observeChanges$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Job>, Object> {
    public /* synthetic */ Object j;
    public final /* synthetic */ TextFieldSelectionState k;

    /* JADX INFO: renamed from: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$observeChanges$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$observeChanges$2$1", f = "TextFieldSelectionState.kt", l = {394}, m = "invokeSuspend")
    final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int j;
        public final /* synthetic */ TextFieldSelectionState k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(TextFieldSelectionState textFieldSelectionState, Continuation continuation) {
            super(2, continuation);
            this.k = textFieldSelectionState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.k, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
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
            final TextFieldSelectionState textFieldSelectionState = this.k;
            final Flow flowJ = FlowKt.j(TextFieldSelectionState$observeTextChanges$3.n, SnapshotStateKt.k(new Function0<TextFieldCharSequence>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$observeTextChanges$2
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return textFieldSelectionState.a.c();
                }
            }));
            Object objB = new Flow<Object>() { // from class: kotlinx.coroutines.flow.FlowKt__LimitKt$drop$$inlined$unsafeFlow$1
                @Override // kotlinx.coroutines.flow.Flow
                public final Object b(FlowCollector flowCollector, Continuation continuation) {
                    Object objB2 = ((DistinctFlowImpl) flowJ).b(new FlowKt__LimitKt$drop$2$1(new Ref.IntRef(), flowCollector), continuation);
                    return objB2 == CoroutineSingletons.f ? objB2 : Unit.a;
                }
            }.b(new FlowCollector() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$observeTextChanges$4
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    TextFieldSelectionState textFieldSelectionState2 = textFieldSelectionState;
                    textFieldSelectionState2.v(false);
                    textFieldSelectionState2.w(TextToolbarState.f);
                    return Unit.a;
                }
            }, this);
            if (objB != coroutineSingletons) {
                objB = unit;
            }
            return objB == coroutineSingletons ? coroutineSingletons : unit;
        }
    }

    /* JADX INFO: renamed from: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$observeChanges$2$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$observeChanges$2$2", f = "TextFieldSelectionState.kt", l = {395}, m = "invokeSuspend")
    final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int j;
        public final /* synthetic */ TextFieldSelectionState k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(TextFieldSelectionState textFieldSelectionState, Continuation continuation) {
            super(2, continuation);
            this.k = textFieldSelectionState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(this.k, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) throws Throwable {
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
            final TextFieldSelectionState textFieldSelectionState = this.k;
            Object objB = ((AbstractFlow) SnapshotStateKt.k(new Function0<Rect>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$observeTextToolbarVisibility$2
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    float fE;
                    Rect rect;
                    TextFieldSelectionState textFieldSelectionState2 = textFieldSelectionState;
                    TransformedTextFieldState transformedTextFieldState = textFieldSelectionState2.a;
                    boolean zC = TextRange.c(transformedTextFieldState.c().getG());
                    if (((zC && textFieldSelectionState2.q() == TextToolbarState.g) || (!zC && textFieldSelectionState2.q() == TextToolbarState.h)) && textFieldSelectionState2.m() == null && ((Boolean) textFieldSelectionState2.j.getF()).booleanValue()) {
                        LayoutCoordinates layoutCoordinatesP = textFieldSelectionState2.p();
                        Rect rectC = layoutCoordinatesP != null ? SelectionManagerKt.c(layoutCoordinatesP) : null;
                        if (rectC != null) {
                            LayoutCoordinates layoutCoordinatesP2 = textFieldSelectionState2.p();
                            Offset offset = layoutCoordinatesP2 != null ? new Offset(layoutCoordinatesP2.L(rectC.f())) : null;
                            offset.getClass();
                            Rect rectA = RectKt.a(offset.a, rectC.e());
                            TextLayoutState textLayoutState = textFieldSelectionState2.b;
                            TextFieldCharSequence textFieldCharSequenceC = transformedTextFieldState.c();
                            if (TextRange.c(textFieldCharSequenceC.getG())) {
                                LayoutCoordinates layoutCoordinatesP3 = textFieldSelectionState2.p();
                                rect = RectKt.a(layoutCoordinatesP3 != null ? layoutCoordinatesP3.L(textFieldSelectionState2.l().f()) : Offset.b, textFieldSelectionState2.l().e());
                            } else {
                                LayoutCoordinates layoutCoordinatesP4 = textFieldSelectionState2.p();
                                long jL = layoutCoordinatesP4 != null ? layoutCoordinatesP4.L(textFieldSelectionState2.o(true)) : Offset.b;
                                LayoutCoordinates layoutCoordinatesP5 = textFieldSelectionState2.p();
                                long jL2 = layoutCoordinatesP5 != null ? layoutCoordinatesP5.L(textFieldSelectionState2.o(false)) : Offset.b;
                                LayoutCoordinates layoutCoordinatesP6 = textFieldSelectionState2.p();
                                float fE2 = 0.0f;
                                if (layoutCoordinatesP6 != null) {
                                    TextLayoutResult textLayoutResultB = textLayoutState.b();
                                    fE = Offset.e(layoutCoordinatesP6.L(OffsetKt.a(0.0f, textLayoutResultB != null ? textLayoutResultB.c((int) (textFieldCharSequenceC.getG() >> 32)).b : 0.0f)));
                                } else {
                                    fE = 0.0f;
                                }
                                LayoutCoordinates layoutCoordinatesP7 = textFieldSelectionState2.p();
                                if (layoutCoordinatesP7 != null) {
                                    TextLayoutResult textLayoutResultB2 = textLayoutState.b();
                                    fE2 = Offset.e(layoutCoordinatesP7.L(OffsetKt.a(0.0f, textLayoutResultB2 != null ? textLayoutResultB2.c((int) (textFieldCharSequenceC.getG() & 4294967295L)).b : 0.0f)));
                                }
                                rect = new Rect(Math.min(Offset.d(jL), Offset.d(jL2)), Math.min(fE, fE2), Math.max(Offset.d(jL), Offset.d(jL2)), Math.max(Offset.e(jL), Offset.e(jL2)));
                            }
                            Rect rect2 = rectA.i(rect) ? rect : null;
                            if (rect2 != null) {
                                return rect2.h(rectA);
                            }
                        }
                    }
                    return Rect.e;
                }
            })).b(new FlowCollector() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$observeTextToolbarVisibility$3
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    ClipboardManager clipboardManager;
                    Rect rect = (Rect) obj2;
                    boolean zA = Intrinsics.a(rect, Rect.e);
                    final TextFieldSelectionState textFieldSelectionState2 = textFieldSelectionState;
                    if (zA) {
                        textFieldSelectionState2.r();
                    } else {
                        TransformedTextFieldState transformedTextFieldState = textFieldSelectionState2.a;
                        long g = transformedTextFieldState.c().getG();
                        Function0<Unit> function0 = (!textFieldSelectionState2.d || textFieldSelectionState2.e || (clipboardManager = textFieldSelectionState2.i) == null || !clipboardManager.a()) ? null : new Function0<Unit>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$showTextToolbar$paste$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                TextFieldSelectionState textFieldSelectionState3 = textFieldSelectionState2;
                                textFieldSelectionState3.t();
                                textFieldSelectionState3.w(TextToolbarState.f);
                                return Unit.a;
                            }
                        };
                        Function0<Unit> function1 = !TextRange.c(g) ? new Function0<Unit>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$showTextToolbar$copy$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                TextFieldSelectionState textFieldSelectionState3 = textFieldSelectionState2;
                                textFieldSelectionState3.g(true);
                                textFieldSelectionState3.w(TextToolbarState.f);
                                return Unit.a;
                            }
                        } : null;
                        Function0<Unit> function2 = (TextRange.c(g) || !textFieldSelectionState2.d || textFieldSelectionState2.e) ? null : new Function0<Unit>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$showTextToolbar$cut$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                TextFieldSelectionState textFieldSelectionState3 = textFieldSelectionState2;
                                textFieldSelectionState3.i();
                                textFieldSelectionState3.w(TextToolbarState.f);
                                return Unit.a;
                            }
                        };
                        Function0<Unit> function3 = TextRange.d(g) != transformedTextFieldState.c().length() ? new Function0<Unit>() { // from class: androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$showTextToolbar$selectAll$1
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                TextFieldSelectionState textFieldSelectionState3 = textFieldSelectionState2;
                                TransformedTextFieldState transformedTextFieldState2 = textFieldSelectionState3.a;
                                TextFieldState textFieldState = transformedTextFieldState2.a;
                                InputTransformation inputTransformation = transformedTextFieldState2.b;
                                TextFieldCharSequence textFieldCharSequenceB = textFieldState.b();
                                textFieldState.b.b.e();
                                EditingBuffer editingBuffer = textFieldState.b;
                                editingBuffer.h(0, editingBuffer.a.length());
                                if (textFieldState.b.b.a.h != 0 || !TextRange.b(textFieldCharSequenceB.getG(), textFieldState.b.e()) || !Intrinsics.a(textFieldCharSequenceB.getH(), textFieldState.b.d())) {
                                    TextFieldState.a(textFieldState, textFieldCharSequenceB, inputTransformation, true, TextFieldEditUndoBehavior.f);
                                }
                                textFieldSelectionState3.w(TextToolbarState.h);
                                return Unit.a;
                            }
                        } : null;
                        TextToolbar textToolbar = textFieldSelectionState2.h;
                        if (textToolbar != null) {
                            textToolbar.a(rect, function1, function0, function2, function3);
                        }
                    }
                    return Unit.a;
                }
            }, this);
            if (objB != coroutineSingletons) {
                objB = unit;
            }
            return objB == coroutineSingletons ? coroutineSingletons : unit;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextFieldSelectionState$observeChanges$2(TextFieldSelectionState textFieldSelectionState, Continuation continuation) {
        super(2, continuation);
        this.k = textFieldSelectionState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        TextFieldSelectionState$observeChanges$2 textFieldSelectionState$observeChanges$2 = new TextFieldSelectionState$observeChanges$2(this.k, continuation);
        textFieldSelectionState$observeChanges$2.j = obj;
        return textFieldSelectionState$observeChanges$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((TextFieldSelectionState$observeChanges$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        ResultKt.b(obj);
        CoroutineScope coroutineScope = (CoroutineScope) this.j;
        TextFieldSelectionState textFieldSelectionState = this.k;
        BuildersKt.c(coroutineScope, null, null, new AnonymousClass1(textFieldSelectionState, null), 3);
        return BuildersKt.c(coroutineScope, null, null, new AnonymousClass2(textFieldSelectionState, null), 3);
    }
}
