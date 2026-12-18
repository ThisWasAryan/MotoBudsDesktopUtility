package com.motorola.budslib.kmp.server.utils;

import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.budslib.kmp.BudsLogger;
import com.motorola.budslib.kmp.proxy.BudsProxy;
import com.motorola.budslib.kmp.proxy.BudsProxy$retryHelper$1;
import com.motorola.budslib.kmp.server.constant.BudsPacket;
import defpackage.j;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.budslib.kmp.server.utils.RetryHelper$retry$1", f = "RetryHelper.kt", l = {91}, m = "invokeSuspend", v = 2)
final class RetryHelper$retry$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ RetryHelper k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RetryHelper$retry$1(RetryHelper retryHelper, Continuation continuation) {
        super(2, continuation);
        this.k = retryHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new RetryHelper$retry$1(this.k, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((RetryHelper$retry$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x006f  */
    /* JADX WARN: Instruction removed from duplicated block: B:23:0x006f, please report this as an issue */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x0057 -> B:16:0x005a). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        RetryHelper retryHelper = this.k;
        BudsProxy$retryHelper$1 budsProxy$retryHelper$1 = retryHelper.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        if (i == 0) {
            ResultKt.b(obj);
            if (retryHelper.e < 3 || retryHelper.f) {
                if (!retryHelper.f) {
                    int i2 = retryHelper.d;
                    Map map = BudsPacket.PDU.g;
                    Log.e("BudsProxy", "onFailure operation [" + BudsPacket.PDU.Companion.a(i2) + "], disconnecting", null);
                    BudsProxy budsProxy = budsProxy$retryHelper$1.a;
                    budsProxy.p();
                    budsProxy.c.a();
                }
                return Unit.a;
            }
            Map map2 = BudsPacket.PDU.g;
            BudsLogger.a("RetryHelper", "try operation [" + BudsPacket.PDU.Companion.a(retryHelper.d) + "] (attempt " + (retryHelper.e + 1) + ")");
            this.j = 1;
            if (DelayKt.b(2000L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.b(obj);
        }
        if (!retryHelper.f) {
            int i3 = retryHelper.e + 1;
            retryHelper.e = i3;
            if (i3 <= 3) {
                budsProxy$retryHelper$1.a(i3, retryHelper.d);
            }
        }
        if (retryHelper.e < 3) {
        }
        if (!retryHelper.f) {
            int i4 = retryHelper.d;
            Map map3 = BudsPacket.PDU.g;
            Log.e("BudsProxy", "onFailure operation [" + BudsPacket.PDU.Companion.a(i4) + "], disconnecting", null);
            BudsProxy budsProxy2 = budsProxy$retryHelper$1.a;
            budsProxy2.p();
            budsProxy2.c.a();
        }
        return Unit.a;
    }
}
