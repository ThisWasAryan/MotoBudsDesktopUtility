package com.motorola.budslib.kmp.bluetooth.gatt;

import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.datastore.preferences.protobuf.DescriptorProtos;
import com.motorola.budslib.kmp.handshake.MippHandshakeHandler;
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
@DebugMetadata(c = "com.motorola.budslib.kmp.bluetooth.gatt.HandshakeManager$startHandshakeIfNeeded$1", f = "HandshakeManager.kt", l = {DescriptorProtos.FileOptions.PHP_METADATA_NAMESPACE_FIELD_NUMBER}, m = "invokeSuspend", v = 2)
final class HandshakeManager$startHandshakeIfNeeded$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ HandshakeManager k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandshakeManager$startHandshakeIfNeeded$1(HandshakeManager handshakeManager, Continuation continuation) {
        super(2, continuation);
        this.k = handshakeManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new HandshakeManager$startHandshakeIfNeeded$1(this.k, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((HandshakeManager$startHandshakeIfNeeded$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0032  */
    /* JADX WARN: Code duplicated, block: B:18:0x0042  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean zBooleanValue;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        HandshakeManager handshakeManager = this.k;
        if (i == 0) {
            ResultKt.b(obj);
            MippHandshakeHandler mippHandshakeHandler = handshakeManager.d;
            if (mippHandshakeHandler != null) {
                this.j = 1;
                obj = mippHandshakeHandler.a(this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                zBooleanValue = false;
            }
            if (zBooleanValue) {
                handshakeManager.getClass();
                Log.i("AndroidBudsGattTransport", "HandshakeManager: MIPP Handshake SUCCESS");
                handshakeManager.b.i(Boolean.TRUE);
            } else {
                handshakeManager.getClass();
                Log.e("AndroidBudsGattTransport", "HandshakeManager: MIPP Handshake FAILED", null);
                handshakeManager.b.i(Boolean.FALSE);
            }
            return Unit.a;
        }
        if (i != 1) {
            j.m("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.b(obj);
        zBooleanValue = ((Boolean) obj).booleanValue();
        if (zBooleanValue) {
            handshakeManager.getClass();
            Log.i("AndroidBudsGattTransport", "HandshakeManager: MIPP Handshake SUCCESS");
            handshakeManager.b.i(Boolean.TRUE);
        } else {
            handshakeManager.getClass();
            Log.e("AndroidBudsGattTransport", "HandshakeManager: MIPP Handshake FAILED", null);
            handshakeManager.b.i(Boolean.FALSE);
        }
        return Unit.a;
    }
}
