package com.motorola.buds.core.database;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.buds.core.database.entities.EqualizerCustomSettings;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.JobImpl;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.scheduling.DefaultScheduler;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/buds/core/database/BudsDatabaseManager;", "", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class BudsDatabaseManager {
    public final BudsRepository a;
    public final ContextScope b;

    public BudsDatabaseManager(BudsRepository budsRepository) {
        this.a = budsRepository;
        DefaultScheduler defaultScheduler = Dispatchers.a;
        JobImpl jobImplA = JobKt.a();
        defaultScheduler.getClass();
        this.b = CoroutineScopeKt.a(CoroutineContext.Element.DefaultImpls.c(defaultScheduler, jobImplA));
    }

    public final Object a(String str, Continuation continuation) {
        return this.a.a.l(str, continuation);
    }

    public final Object b(String str, ContinuationImpl continuationImpl) {
        return this.a.a.o(str, continuationImpl);
    }

    public final Object c(String str, ContinuationImpl continuationImpl) {
        return this.a.a.q(str, continuationImpl);
    }

    public final void d(String str, EqualizerCustomSettings equalizerCustomSettings) {
        BuildersKt.c(this.b, null, null, new BudsDatabaseManager$updateCustomEqualizerForMacAddress$1(equalizerCustomSettings, this, str, null), 3);
    }

    public final void e(String str, String str2) {
        str2.getClass();
        BuildersKt.c(this.b, null, null, new BudsDatabaseManager$updatePresetForMacAddress$1(this, str, str2, null), 3);
    }

    public final Object f(Object obj, Continuation continuation) {
        Object objG = this.a.g(obj, continuation);
        return objG == CoroutineSingletons.f ? objG : Unit.a;
    }
}
