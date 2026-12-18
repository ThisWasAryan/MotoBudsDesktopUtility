package com.motorola.buds.core.firmware;

import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.otalib.OTALibrary;
import com.motorola.otalib.main.OtaLibService;
import com.motorola.otalib.platform.OTALogger;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.buds.core.firmware.MotoBudsFirmwareService$unbindOTALib$1", f = "MotoBudsFirmwareService.kt", l = {}, m = "invokeSuspend", v = 2)
final class MotoBudsFirmwareService$unbindOTALib$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ MotoBudsFirmwareService j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MotoBudsFirmwareService$unbindOTALib$1(MotoBudsFirmwareService motoBudsFirmwareService, Continuation continuation) {
        super(2, continuation);
        this.j = motoBudsFirmwareService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MotoBudsFirmwareService$unbindOTALib$1(this.j, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        MotoBudsFirmwareService$unbindOTALib$1 motoBudsFirmwareService$unbindOTALib$1 = (MotoBudsFirmwareService$unbindOTALib$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.a;
        motoBudsFirmwareService$unbindOTALib$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        OTALibrary oTALibrary;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        ResultKt.b(obj);
        MotoBudsFirmwareService motoBudsFirmwareService = this.j;
        if (motoBudsFirmwareService.j) {
            try {
                OtaLibService otaLibService = motoBudsFirmwareService.k;
                if (otaLibService != null && (oTALibrary = otaLibService.a) != null) {
                    OTALogger.d(com.motorola.otalib.cdsservice.utils.OTALogger.b(OTALibrary.e()), "Stopping Engine");
                    CoroutineScopeKt.b(oTALibrary.d, null);
                }
            } catch (Exception e) {
                Log.e("MotoBudsFirmwareService", "Error unbinding from OtaLibService", e);
            }
            motoBudsFirmwareService.k = null;
            motoBudsFirmwareService.j = false;
        }
        return Unit.a;
    }
}
