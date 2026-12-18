package androidx.compose.foundation.text2.input.internal;

import android.view.inputmethod.EditorInfo;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.text2.input.TextFieldCharSequence;
import androidx.compose.foundation.text2.input.TextFieldState;
import androidx.compose.foundation.text2.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$2$2$textInputSession$1;
import androidx.compose.foundation.text2.input.internal.ComposeInputMethodManager;
import androidx.compose.foundation.text2.input.internal.StatelessInputConnection;
import androidx.compose.foundation.text2.input.internal.TransformedTextFieldState;
import androidx.compose.ui.platform.PlatformTextInputMethodRequest;
import androidx.compose.ui.platform.PlatformTextInputSession;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.input.ImeOptions;
import com.lenovo.quantum.core.apibridge.dataV1.LargeParcelableBase;
import defpackage.j;
import defpackage.l;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0001\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "androidx.compose.foundation.text2.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$2", f = "AndroidTextInputSession.android.kt", l = {73}, m = "invokeSuspend")
final class AndroidTextInputSession_androidKt$platformSpecificTextInputSession$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<?>, Object> {
    public int j;
    public /* synthetic */ Object k;
    public final /* synthetic */ PlatformTextInputSession l;
    public final /* synthetic */ TransformedTextFieldState m;
    public final /* synthetic */ ComposeInputMethodManager n;
    public final /* synthetic */ ImeOptions o;
    public final /* synthetic */ Function1 p;

