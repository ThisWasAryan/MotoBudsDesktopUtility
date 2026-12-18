package com.motorola.motobuds.ui.activity;

import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.ui.activity.HomeActivity", f = "HomeActivity.kt", l = {360}, m = "fetchVersion-0E7RQCE", v = 2)
final class HomeActivity$fetchVersion$1 extends ContinuationImpl {
    public /* synthetic */ Object i;
    public final /* synthetic */ HomeActivity j;
    public int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeActivity$fetchVersion$1(HomeActivity homeActivity, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.j = homeActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        this.i = obj;
        this.k |= Integer.MIN_VALUE;
        Object objM = this.j.M(null, null, this);
        return objM == CoroutineSingletons.f ? objM : new Result(objM);
    }
}
