package com.motorola.budslib.kmp.handshake;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.budslib.kmp.handshake.MippHandshakeHandler", f = "MippHandshakeHandler.kt", l = {62, 112, 147, 217}, m = "performHandshake", v = 2)
final class MippHandshakeHandler$performHandshake$1 extends ContinuationImpl {
    public byte[] i;
    public byte[] j;
    public byte[] k;
    public /* synthetic */ Object l;
    public final /* synthetic */ MippHandshakeHandler m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MippHandshakeHandler$performHandshake$1(MippHandshakeHandler mippHandshakeHandler, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.m = mippHandshakeHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.l = obj;
        this.n |= Integer.MIN_VALUE;
        return this.m.a(this);
    }
}
