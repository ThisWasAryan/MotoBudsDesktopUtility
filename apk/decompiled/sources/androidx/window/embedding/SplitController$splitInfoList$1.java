package androidx.window.embedding;

import android.app.Activity;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.e1;
import defpackage.j;
import defpackage.rc;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\u008a@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/channels/ProducerScope;", "", "Landroidx/window/embedding/SplitInfo;"}, k = 3, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "androidx.window.embedding.SplitController$splitInfoList$1", f = "SplitController.kt", l = {61}, m = "invokeSuspend")
final class SplitController$splitInfoList$1 extends SuspendLambda implements Function2<ProducerScope<? super List<? extends SplitInfo>>, Continuation<? super Unit>, Object> {
    public int j;
    public /* synthetic */ Object k;
    public final /* synthetic */ SplitController l;
    public final /* synthetic */ Activity m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplitController$splitInfoList$1(SplitController splitController, Activity activity, Continuation continuation) {
        super(2, continuation);
        this.l = splitController;
        this.m = activity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SplitController$splitInfoList$1 splitController$splitInfoList$1 = new SplitController$splitInfoList$1(this.l, this.m, continuation);
        splitController$splitInfoList$1.k = obj;
        return splitController$splitInfoList$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SplitController$splitInfoList$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        if (i == 0) {
            ResultKt.b(obj);
            ProducerScope producerScope = (ProducerScope) this.k;
            final rc rcVar = new rc(producerScope, 0);
            final SplitController splitController = this.l;
            ExtensionEmbeddingBackend extensionEmbeddingBackend = splitController.a;
            Activity activity = this.m;
            e1 e1Var = new e1(0);
            ReentrantLock reentrantLock = ExtensionEmbeddingBackend.i;
            reentrantLock.lock();
            try {
                if (extensionEmbeddingBackend.c == null) {
                    Log.v("EmbeddingBackend", "Extension not loaded, skipping callback registration.");
                    rcVar.accept(EmptyList.f);
                } else {
                    ExtensionEmbeddingBackend.SplitListenerWrapper splitListenerWrapper = new ExtensionEmbeddingBackend.SplitListenerWrapper(activity, e1Var, rcVar);
                    extensionEmbeddingBackend.d.add(splitListenerWrapper);
                    splitListenerWrapper.a(extensionEmbeddingBackend.e.a);
                }
                Function0<Unit> function0 = new Function0<Unit>() { // from class: androidx.window.embedding.SplitController$splitInfoList$1.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        CopyOnWriteArrayList<ExtensionEmbeddingBackend.SplitListenerWrapper> copyOnWriteArrayList = splitController.a.d;
                        ReentrantLock reentrantLock2 = ExtensionEmbeddingBackend.i;
                        reentrantLock2.lock();
                        try {
                            for (ExtensionEmbeddingBackend.SplitListenerWrapper splitListenerWrapper2 : copyOnWriteArrayList) {
                                if (splitListenerWrapper2.b == rcVar) {
                                    copyOnWriteArrayList.remove(splitListenerWrapper2);
                                    break;
                                }
                            }
                            return Unit.a;
                        } finally {
                            reentrantLock2.unlock();
                        }
                    }
                };
                this.j = 1;
                if (ProduceKt.a(producerScope, function0, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } finally {
                reentrantLock.unlock();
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
