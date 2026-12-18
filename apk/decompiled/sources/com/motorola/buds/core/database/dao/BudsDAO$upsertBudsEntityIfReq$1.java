package com.motorola.buds.core.database.dao;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.buds.core.database.entities.FirmwareEntity;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.buds.core.database.dao.BudsDAO", f = "BudsDAO.kt", l = {126, 129}, m = "upsertBudsEntityIfReq", v = 2)
final class BudsDAO$upsertBudsEntityIfReq$1 extends ContinuationImpl {
    public FirmwareEntity i;
    public /* synthetic */ Object j;
    public final /* synthetic */ BudsDAO k;
    public int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BudsDAO$upsertBudsEntityIfReq$1(BudsDAO budsDAO, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.k = budsDAO;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.j = obj;
        this.l |= Integer.MIN_VALUE;
        return this.k.x(null, this);
    }
}
