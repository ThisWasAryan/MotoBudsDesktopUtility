package com.motorola.buds.core.database;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.buds.core.database.BudsRepository", f = "BudsRepository.kt", l = {140, 88}, m = "updateCustomEqualizerForMacAddress", v = 2)
final class BudsRepository$updateCustomEqualizerForMacAddress$1 extends ContinuationImpl {
    public String i;
    public String j;
    public Mutex k;
    public int l;
    public /* synthetic */ Object m;
    public final /* synthetic */ BudsRepository n;
    public int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BudsRepository$updateCustomEqualizerForMacAddress$1(BudsRepository budsRepository, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.n = budsRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.o |= Integer.MIN_VALUE;
        return this.n.c(null, null, this);
    }
}
