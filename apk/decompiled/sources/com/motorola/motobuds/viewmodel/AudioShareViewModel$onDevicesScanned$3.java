package com.motorola.motobuds.viewmodel;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.buds.core.database.entities.AudioShareScannedDeviceEntity;
import com.motorola.motobuds.audioshare.AudioShareBudBeacon;
import com.motorola.motobuds.audioshare.AudioShareRepository;
import com.motorola.motobuds.data.BTDeviceDetails;
import defpackage.j;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.viewmodel.AudioShareViewModel$onDevicesScanned$3", f = "AudioShareViewModel.kt", l = {320}, m = "invokeSuspend", v = 2)
@SourceDebugExtension
final class AudioShareViewModel$onDevicesScanned$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ ArrayList k;
    public final /* synthetic */ AudioShareViewModel l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioShareViewModel$onDevicesScanned$3(ArrayList arrayList, AudioShareViewModel audioShareViewModel, Continuation continuation) {
        super(2, continuation);
        this.k = arrayList;
        this.l = audioShareViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AudioShareViewModel$onDevicesScanned$3(this.k, this.l, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((AudioShareViewModel$onDevicesScanned$3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        if (i == 0) {
            ResultKt.b(obj);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = this.k;
            int size = arrayList2.size();
            int i2 = 0;
            int i3 = 0;
            while (i3 < size) {
                Object obj2 = arrayList2.get(i3);
                i3++;
                Byte b = ((AudioShareBudBeacon) obj2).g;
                if (b != null && b.byteValue() == -14) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList3 = new ArrayList(CollectionsKt.o(arrayList, 10));
            int size2 = arrayList.size();
            while (i2 < size2) {
                Object obj3 = arrayList.get(i2);
                i2++;
                BTDeviceDetails bTDeviceDetails = ((AudioShareBudBeacon) obj3).f;
                arrayList3.add(new AudioShareScannedDeviceEntity(bTDeviceDetails.h, bTDeviceDetails.g, bTDeviceDetails.i, bTDeviceDetails.j, System.currentTimeMillis(), null, false, null, null, null));
            }
            if (!arrayList3.isEmpty()) {
                AudioShareRepository audioShareRepository = this.l.i;
                this.j = 1;
                if (audioShareRepository.a(arrayList3, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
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
