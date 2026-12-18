package com.motorola.otalib.main;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.otalib.common.Environment.ApplicationEnv;
import com.motorola.otalib.main.checkUpdate.CheckRequestObj;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Ref;
import kotlinx.serialization.json.Json;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.otalib.main.LibCussm", f = "LibCussm.kt", l = {409}, m = "sendUpgradeStatusIfPending", v = 1)
final class LibCussm$sendUpgradeStatusIfPending$1 extends ContinuationImpl {
    public ApplicationEnv.Database.Status i;
    public Ref.ObjectRef j;
    public CheckRequestObj k;
    public /* synthetic */ Object l;
    public final /* synthetic */ LibCussm m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LibCussm$sendUpgradeStatusIfPending$1(LibCussm libCussm, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.m = libCussm;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.l = obj;
        this.n |= Integer.MIN_VALUE;
        Json json = LibCussm.q;
        return this.m.v(this);
    }
}
