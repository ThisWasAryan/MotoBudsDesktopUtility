package com.motorola.motobuds.audioshare;

import android.content.ComponentName;
import android.content.Intent;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.concurrent.atomic.AtomicBoolean;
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
@DebugMetadata(c = "com.motorola.motobuds.audioshare.AudioShareClient$bind$1", f = "AudioShareClient.kt", l = {}, m = "invokeSuspend", v = 2)
final class AudioShareClient$bind$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ AudioShareClient j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioShareClient$bind$1(AudioShareClient audioShareClient, Continuation continuation) {
        super(2, continuation);
        this.j = audioShareClient;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AudioShareClient$bind$1(this.j, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        AudioShareClient$bind$1 audioShareClient$bind$1 = (AudioShareClient$bind$1) create((CoroutineScope) obj, (Continuation) obj2);
        Unit unit = Unit.a;
        audioShareClient$bind$1.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AudioShareClient audioShareClient = this.j;
        AtomicBoolean atomicBoolean = audioShareClient.e;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        ResultKt.b(obj);
        try {
            Log.d("AudioShareClient", "bindService initiation started");
            Intent intentAddFlags = new Intent().setComponent(new ComponentName("com.bluetooth.aptxmode", "com.motorola.bluetooth.services.MotoBluetoothService")).addFlags(32);
            intentAddFlags.getClass();
            boolean zBindService = audioShareClient.b.bindService(intentAddFlags, audioShareClient.m, 1);
            Log.d("AudioShareClient", "bindService result: " + zBindService);
            if (!zBindService) {
                atomicBoolean.set(false);
            }
        } catch (Exception e) {
            Log.e("AudioShareClient", "Binding failed", e);
            atomicBoolean.set(false);
        }
        return Unit.a;
    }
}
