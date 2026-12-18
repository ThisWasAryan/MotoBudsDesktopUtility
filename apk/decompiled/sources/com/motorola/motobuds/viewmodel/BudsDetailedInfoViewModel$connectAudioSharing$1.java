package com.motorola.motobuds.viewmodel;

import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.budslib.kmp.sdk.constant.configs.AudioSharingConfig;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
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
@DebugMetadata(c = "com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel$connectAudioSharing$1", f = "BudsDetailedInfoViewModel.kt", l = {}, m = "invokeSuspend", v = 2)
final class BudsDetailedInfoViewModel$connectAudioSharing$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ BudsDetailedInfoViewModel j;
    public final /* synthetic */ Integer k;
    public final /* synthetic */ String l;
    public final /* synthetic */ byte[] m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BudsDetailedInfoViewModel$connectAudioSharing$1(BudsDetailedInfoViewModel budsDetailedInfoViewModel, Integer num, String str, byte[] bArr, Continuation continuation) {
        super(2, continuation);
        this.j = budsDetailedInfoViewModel;
        this.k = num;
        this.l = str;
        this.m = bArr;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BudsDetailedInfoViewModel$connectAudioSharing$1(this.j, this.k, this.l, this.m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        BudsDetailedInfoViewModel$connectAudioSharing$1 budsDetailedInfoViewModel$connectAudioSharing$1 = (BudsDetailedInfoViewModel$connectAudioSharing$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.a;
        budsDetailedInfoViewModel$connectAudioSharing$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AudioSharingConfig audioSharingConfigF;
        BudsDetailedInfoViewModel budsDetailedInfoViewModel = this.j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        ResultKt.b(obj);
        try {
            Enumeration enumerationKeys = budsDetailedInfoViewModel.E().f.keys();
            enumerationKeys.getClass();
            ArrayList list = Collections.list(enumerationKeys);
            list.getClass();
            int size = list.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj2 = list.get(i2);
                i2++;
                String str = (String) obj2;
                if (budsDetailedInfoViewModel.E().n(str) == 2 && (audioSharingConfigF = budsDetailedInfoViewModel.E().f(str)) != null && audioSharingConfigF.b == 1) {
                    Log.d(BudsDetailedInfoViewModel.D1, "Triggering audio share connect for supported bud: " + str);
                    audioSharingConfigF.d = this.k.intValue();
                    String str2 = this.l;
                    if (str2 != null) {
                        audioSharingConfigF.e = str2;
                    }
                    byte[] bArr = this.m;
                    if (bArr != null) {
                        audioSharingConfigF.f = bArr;
                    }
                    budsDetailedInfoViewModel.E().a(str, audioSharingConfigF);
                    i++;
                }
            }
            if (i == 0) {
                Log.d(BudsDetailedInfoViewModel.D1, "No connected buds support Audio Sharing or are available to connect.");
            }
        } catch (Exception e) {
            Log.e(BudsDetailedInfoViewModel.D1, "Exception occurred while trying to connect audio sharing", e);
        }
        return Unit.a;
    }
}
