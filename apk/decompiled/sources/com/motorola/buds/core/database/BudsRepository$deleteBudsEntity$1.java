package com.motorola.buds.core.database;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.buds.core.database.dao.BudsDAO;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.coroutines.sync.Mutex;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.buds.core.database.BudsRepository", f = "BudsRepository.kt", l = {140, 50}, m = "deleteBudsEntity", v = 2)
final class BudsRepository$deleteBudsEntity$1 extends ContinuationImpl {
    public Mutex i;
    public int j;
    public /* synthetic */ Object k;
    public final /* synthetic */ BudsRepository l;
    public int m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BudsRepository$deleteBudsEntity$1(BudsRepository budsRepository, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.l = budsRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Mutex mutex;
        int i;
        Throwable th;
        Mutex mutex2;
        this.k = obj;
        int i2 = this.m | Integer.MIN_VALUE;
        this.m = i2;
        int i3 = i2 & Integer.MIN_VALUE;
        BudsRepository budsRepository = this.l;
        if (i3 != 0) {
            this.m = i2 - Integer.MIN_VALUE;
        } else {
            this = new BudsRepository$deleteBudsEntity$1(budsRepository, this);
        }
        Object obj2 = this.k;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i4 = this.m;
        try {
            if (i4 == 0) {
                ResultKt.b(obj2);
                mutex = budsRepository.b;
                this.i = mutex;
                i = 0;
                this.j = 0;
                this.m = 1;
                if (mutex.a(this) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i4 != 1) {
                if (i4 != 2) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mutex2 = this.i;
                try {
                    ResultKt.b(obj2);
                    mutex2.d(null);
                    return Unit.a;
                } catch (Throwable th2) {
                    th = th2;
                    mutex2.d(null);
                    throw th;
                }
            }
            i = this.j;
            Mutex mutex3 = this.i;
            ResultKt.b(obj2);
            mutex = mutex3;
            BudsDAO budsDAO = budsRepository.a;
            this.i = mutex;
            this.j = i;
            this.m = 2;
            if (budsDAO.c(null, this) != coroutineSingletons) {
                mutex2 = mutex;
                mutex2.d(null);
                return Unit.a;
            }
            return coroutineSingletons;
        } catch (Throwable th3) {
            Mutex mutex4 = mutex;
            th = th3;
            mutex2 = mutex4;
            mutex2.d(null);
            throw th;
        }
    }
}
