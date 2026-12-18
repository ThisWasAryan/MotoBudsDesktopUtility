package com.motorola.otalib.main;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.serialization.json.Json;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.otalib.main.LibCussm", f = "LibCussm.kt", l = {313}, m = "flushUpgradeStatusQueue", v = 1)
final class LibCussm$flushUpgradeStatusQueue$1 extends ContinuationImpl {
    public int i;
    public /* synthetic */ Object j;
    public final /* synthetic */ LibCussm k;
    public int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LibCussm$flushUpgradeStatusQueue$1(LibCussm libCussm, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.k = libCussm;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.j = obj;
        this.l |= Integer.MIN_VALUE;
        Json json = LibCussm.q;
        return this.k.n(this);
    }
}
