package com.motorola.otalib.main.Downloader;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.otalib.common.Environment.ApplicationEnv;
import com.motorola.otalib.platform.OTALogger;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.otalib.main.Downloader.ResetSMToGettingDescriptorExceptionHandler$handleException$1", f = "ResetSMToGettingDescriptorExceptionHandler.kt", l = {73}, m = "invokeSuspend", v = 1)
final class ResetSMToGettingDescriptorExceptionHandler$handleException$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ Ref.LongRef k;
    public final /* synthetic */ int l;
    public final /* synthetic */ String m;
    public final /* synthetic */ ResetSMToGettingDescriptorExceptionHandler n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ResetSMToGettingDescriptorExceptionHandler$handleException$1(Ref.LongRef longRef, int i, String str, ResetSMToGettingDescriptorExceptionHandler resetSMToGettingDescriptorExceptionHandler, Continuation continuation) {
        super(2, continuation);
        this.k = longRef;
        this.l = i;
        this.m = str;
        this.n = resetSMToGettingDescriptorExceptionHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ResetSMToGettingDescriptorExceptionHandler$handleException$1(this.k, this.l, this.m, this.n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ResetSMToGettingDescriptorExceptionHandler$handleException$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        if (i == 0) {
            ResultKt.b(obj);
            long j = this.k.f * 1000;
            this.j = 1;
            if (DelayKt.b(j, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.b(obj);
        }
        int i2 = this.l;
        String str = this.m;
        if (i2 > 0) {
            String str2 = "ResetSMToGettingDescriptorExceptionHandler.handleException, encountered exception " + str + " go and fetch new download url";
            OTALogger.d("ResetSMToGettingDescriptorEH", str2);
            ResetSMToGettingDescriptorExceptionHandler.e = false;
            ResetSMToGettingDescriptorExceptionHandler resetSMToGettingDescriptorExceptionHandler = this.n;
            resetSMToGettingDescriptorExceptionHandler.d.g(resetSMToGettingDescriptorExceptionHandler.a, ApplicationEnv.PackageState.j, str2);
            resetSMToGettingDescriptorExceptionHandler.c.u();
        } else {
            OTALogger.d("ResetSMToGettingDescriptorEH", "ResetSMToGettingDescriptorExceptionHandler.handleException, encountered exception " + str + " but retryCount " + i2 + " so drop this to floor");
        }
        return Unit.a;
    }
}
