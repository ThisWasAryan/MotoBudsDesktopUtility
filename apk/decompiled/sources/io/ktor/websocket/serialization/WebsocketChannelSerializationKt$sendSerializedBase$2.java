package io.ktor.websocket.serialization;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "io.ktor.websocket.serialization.WebsocketChannelSerializationKt", f = "WebsocketChannelSerialization.kt", l = {57, 62}, m = "sendSerializedBase", v = 1)
final class WebsocketChannelSerializationKt$sendSerializedBase$2 extends ContinuationImpl {
    public /* synthetic */ Object i;
    public int j;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.i = obj;
        int i = (this.j | Integer.MIN_VALUE) - Integer.MIN_VALUE;
        this.j = i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        if (i == 0) {
            ResultKt.b(obj);
            this.j = 1;
            throw null;
        }
        if (i == 1) {
            ResultKt.b(obj);
            throw null;
        }
        if (i == 2) {
            ResultKt.b(obj);
            return Unit.a;
        }
        j.m("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
