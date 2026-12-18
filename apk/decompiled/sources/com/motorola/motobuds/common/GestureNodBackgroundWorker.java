package com.motorola.motobuds.common;

import android.content.Context;
import android.os.RemoteException;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.hilt.work.HiltWorker;
import androidx.work.CoroutineWorker;
import androidx.work.Data;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import com.motorola.buds.core.database.BudsDatabaseManager;
import com.motorola.buds.core.database.entities.BudsEntity;
import com.motorola.budslib.kmp.sdk.constant.ToggleUnit;
import com.motorola.motobuds.DeviceClientImpl;
import com.motorola.motobuds.clients.BudsStateListenerClient;
import dagger.assisted.Assisted;
import dagger.assisted.AssistedInject;
import defpackage.e3;
import defpackage.j;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScopeKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@HiltWorker
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\fB-\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\r"}, d2 = {"Lcom/motorola/motobuds/common/GestureNodBackgroundWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "workerParams", "Lcom/motorola/motobuds/DeviceClientImpl;", "mDeviceClientImpl", "Lcom/motorola/buds/core/database/BudsDatabaseManager;", "mBudsDatabaseManager", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lcom/motorola/motobuds/DeviceClientImpl;Lcom/motorola/buds/core/database/BudsDatabaseManager;)V", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class GestureNodBackgroundWorker extends CoroutineWorker {
    public static final String i;
    public final DeviceClientImpl g;
    public final BudsDatabaseManager h;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0004¨\u0006\u0007"}, d2 = {"Lcom/motorola/motobuds/common/GestureNodBackgroundWorker$Companion;", "", "", "TAG", "Ljava/lang/String;", "TAG_DEVICE_NAME", "TAG_NEED_CONNECT", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    static {
        boolean z = Logger.a;
        i = Logger.Companion.a();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @AssistedInject
    public GestureNodBackgroundWorker(@Assisted @NotNull Context context, @Assisted @NotNull WorkerParameters workerParameters, @NotNull DeviceClientImpl deviceClientImpl, @NotNull BudsDatabaseManager budsDatabaseManager) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        deviceClientImpl.getClass();
        budsDatabaseManager.getClass();
        this.g = deviceClientImpl;
        this.h = budsDatabaseManager;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00b3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00ce, code lost:
    
        if (r10.e(r11, 5, r12, r0) == r1) goto L41;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object c(com.motorola.motobuds.common.GestureNodBackgroundWorker r10, java.lang.String r11, kotlin.coroutines.jvm.internal.ContinuationImpl r12) {
        /*
            Method dump skipped, instruction units count: 232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.motorola.motobuds.common.GestureNodBackgroundWorker.c(com.motorola.motobuds.common.GestureNodBackgroundWorker, java.lang.String, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    @Override // androidx.work.CoroutineWorker
    public final Object b(Continuation continuation) {
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(1, IntrinsicsKt.b(continuation));
        cancellableContinuationImpl.r();
        WorkerParameters workerParameters = this.b;
        Object obj = workerParameters.b.a.get("package com.motorola.motobuds.DEVICE_ADDRESS");
        final String str = obj instanceof String ? (String) obj : null;
        Data data = workerParameters.b;
        data.getClass();
        Object obj2 = Boolean.FALSE;
        Object obj3 = data.a.get("package com.motorola.motobuds.NEED_CONNECT");
        if (obj3 instanceof Boolean) {
            obj2 = obj3;
        }
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        if (str == null) {
            cancellableContinuationImpl.resumeWith(new ListenableWorker.Result.Failure());
        } else if (zBooleanValue) {
            final GestureNodBackgroundWorker$doWork$2$listener$1 gestureNodBackgroundWorker$doWork$2$listener$1 = new GestureNodBackgroundWorker$doWork$2$listener$1(this, cancellableContinuationImpl, str);
            BudsStateListenerClient budsStateListenerClient = BudsStateListenerClient.a;
            BudsStateListenerClient.a(str, gestureNodBackgroundWorker$doWork$2$listener$1);
            cancellableContinuationImpl.t(new Function1<Throwable, Unit>() { // from class: com.motorola.motobuds.common.GestureNodBackgroundWorker$doWork$2$1
                @Override // kotlin.jvm.functions.Function1
                public final Object i(Object obj4) {
                    BudsStateListenerClient budsStateListenerClient2 = BudsStateListenerClient.a;
                    BudsStateListenerClient.c(str, gestureNodBackgroundWorker$doWork$2$listener$1);
                    return Unit.a;
                }
            });
        } else {
            BuildersKt.c(CoroutineScopeKt.a(this.f), null, null, new GestureNodBackgroundWorker$doWork$2$2(cancellableContinuationImpl, this, str, null), 3);
        }
        Object objQ = cancellableContinuationImpl.q();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        return objQ;
    }

    public final void d(String str, Integer num, Integer num2, Integer num3) {
        String str2 = i;
        Log.d(str2, "updateGestureToggleState, Bud: " + num + " Index: " + num2 + " Gesture: " + num3);
        try {
            this.g.H(str, new ToggleUnit(num.intValue(), num2.intValue(), num3.intValue()));
        } catch (RemoteException e) {
            Log.e(str2, e.toString(), e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object e(String str, int i2, int i3, ContinuationImpl continuationImpl) {
        GestureNodBackgroundWorker$updateLocalToggleSettingOnOff$1 gestureNodBackgroundWorker$updateLocalToggleSettingOnOff$1;
        String str2;
        int i4;
        if (continuationImpl instanceof GestureNodBackgroundWorker$updateLocalToggleSettingOnOff$1) {
            gestureNodBackgroundWorker$updateLocalToggleSettingOnOff$1 = (GestureNodBackgroundWorker$updateLocalToggleSettingOnOff$1) continuationImpl;
            int i5 = gestureNodBackgroundWorker$updateLocalToggleSettingOnOff$1.n;
            if ((i5 & Integer.MIN_VALUE) != 0) {
                gestureNodBackgroundWorker$updateLocalToggleSettingOnOff$1.n = i5 - Integer.MIN_VALUE;
            } else {
                gestureNodBackgroundWorker$updateLocalToggleSettingOnOff$1 = new GestureNodBackgroundWorker$updateLocalToggleSettingOnOff$1(this, continuationImpl);
            }
        } else {
            gestureNodBackgroundWorker$updateLocalToggleSettingOnOff$1 = new GestureNodBackgroundWorker$updateLocalToggleSettingOnOff$1(this, continuationImpl);
        }
        Object objA = gestureNodBackgroundWorker$updateLocalToggleSettingOnOff$1.l;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i6 = gestureNodBackgroundWorker$updateLocalToggleSettingOnOff$1.n;
        BudsDatabaseManager budsDatabaseManager = this.h;
        if (i6 == 0) {
            ResultKt.b(objA);
            e3.s(i2, i3, "updateLocalToggleSettingOnOff gestureIndex ", " actionIndex ", i);
            gestureNodBackgroundWorker$updateLocalToggleSettingOnOff$1.i = str;
            gestureNodBackgroundWorker$updateLocalToggleSettingOnOff$1.j = i2;
            gestureNodBackgroundWorker$updateLocalToggleSettingOnOff$1.k = i3;
            gestureNodBackgroundWorker$updateLocalToggleSettingOnOff$1.n = 1;
            objA = budsDatabaseManager.a(str, gestureNodBackgroundWorker$updateLocalToggleSettingOnOff$1);
            if (objA != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i6 == 1) {
            i3 = gestureNodBackgroundWorker$updateLocalToggleSettingOnOff$1.k;
            i2 = gestureNodBackgroundWorker$updateLocalToggleSettingOnOff$1.j;
            str = gestureNodBackgroundWorker$updateLocalToggleSettingOnOff$1.i;
            ResultKt.b(objA);
        } else {
            if (i6 != 2) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i4 = gestureNodBackgroundWorker$updateLocalToggleSettingOnOff$1.k;
            i2 = gestureNodBackgroundWorker$updateLocalToggleSettingOnOff$1.j;
            str2 = gestureNodBackgroundWorker$updateLocalToggleSettingOnOff$1.i;
            ResultKt.b(objA);
        }
        String str3 = str2;
        i3 = i4;
        str = str3;
        d(str, new Integer(0), new Integer(i2), new Integer(i3));
        d(str, new Integer(1), new Integer(i2), new Integer(i3));
        return Unit.a;
        BudsEntity budsEntity = (BudsEntity) objA;
        if (i3 == 0) {
            int iIntValue = new Integer(this.g.A(str).b[i2]).intValue();
            if (budsEntity != null) {
                if (i2 == 4) {
                    budsEntity.setUpAndDown(iIntValue);
                } else if (i2 == 5) {
                    budsEntity.setSideToSide(iIntValue);
                }
            }
        } else if (budsEntity != null) {
            if (i2 == 4) {
                budsEntity.setUpAndDown(i3);
            } else if (i2 == 5) {
                budsEntity.setSideToSide(i3);
            }
        }
        if (budsEntity != null) {
            gestureNodBackgroundWorker$updateLocalToggleSettingOnOff$1.i = str;
            gestureNodBackgroundWorker$updateLocalToggleSettingOnOff$1.j = i2;
            gestureNodBackgroundWorker$updateLocalToggleSettingOnOff$1.k = i3;
            gestureNodBackgroundWorker$updateLocalToggleSettingOnOff$1.n = 2;
            if (budsDatabaseManager.f(budsEntity, gestureNodBackgroundWorker$updateLocalToggleSettingOnOff$1) != coroutineSingletons) {
                int i7 = i3;
                str2 = str;
                i4 = i7;
                String str4 = str2;
                i3 = i4;
                str = str4;
            }
            return coroutineSingletons;
        }
        d(str, new Integer(0), new Integer(i2), new Integer(i3));
        d(str, new Integer(1), new Integer(i2), new Integer(i3));
        return Unit.a;
    }
}
