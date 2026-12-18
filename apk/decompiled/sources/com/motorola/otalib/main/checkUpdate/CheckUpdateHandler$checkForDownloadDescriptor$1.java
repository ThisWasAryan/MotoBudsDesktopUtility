package com.motorola.otalib.main.checkUpdate;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.coroutines.sync.MutexImpl;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.otalib.main.checkUpdate.CheckUpdateHandler", f = "CheckUpdateHandler.kt", l = {683, 426, 697, 697}, m = "checkForDownloadDescriptor", v = 1)
final class CheckUpdateHandler$checkForDownloadDescriptor$1 extends ContinuationImpl {
    public String i;
    public Object j;
    public Object k;
    public MutexImpl l;
    public /* synthetic */ Object m;
    public final /* synthetic */ CheckUpdateHandler n;
    public int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CheckUpdateHandler$checkForDownloadDescriptor$1(CheckUpdateHandler checkUpdateHandler, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.n = checkUpdateHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.o |= Integer.MIN_VALUE;
        return this.n.a(null, null, this);
    }
}
