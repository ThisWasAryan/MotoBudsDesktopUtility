package androidx.compose.foundation.text;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.foundation.text.selection.TextFieldSelectionManager;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.ui.text.input.EditProcessor;
import androidx.compose.ui.text.input.ImeOptions;
import androidx.compose.ui.text.input.OffsetMapping;
import androidx.compose.ui.text.input.TextFieldValue;
import androidx.compose.ui.text.input.TextInputService;
import androidx.compose.ui.text.input.TextInputServiceAndroid;
import androidx.compose.ui.text.input.TextInputSession;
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
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.AbstractFlow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$2", f = "CoreTextField.kt", l = {348}, m = "invokeSuspend")
final class CoreTextFieldKt$CoreTextField$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ TextFieldState k;
    public final /* synthetic */ MutableState l;
    public final /* synthetic */ TextInputService m;
    public final /* synthetic */ TextFieldSelectionManager n;
    public final /* synthetic */ ImeOptions o;
    public final /* synthetic */ OffsetMapping p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoreTextFieldKt$CoreTextField$2(TextFieldState textFieldState, MutableState mutableState, TextInputService textInputService, TextFieldSelectionManager textFieldSelectionManager, ImeOptions imeOptions, OffsetMapping offsetMapping, Continuation continuation) {
        super(2, continuation);
        this.k = textFieldState;
        this.l = mutableState;
        this.m = textInputService;
        this.n = textFieldSelectionManager;
        this.o = imeOptions;
        this.p = offsetMapping;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new CoreTextFieldKt$CoreTextField$2(this.k, this.l, this.m, this.n, this.o, this.p, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CoreTextFieldKt$CoreTextField$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        final TextFieldState textFieldState = this.k;
        try {
            if (i == 0) {
                ResultKt.b(obj);
                final MutableState mutableState = this.l;
                Flow flowK = SnapshotStateKt.k(new Function0<Boolean>() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$2.1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Boolean bool = (Boolean) mutableState.getF();
                        bool.getClass();
                        return bool;
                    }
                });
                final TextInputService textInputService = this.m;
                final TextFieldSelectionManager textFieldSelectionManager = this.n;
                final ImeOptions imeOptions = this.o;
                final OffsetMapping offsetMapping = this.p;
                FlowCollector flowCollector = new FlowCollector() { // from class: androidx.compose.foundation.text.CoreTextFieldKt$CoreTextField$2.2
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                        TextFieldState textFieldState2 = textFieldState;
                        if (zBooleanValue && textFieldState2.b()) {
                            TextFieldValue textFieldValueI = textFieldSelectionManager.i();
                            EditProcessor editProcessor = textFieldState2.d;
                            Function1 function1 = textFieldState2.t;
                            Function1 function2 = textFieldState2.u;
                            Ref.ObjectRef objectRef = new Ref.ObjectRef();
                            TextFieldDelegate$Companion$restartInput$1 textFieldDelegate$Companion$restartInput$1 = new TextFieldDelegate$Companion$restartInput$1(editProcessor, function1, objectRef);
                            TextInputService textInputService2 = textInputService;
                            TextInputServiceAndroid textInputServiceAndroid = textInputService2.a;
                            textInputServiceAndroid.e(textFieldValueI, imeOptions, textFieldDelegate$Companion$restartInput$1, function2);
                            TextInputSession textInputSession = new TextInputSession(textInputService2, textInputServiceAndroid);
                            textInputService2.b.set(textInputSession);
                            objectRef.f = textInputSession;
                            textFieldState2.e = textInputSession;
                            CoreTextFieldKt.f(textFieldState2, textFieldValueI, offsetMapping);
                        } else {
                            CoreTextFieldKt.e(textFieldState2);
                        }
                        return Unit.a;
                    }
                };
                this.j = 1;
                if (((AbstractFlow) flowK).b(flowCollector, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i != 1) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.b(obj);
            }
            CoreTextFieldKt.e(textFieldState);
            return Unit.a;
        } catch (Throwable th) {
            CoreTextFieldKt.e(textFieldState);
            throw th;
        }
    }
}
