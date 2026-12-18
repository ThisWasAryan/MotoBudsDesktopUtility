package com.motorola.motobuds.audioshare;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.audioshare.AudioShareRepository", f = "AudioShareRepository.kt", l = {24, 25}, m = "saveDevices", v = 2)
final class AudioShareRepository$saveDevices$1 extends ContinuationImpl {
    public /* synthetic */ Object i;
    public final /* synthetic */ AudioShareRepository j;
    public int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AudioShareRepository$saveDevices$1(AudioShareRepository audioShareRepository, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.j = audioShareRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.i = obj;
        this.k |= Integer.MIN_VALUE;
        return this.j.a(null, this);
    }
}
