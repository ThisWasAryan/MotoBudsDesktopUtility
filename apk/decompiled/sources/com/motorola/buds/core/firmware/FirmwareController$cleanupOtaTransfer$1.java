package com.motorola.buds.core.firmware;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.datastore.preferences.core.PreferencesKt;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.buds.core.firmware.FirmwareController$cleanupOtaTransfer$1", f = "FirmwareController.kt", l = {971}, m = "invokeSuspend", v = 2)
final class FirmwareController$cleanupOtaTransfer$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ FirmwareController k;
    public final /* synthetic */ FirmwareDevice l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FirmwareController$cleanupOtaTransfer$1(FirmwareController firmwareController, FirmwareDevice firmwareDevice, Continuation continuation) {
        super(2, continuation);
        this.k = firmwareController;
        this.l = firmwareDevice;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FirmwareController$cleanupOtaTransfer$1(this.k, this.l, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FirmwareController$cleanupOtaTransfer$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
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
        FirmwareRepository firmwareRepository = this.k.a;
        String str = this.l.a.a;
        this.j = 1;
        Object objA = PreferencesKt.a(firmwareRepository.a, new FirmwareRepository$removeOtaProgress$2(str, null), this);
        if (objA != coroutineSingletons) {
            objA = unit;
        }
        return objA == coroutineSingletons ? coroutineSingletons : unit;
    }
}
