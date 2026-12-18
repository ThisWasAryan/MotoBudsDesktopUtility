package com.motorola.buds.core.firmware;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.otalib.OTALibrary;
import com.motorola.otalib.common.Environment.AndroidDB;
import com.motorola.otalib.db.OTALibQueries;
import com.motorola.otalib.main.LibCussm;
import com.motorola.otalib.main.checkUpdate.UpdateSessionInfo;
import com.motorola.otalib.platform.AndroidKeyValueStorage;
import defpackage.aa;
import defpackage.j;
import java.util.List;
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
@DebugMetadata(c = "com.motorola.buds.core.firmware.FirmwareController$handleStatusUpdate$2", f = "FirmwareController.kt", l = {545}, m = "invokeSuspend", v = 2)
final class FirmwareController$handleStatusUpdate$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ FirmwareController k;
    public final /* synthetic */ FirmwareDevice l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FirmwareController$handleStatusUpdate$2(FirmwareController firmwareController, FirmwareDevice firmwareDevice, Continuation continuation) {
        super(2, continuation);
        this.k = firmwareController;
        this.l = firmwareDevice;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FirmwareController$handleStatusUpdate$2(this.k, this.l, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FirmwareController$handleStatusUpdate$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        if (i == 0) {
            ResultKt.b(obj);
            this.j = 1;
            if (DelayKt.b(3000L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.b(obj);
        }
        FirmwareController firmwareController = this.k;
        OTALibrary oTALibrary = firmwareController.j().a;
        if (oTALibrary != null) {
            LibCussm libCussm = oTALibrary.f;
            AndroidDB androidDB = libCussm.c;
            List<String> listB = androidDB.b();
            if (listB != null) {
                for (String str : listB) {
                    libCussm.k(str);
                    UpdateSessionInfo.Companion companion = UpdateSessionInfo.INSTANCE;
                    AndroidKeyValueStorage androidKeyValueStorage = libCussm.b;
                    companion.getClass();
                    UpdateSessionInfo.Companion.a(androidKeyValueStorage, str);
                    androidDB.d(str);
                }
            }
            OTALibQueries oTALibQueries = androidDB.a;
            oTALibQueries.a.a(1923130367, "DELETE FROM StatusEntity", null);
            oTALibQueries.b(1923130367, new aa(18));
        }
        FirmwareController.b(firmwareController, this.l, true);
        return Unit.a;
    }
}