    /* JADX INFO: renamed from: androidx.compose.foundation.text2.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    @DebugMetadata(c = "androidx.compose.foundation.text2.input.internal.AndroidTextInputSession_androidKt$platformSpecificTextInputSession$2$1", f = "AndroidTextInputSession.android.kt", l = {52}, m = "invokeSuspend")
    final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int j;
        public final /* synthetic */ TransformedTextFieldState k;
        public final /* synthetic */ ComposeInputMethodManager l;
        public final /* synthetic */ ImeOptions m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(TransformedTextFieldState transformedTextFieldState, ComposeInputMethodManager composeInputMethodManager, ImeOptions imeOptions, Continuation continuation) {
            super(2, continuation);
            this.k = transformedTextFieldState;
            this.l = composeInputMethodManager;
            this.m = imeOptions;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.k, this.l, this.m, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            return CoroutineSingletons.f;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r5v1, types: [w0] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
            int i = this.j;
            if (i != 0) {
                if (i == 1) {
                    throw l.u(obj);
                }
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.b(obj);
            final ComposeInputMethodManager composeInputMethodManager = this.l;
            final ImeOptions imeOptions = this.m;
            ?? r5 = new TextFieldState.NotifyImeListener() { // from class: w0
                @Override // androidx.compose.foundation.text2.input.TextFieldState.NotifyImeListener
                public final void a(TextFieldCharSequence textFieldCharSequence, TextFieldCharSequence textFieldCharSequence2) {
                    boolean zB = TextRange.b(textFieldCharSequence.getG(), textFieldCharSequence2.getG());
                    ComposeInputMethodManager composeInputMethodManager2 = composeInputMethodManager;
                    if (!zB || !Intrinsics.a(textFieldCharSequence.getH(), textFieldCharSequence2.getH())) {
                        int iF = TextRange.f(textFieldCharSequence2.getG());
                        int iE = TextRange.e(textFieldCharSequence2.getG());
                        TextRange h = textFieldCharSequence2.getH();
                        int iF2 = h != null ? TextRange.f(h.a) : -1;
                        TextRange h2 = textFieldCharSequence2.getH();
                        composeInputMethodManager2.a(iF, iE, iF2, h2 != null ? TextRange.e(h2.a) : -1);
                    }
                    if (textFieldCharSequence.b(textFieldCharSequence2) || imeOptions.d == 7) {
                        return;
                    }
                    composeInputMethodManager2.b();
                }
            };
            this.j = 1;
            this.k.b(r5, this);
            return coroutineSingletons;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidTextInputSession_androidKt$platformSpecificTextInputSession$2(PlatformTextInputSession platformTextInputSession, TransformedTextFieldState transformedTextFieldState, ComposeInputMethodManager composeInputMethodManager, ImeOptions imeOptions, Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.l = platformTextInputSession;
        this.m = transformedTextFieldState;
        this.n = composeInputMethodManager;
        this.o = imeOptions;
        this.p = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        AndroidTextInputSession_androidKt$platformSpecificTextInputSession$2 androidTextInputSession_androidKt$platformSpecificTextInputSession$2 = new AndroidTextInputSession_androidKt$platformSpecificTextInputSession$2(this.l, this.m, this.n, this.o, this.p, continuation);
        androidTextInputSession_androidKt$platformSpecificTextInputSession$2.k = obj;
        return androidTextInputSession_androidKt$platformSpecificTextInputSession$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((AndroidTextInputSession_androidKt$platformSpecificTextInputSession$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        return CoroutineSingletons.f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v3, types: [v0] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        if (i != 0) {
            if (i == 1) {
                throw l.u(obj);
            }
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.b(obj);
        CoroutineScope coroutineScope = (CoroutineScope) this.k;
        CoroutineStart coroutineStart = CoroutineStart.i;
        final TransformedTextFieldState transformedTextFieldState = this.m;
        final ComposeInputMethodManager composeInputMethodManager = this.n;
        final ImeOptions imeOptions = this.o;
        BuildersKt.c(coroutineScope, null, coroutineStart, new AnonymousClass1(transformedTextFieldState, composeInputMethodManager, imeOptions, null), 1);
        final Function1 function1 = this.p;
        ?? r9 = new PlatformTextInputMethodRequest() { // from class: v0
            @Override // androidx.compose.ui.platform.PlatformTextInputMethodRequest
            public final StatelessInputConnection a(EditorInfo editorInfo) {
                int i2;
                int i3;
                TransformedTextFieldState transformedTextFieldState2 = transformedTextFieldState;
                AndroidTextInputSession_androidKt$platformSpecificTextInputSession$2$2$textInputSession$1 androidTextInputSession_androidKt$platformSpecificTextInputSession$2$2$textInputSession$1 = new AndroidTextInputSession_androidKt$platformSpecificTextInputSession$2$2$textInputSession$1(transformedTextFieldState2, composeInputMethodManager, function1);
                TextFieldCharSequence textFieldCharSequenceC = transformedTextFieldState2.c();
                ImeOptions imeOptions2 = imeOptions;
                int i4 = imeOptions2.e;
                boolean z = imeOptions2.a;
                if (i4 == 1) {
                    i2 = z ? 6 : 0;
                } else if (i4 == 0) {
                    i2 = 1;
                } else if (i4 == 2) {
                    i2 = 2;
                } else if (i4 == 6) {
                    i2 = 5;
                } else if (i4 == 5) {
                    i2 = 7;
                } else if (i4 == 3) {
                    i2 = 3;
                } else if (i4 == 4) {
                    i2 = 4;
                } else {
                    if (i4 != 7) {
                        j.m("invalid ImeAction");
                        return null;
                    }
                }
                editorInfo.imeOptions = i2;
                int i5 = imeOptions2.d;
                if (i5 == 1) {
                    i3 = 1;
                } else if (i5 == 2) {
                    editorInfo.imeOptions = Integer.MIN_VALUE | i2;
                    i3 = 1;
                } else if (i5 == 3) {
                    i3 = 2;
                } else if (i5 == 4) {
                    i3 = 3;
                } else if (i5 == 5) {
                    i3 = 17;
                } else if (i5 == 6) {
                    i3 = 33;
                } else if (i5 == 7) {
                    i3 = 129;
                } else if (i5 == 8) {
                    i3 = 18;
                } else {
                    if (i5 != 9) {
                        j.m("Invalid Keyboard Type");
                        return null;
                    }
                    i3 = 8194;
                }
                editorInfo.inputType = i3;
                if (!z && (i3 & 1) == 1) {
                    editorInfo.inputType = 131072 | i3;
                    if (i4 == 1) {
                        editorInfo.imeOptions |= 1073741824;
                    }
                }
                int i6 = editorInfo.inputType;
                if ((i6 & 1) == 1) {
                    int i7 = imeOptions2.b;
                    if (i7 == 1) {
                        editorInfo.inputType = i6 | 4096;
                    } else if (i7 == 2) {
                        editorInfo.inputType = i6 | 8192;
                    } else if (i7 == 3) {
                        editorInfo.inputType = i6 | 16384;
                    }
                    if (imeOptions2.c) {
                        editorInfo.inputType |= LargeParcelableBase.MAX_DIRECT_PAYLOAD_SIZE;
                    }
                }
                long jC = textFieldCharSequenceC.getG();
                int i8 = TextRange.c;
                editorInfo.initialSelStart = (int) (jC >> 32);
                editorInfo.initialSelEnd = (int) (textFieldCharSequenceC.getG() & 4294967295L);
                editorInfo.setInitialSurroundingSubText(textFieldCharSequenceC, 0);
                editorInfo.imeOptions |= 33554432;
                return new StatelessInputConnection(androidTextInputSession_androidKt$platformSpecificTextInputSession$2$2$textInputSession$1);
            }
        };
        this.j = 1;
        this.l.e(r9, this);
        return coroutineSingletons;
    }
}
