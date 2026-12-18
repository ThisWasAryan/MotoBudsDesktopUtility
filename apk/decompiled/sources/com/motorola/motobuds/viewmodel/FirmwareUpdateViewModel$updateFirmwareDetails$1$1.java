package com.motorola.motobuds.viewmodel;

import android.content.Context;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.lifecycle.MutableLiveData;
import com.motorola.buds.core.database.BudsDatabaseManager;
import com.motorola.buds.core.database.entities.FirmwareEntity;
import com.motorola.buds.core.firmware.FirmwareDevice;
import com.motorola.buds.core.firmware.FirmwareUpgradeData;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.viewmodel.FirmwareUpdateViewModel$updateFirmwareDetails$1$1", f = "FirmwareUpdateViewModel.kt", l = {279}, m = "invokeSuspend", v = 2)
@SourceDebugExtension
final class FirmwareUpdateViewModel$updateFirmwareDetails$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ FirmwareUpdateViewModel k;
    public final /* synthetic */ FirmwareDevice l;
    public final /* synthetic */ Context m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FirmwareUpdateViewModel$updateFirmwareDetails$1$1(FirmwareUpdateViewModel firmwareUpdateViewModel, FirmwareDevice firmwareDevice, Context context, Continuation continuation) {
        super(2, continuation);
        this.k = firmwareUpdateViewModel;
        this.l = firmwareDevice;
        this.m = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FirmwareUpdateViewModel$updateFirmwareDetails$1$1(this.k, this.l, this.m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((FirmwareUpdateViewModel$updateFirmwareDetails$1$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String currentVersionCode;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        FirmwareUpdateViewModel firmwareUpdateViewModel = this.k;
        if (i == 0) {
            ResultKt.b(obj);
            BudsDatabaseManager budsDatabaseManager = firmwareUpdateViewModel.h;
            if (budsDatabaseManager == null) {
                Intrinsics.f("mBudsDatabaseManager");
                throw null;
            }
            String str = this.l.a.a;
            this.j = 1;
            obj = budsDatabaseManager.b(str, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.b(obj);
        }
        FirmwareEntity firmwareEntity = (FirmwareEntity) obj;
        if (firmwareEntity != null) {
            FirmwareUpgradeData firmwareUpgradeData = firmwareUpdateViewModel.k;
            if (firmwareUpgradeData == null || (currentVersionCode = firmwareUpgradeData.a) == null) {
                String newVersionCode = firmwareEntity.getNewVersionCode();
                String str2 = newVersionCode.length() > 0 ? newVersionCode : null;
                currentVersionCode = str2 == null ? firmwareEntity.getCurrentVersionCode() : str2;
            }
            firmwareUpdateViewModel.i.i(currentVersionCode);
            long lastUpdated = firmwareEntity.getLastUpdated();
            MutableLiveData mutableLiveData = firmwareUpdateViewModel.j;
            if (lastUpdated == 0) {
                mutableLiveData.i("");
            } else {
                Context context = this.m;
                context.getClass();
                mutableLiveData.i(FirmwareUpdateViewModel.o(firmwareUpdateViewModel, context, firmwareEntity.getLastUpdated()));
            }
        }
        return Unit.a;
    }
}
