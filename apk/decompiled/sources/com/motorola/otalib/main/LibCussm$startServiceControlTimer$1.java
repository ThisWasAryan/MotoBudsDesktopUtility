package com.motorola.otalib.main;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.otalib.common.metaData.MetaData;
import com.motorola.otalib.main.checkUpdate.UpdateSessionInfo;
import com.motorola.otalib.platform.AndroidKeyValueStorage;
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
import kotlinx.coroutines.DelayKt;
import kotlinx.serialization.json.Json;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 0, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.otalib.main.LibCussm$startServiceControlTimer$1", f = "LibCussm.kt", l = {613}, m = "invokeSuspend", v = 1)
final class LibCussm$startServiceControlTimer$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ long k;
    public final /* synthetic */ LibCussm l;
    public final /* synthetic */ String m;
    public final /* synthetic */ MetaData n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LibCussm$startServiceControlTimer$1(long j, LibCussm libCussm, String str, MetaData metaData, Continuation continuation) {
        super(2, continuation);
        this.k = j;
        this.l = libCussm;
        this.m = str;
        this.n = metaData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new LibCussm$startServiceControlTimer$1(this.k, this.l, this.m, this.n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((LibCussm$startServiceControlTimer$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        LibCussm libCussm = this.l;
        AndroidKeyValueStorage androidKeyValueStorage = libCussm.b;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        if (i == 0) {
            ResultKt.b(obj);
            this.j = 1;
            if (DelayKt.b(this.k, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.b(obj);
        }
        Json json = LibCussm.q;
        libCussm.w();
        UpdateSessionInfo.INSTANCE.getClass();
        String str = this.m;
        UpdateSessionInfo updateSessionInfoB = UpdateSessionInfo.Companion.b(androidKeyValueStorage, str);
        if (this.n.r()) {
            updateSessionInfoB.s("continue");
            UpdateSessionInfo.Companion.c(androidKeyValueStorage, str, updateSessionInfoB, libCussm.q(str));
            libCussm.u();
        } else {
            libCussm.j(str);
        }
        return Unit.a;
    }
}
