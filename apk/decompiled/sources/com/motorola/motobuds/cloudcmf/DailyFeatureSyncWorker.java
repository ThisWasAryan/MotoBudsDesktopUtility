package com.motorola.motobuds.cloudcmf;

import android.content.Context;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.hilt.work.HiltWorker;
import androidx.work.Constraints;
import androidx.work.CoroutineWorker;
import androidx.work.ExistingWorkPolicy;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkManagerImpl;
import com.motorola.motobuds.features.BudsFeatureManager;
import com.motorola.motobuds.features.DeviceVariation;
import dagger.assisted.Assisted;
import dagger.assisted.AssistedInject;
import defpackage.j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptySet;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.CharsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.scheduling.DefaultIoScheduler;
import kotlinx.coroutines.scheduling.DefaultScheduler;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@HiltWorker
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001:\u0001\nB%\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"Lcom/motorola/motobuds/cloudcmf/DailyFeatureSyncWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "workerParams", "Lcom/motorola/motobuds/features/BudsFeatureManager;", "budsFeatureManager", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lcom/motorola/motobuds/features/BudsFeatureManager;)V", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class DailyFeatureSyncWorker extends CoroutineWorker {
    public final Context g;
    public final BudsFeatureManager h;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/motorola/motobuds/cloudcmf/DailyFeatureSyncWorker$Companion;", "", "", "TAG", "Ljava/lang/String;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public static final class Companion {
        public static void a(Context context) {
            Log.d("DailySync", "triggerImmediateSync: triggering on-demand cloud config sync");
            Constraints.Builder builder = new Constraints.Builder();
            builder.b();
            Constraints constraintsA = builder.a();
            OneTimeWorkRequest.Builder builder2 = new OneTimeWorkRequest.Builder(DailyFeatureSyncWorker.class);
            builder2.c.constraints = constraintsA;
            OneTimeWorkRequest oneTimeWorkRequest = (OneTimeWorkRequest) builder2.a();
            WorkManagerImpl workManagerImplC = WorkManagerImpl.c(context);
            workManagerImplC.getClass();
            workManagerImplC.a("ImmediateFeatureSync", ExistingWorkPolicy.g, oneTimeWorkRequest);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @AssistedInject
    public DailyFeatureSyncWorker(@Assisted @NotNull Context context, @Assisted @NotNull WorkerParameters workerParameters, @NotNull BudsFeatureManager budsFeatureManager) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        budsFeatureManager.getClass();
        this.g = context;
        this.h = budsFeatureManager;
    }

    public static final ArrayList c(DailyFeatureSyncWorker dailyFeatureSyncWorker, ArrayList arrayList, List list) {
        Set setO0;
        if (arrayList != null) {
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i = 0;
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                CollectionsKt.i(arrayList2, ((DeviceVariation) obj).getUuids());
            }
            ArrayList arrayList3 = new ArrayList(CollectionsKt.o(arrayList2, 10));
            int size2 = arrayList2.size();
            while (i < size2) {
                Object obj2 = arrayList2.get(i);
                i++;
                String lowerCase = ((String) obj2).toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                arrayList3.add(lowerCase);
            }
            setO0 = CollectionsKt.o0(arrayList3);
        } else {
            setO0 = EmptySet.f;
        }
        ArrayList arrayList4 = new ArrayList();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                DeviceVariation deviceVariation = (DeviceVariation) it.next();
                for (String str : deviceVariation.getUuids()) {
                    String lowerCase2 = str.toLowerCase(Locale.ROOT);
                    lowerCase2.getClass();
                    if (!setO0.contains(lowerCase2)) {
                        Log.d("DailySync", "Identified NEW UUID: " + str + " for Model ID: " + deviceVariation.getModelId());
                        try {
                            String strSubstring = str.substring(6, 8);
                            CharsKt.b(16);
                            arrayList4.add(new AssetInfo(deviceVariation.getModelId(), Integer.parseInt(strSubstring, 16), deviceVariation.getInternalName()));
                        } catch (IndexOutOfBoundsException e) {
                            Log.e("DailySync", "UUID too short to extract color ID: ".concat(str), e);
                        } catch (NumberFormatException e2) {
                            Log.e("DailySync", "Invalid hex color ID in UUID: ".concat(str), e2);
                        }
                    }
                }
            }
        }
        return arrayList4;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.work.CoroutineWorker
    public final Object b(Continuation continuation) throws Throwable {
        DailyFeatureSyncWorker$doWork$1 dailyFeatureSyncWorker$doWork$1;
        if (continuation instanceof DailyFeatureSyncWorker$doWork$1) {
            dailyFeatureSyncWorker$doWork$1 = (DailyFeatureSyncWorker$doWork$1) continuation;
            int i = dailyFeatureSyncWorker$doWork$1.k;
            if ((i & Integer.MIN_VALUE) != 0) {
                dailyFeatureSyncWorker$doWork$1.k = i - Integer.MIN_VALUE;
            } else {
                dailyFeatureSyncWorker$doWork$1 = new DailyFeatureSyncWorker$doWork$1(this, (ContinuationImpl) continuation);
            }
        } else {
            dailyFeatureSyncWorker$doWork$1 = new DailyFeatureSyncWorker$doWork$1(this, (ContinuationImpl) continuation);
        }
        Object objF = dailyFeatureSyncWorker$doWork$1.i;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = dailyFeatureSyncWorker$doWork$1.k;
        if (i2 == 0) {
            ResultKt.b(objF);
            DefaultScheduler defaultScheduler = Dispatchers.a;
            DefaultIoScheduler defaultIoScheduler = DefaultIoScheduler.h;
            DailyFeatureSyncWorker$doWork$2 dailyFeatureSyncWorker$doWork$2 = new DailyFeatureSyncWorker$doWork$2(this, null);
            dailyFeatureSyncWorker$doWork$1.k = 1;
            objF = BuildersKt.f(defaultIoScheduler, dailyFeatureSyncWorker$doWork$2, dailyFeatureSyncWorker$doWork$1);
            if (objF == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.b(objF);
        }
        objF.getClass();
        return objF;
    }
}
