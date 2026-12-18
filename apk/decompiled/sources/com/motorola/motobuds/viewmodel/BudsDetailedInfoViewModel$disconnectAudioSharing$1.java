package com.motorola.motobuds.viewmodel;

import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.budslib.kmp.sdk.constant.configs.AudioSharingConfig;
import com.motorola.motobuds.DeviceClientImpl;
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
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel$disconnectAudioSharing$1", f = "BudsDetailedInfoViewModel.kt", l = {}, m = "invokeSuspend", v = 2)
final class BudsDetailedInfoViewModel$disconnectAudioSharing$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ BudsDetailedInfoViewModel j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BudsDetailedInfoViewModel$disconnectAudioSharing$1(BudsDetailedInfoViewModel budsDetailedInfoViewModel, Continuation continuation) {
        super(2, continuation);
        this.j = budsDetailedInfoViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BudsDetailedInfoViewModel$disconnectAudioSharing$1(this.j, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        BudsDetailedInfoViewModel$disconnectAudioSharing$1 budsDetailedInfoViewModel$disconnectAudioSharing$1 = (BudsDetailedInfoViewModel$disconnectAudioSharing$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.a;
        budsDetailedInfoViewModel$disconnectAudioSharing$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        BudsDetailedInfoViewModel budsDetailedInfoViewModel = this.j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        ResultKt.b(obj);
        try {
            DeviceClientImpl deviceClientImplE = budsDetailedInfoViewModel.E();
            String address = budsDetailedInfoViewModel.B().getAddress();
            address.getClass();
            AudioSharingConfig audioSharingConfigF = deviceClientImplE.f(address);
            if (audioSharingConfigF != null && audioSharingConfigF.b == 1) {
                Log.d(BudsDetailedInfoViewModel.D1, "Triggering audio share disconnect for supported bud: " + budsDetailedInfoViewModel.B().getAddress());
                DeviceClientImpl deviceClientImplE2 = budsDetailedInfoViewModel.E();
                String address2 = budsDetailedInfoViewModel.B().getAddress();
                address2.getClass();
                deviceClientImplE2.b(address2, audioSharingConfigF);
            }
        } catch (Exception e) {
            Log.e(BudsDetailedInfoViewModel.D1, "Exception occurred while trying to disconnect audio sharing", e);
        }
        return Unit.a;
    }
}
