package com.motorola.motobuds;

import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.buds.core.database.BudsDatabaseManager;
import com.motorola.buds.core.database.entities.BudsUsageEntity;
import com.motorola.motobuds.common.Logger;
import defpackage.j;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.MotoBudsConnectivityManager$updateBudsUsage$1", f = "MotoBudsConnectivityManager.kt", l = {678, 688, 692, 700}, m = "invokeSuspend", v = 2)
final class MotoBudsConnectivityManager$updateBudsUsage$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int j;
    public final /* synthetic */ MotoBudsConnectivityManager k;
    public final /* synthetic */ String l;
    public final /* synthetic */ boolean m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MotoBudsConnectivityManager$updateBudsUsage$1(MotoBudsConnectivityManager motoBudsConnectivityManager, String str, boolean z, Continuation continuation) {
        super(2, continuation);
        this.k = motoBudsConnectivityManager;
        this.l = str;
        this.m = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MotoBudsConnectivityManager$updateBudsUsage$1(this.k, this.l, this.m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MotoBudsConnectivityManager$updateBudsUsage$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0104 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.j;
        Unit unit = Unit.a;
        String str = this.l;
        MotoBudsConnectivityManager motoBudsConnectivityManager = this.k;
        if (i == 0) {
            ResultKt.b(obj);
            BudsDatabaseManager budsDatabaseManagerJ = motoBudsConnectivityManager.j();
            this.j = 1;
            obj = budsDatabaseManagerJ.a.a.n(str, this);
            if (obj != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i == 1) {
            ResultKt.b(obj);
        } else {
            if (i != 2 && i != 3 && i != 4) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.b(obj);
        }
        return unit;
        List list = (List) obj;
        if (!this.m) {
            if (!list.isEmpty()) {
                BudsUsageEntity budsUsageEntity = (BudsUsageEntity) CollectionsKt.E(list);
                if (budsUsageEntity.getDisconnectedAt() == 0) {
                    budsUsageEntity.setDisconnectedAt(System.currentTimeMillis());
                    boolean z = Logger.a;
                    Log.i(Logger.Companion.a(), "updateBudsUsage: Disconnect: " + budsUsageEntity);
                    BudsDatabaseManager budsDatabaseManagerJ2 = motoBudsConnectivityManager.j();
                    this.j = 4;
                    Object objH = budsDatabaseManagerJ2.a.h(budsUsageEntity, this);
                    if (objH != coroutineSingletons) {
                        objH = unit;
                    }
                    if (objH == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
            }
            return unit;
        }
        BudsUsageEntity budsUsageEntity2 = new BudsUsageEntity(str, System.currentTimeMillis());
        if (list.isEmpty()) {
            boolean z2 = Logger.a;
            Log.i(Logger.Companion.a(), "updateBudsUsage: Connected: " + budsUsageEntity2 + " isEmpty: true");
            BudsDatabaseManager budsDatabaseManagerJ3 = motoBudsConnectivityManager.j();
            this.j = 3;
            Object objH2 = budsDatabaseManagerJ3.a.h(budsUsageEntity2, this);
            if (objH2 != coroutineSingletons) {
                objH2 = unit;
            }
            if (objH2 == coroutineSingletons) {
                return coroutineSingletons;
            }
            return unit;
        }
        if (((BudsUsageEntity) CollectionsKt.E(list)).getDisconnectedAt() != 0) {
            boolean z3 = Logger.a;
            Log.i(Logger.Companion.a(), "updateBudsUsage: Connected: " + budsUsageEntity2 + " ");
            BudsDatabaseManager budsDatabaseManagerJ4 = motoBudsConnectivityManager.j();
            this.j = 2;
            Object objH3 = budsDatabaseManagerJ4.a.h(budsUsageEntity2, this);
            if (objH3 != coroutineSingletons) {
                objH3 = unit;
            }
            if (objH3 == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
        return unit;
    }
}
