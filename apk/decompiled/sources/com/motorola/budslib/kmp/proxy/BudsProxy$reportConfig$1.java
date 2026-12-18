package com.motorola.budslib.kmp.proxy;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.budslib.kmp.BudsSession;
import com.motorola.budslib.kmp.models.CheckpointConfigResult;
import com.motorola.budslib.kmp.models.CommonBluetoothDevice;
import com.motorola.budslib.kmp.sdk.BudsConfigListener;
import com.motorola.budslib.kmp.sdk.constant.configs.BudsConfig;
import com.motorola.budslib.kmp.sdk.constant.configs.CheckPointDataConfig;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.budslib.kmp.proxy.BudsProxy$reportConfig$1", f = "BudsProxy.kt", l = {}, m = "invokeSuspend", v = 2)
final class BudsProxy$reportConfig$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ BudsProxy j;
    public final /* synthetic */ List k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BudsProxy$reportConfig$1(BudsProxy budsProxy, List list, Continuation continuation) {
        super(2, continuation);
        this.j = budsProxy;
        this.k = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BudsProxy$reportConfig$1(this.j, this.k, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        BudsProxy$reportConfig$1 budsProxy$reportConfig$1 = (BudsProxy$reportConfig$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.a;
        budsProxy$reportConfig$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List listK0;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        ResultKt.b(obj);
        BudsProxy budsProxy = this.j;
        BudsSession budsSession = budsProxy.e;
        if (budsSession != null) {
            CommonBluetoothDevice commonBluetoothDevice = budsProxy.a;
            List<BudsConfig> list = this.k;
            commonBluetoothDevice.getClass();
            for (BudsConfig budsConfig : list) {
                budsSession.u(budsConfig);
                CheckPointDataConfig checkPointDataConfig = budsConfig instanceof CheckPointDataConfig ? (CheckPointDataConfig) budsConfig : null;
                if (checkPointDataConfig != null && checkPointDataConfig.c == -1) {
                    budsSession.j.f(new CheckpointConfigResult(checkPointDataConfig));
                }
                synchronized (budsSession.c) {
                    listK0 = CollectionsKt.k0(budsSession.f);
                }
                Iterator it = listK0.iterator();
                while (it.hasNext()) {
                    ((BudsConfigListener) it.next()).e(commonBluetoothDevice, budsConfig);
                }
            }
        }
        return Unit.a;
    }
}
