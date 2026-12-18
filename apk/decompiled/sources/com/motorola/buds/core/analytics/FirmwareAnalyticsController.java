package com.motorola.buds.core.analytics;

import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.datastore.preferences.protobuf.DescriptorProtos;
import com.motorola.buds.core.database.BudsDatabaseManager;
import com.motorola.buds.core.database.entities.BudsMetricsEntity;
import com.motorola.budslib.kmp.BudsLogger;
import com.motorola.budslib.kmp.models.CommonBluetoothDevice;
import com.motorola.budslib.kmp.sdk.constant.configs.CheckpointActionData;
import defpackage.e3;
import defpackage.j;
import defpackage.wa;
import defpackage.y5;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.internal.ContextScope;
import kotlinx.coroutines.sync.MutexImpl;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lcom/motorola/buds/core/analytics/FirmwareAnalyticsController;", "", "CheckpointSession", "MetricIncrement", "Companion", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class FirmwareAnalyticsController {
    public final FirmwareAnalyticsRepository a;
    public final BudsDatabaseManager b;
    public final ContextScope c = CoroutineScopeKt.a(CoroutineContext.Element.DefaultImpls.c((JobSupport) SupervisorKt.b(), Dispatchers.a));
    public final MutexImpl d = new MutexImpl();
    public final LinkedHashMap e = new LinkedHashMap();

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/buds/core/analytics/FirmwareAnalyticsController$CheckpointSession;", "", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class CheckpointSession {
        public final CommonBluetoothDevice a;
        public final FirmwareAnalyticsDeviceClient b;
        public final ArrayList c;
        public int d;
        public int e;
        public int f;
        public boolean g;
        public Job h;
        public Job i;
        public Job j;

        public CheckpointSession(CommonBluetoothDevice commonBluetoothDevice, FirmwareAnalyticsDeviceClient firmwareAnalyticsDeviceClient) {
            commonBluetoothDevice.getClass();
            firmwareAnalyticsDeviceClient.getClass();
            this.a = commonBluetoothDevice;
            this.b = firmwareAnalyticsDeviceClient;
            this.c = new ArrayList();
        }

        public final void a() {
            Job job = this.h;
            if (job != null) {
                ((JobSupport) job).i(null);
            }
            Job job2 = this.i;
            if (job2 != null) {
                ((JobSupport) job2).i(null);
            }
            Job job3 = this.j;
            if (job3 != null) {
                ((JobSupport) job3).i(null);
            }
            this.c.clear();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\f\b\u0082\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\u0004R\u0014\u0010\n\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\bR\u0014\u0010\u000b\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000b\u0010\bR\u0014\u0010\f\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\bR\u0014\u0010\r\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\bR\u0014\u0010\u000e\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\bR\u0014\u0010\u000f\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\bR\u0014\u0010\u0010\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\bR\u0014\u0010\u0011\u001a\u00020\u00068\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\b¨\u0006\u0012"}, d2 = {"Lcom/motorola/buds/core/analytics/FirmwareAnalyticsController$Companion;", "", "", "GET_CHECKPOINT_STATUS_TIMEOUT_MS", "J", "GET_CHECKPOINT_DATA_TIMEOUT_MS", "", "CHECKPOINT_MAX_RETRY", "I", "CHECKPOINT_COOLING_PERIOD_MS", "GESTURE_SHORT_CLICK", "GESTURE_DOUBLE_CLICK", "GESTURE_TRIPLE_CLICK", "GESTURE_LONG_CLICK", "GESTURE_NOD", "GESTURE_SHAKE", "MUSIC_START", "CALL_START", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/buds/core/analytics/FirmwareAnalyticsController$MetricIncrement;", "", "buds-core_release"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class MetricIncrement {
        public static final MetricIncrement f;
        public static final MetricIncrement g;
        public static final MetricIncrement h;
        public static final MetricIncrement i;
        public static final MetricIncrement j;
        public static final MetricIncrement k;
        public static final MetricIncrement l;
        public static final MetricIncrement m;
        public static final MetricIncrement n;
        public static final MetricIncrement o;
        public static final MetricIncrement p;
        public static final MetricIncrement q;
        public static final /* synthetic */ MetricIncrement[] r;
        public static final /* synthetic */ EnumEntries s;

        static {
            MetricIncrement metricIncrement = new MetricIncrement("CASE_RECORDING", 0);
            f = metricIncrement;
            MetricIncrement metricIncrement2 = new MetricIncrement("RIGHT_DOUBLE_TAP", 1);
            g = metricIncrement2;
            MetricIncrement metricIncrement3 = new MetricIncrement("LEFT_DOUBLE_TAP", 2);
            h = metricIncrement3;
            MetricIncrement metricIncrement4 = new MetricIncrement("RIGHT_SINGLE_TAP", 3);
            i = metricIncrement4;
            MetricIncrement metricIncrement5 = new MetricIncrement("LEFT_SINGLE_TAP", 4);
            j = metricIncrement5;
            MetricIncrement metricIncrement6 = new MetricIncrement("RIGHT_TRIPLE_TAP", 5);
            k = metricIncrement6;
            MetricIncrement metricIncrement7 = new MetricIncrement("LEFT_TRIPLE_TAP", 6);
            l = metricIncrement7;
            MetricIncrement metricIncrement8 = new MetricIncrement("RIGHT_LONG_TAP", 7);
            m = metricIncrement8;
            MetricIncrement metricIncrement9 = new MetricIncrement("LEFT_LONG_TAP", 8);
            n = metricIncrement9;
            MetricIncrement metricIncrement10 = new MetricIncrement("PAIR_COUNT", 9);
            o = metricIncrement10;
            MetricIncrement metricIncrement11 = new MetricIncrement("NOD_GESTURE", 10);
            p = metricIncrement11;
            MetricIncrement metricIncrement12 = new MetricIncrement("SHAKE_GESTURE", 11);
            q = metricIncrement12;
            MetricIncrement[] metricIncrementArr = {metricIncrement, metricIncrement2, metricIncrement3, metricIncrement4, metricIncrement5, metricIncrement6, metricIncrement7, metricIncrement8, metricIncrement9, metricIncrement10, metricIncrement11, metricIncrement12};
            r = metricIncrementArr;
            s = EnumEntriesKt.a(metricIncrementArr);
        }

        public static MetricIncrement valueOf(String str) {
            return (MetricIncrement) Enum.valueOf(MetricIncrement.class, str);
        }

        public static MetricIncrement[] values() {
            return (MetricIncrement[]) r.clone();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[CheckpointActionData.Action.values().length];
            try {
                iArr[20] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                CheckpointActionData.Action action = CheckpointActionData.Action.g;
                iArr[21] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                CheckpointActionData.Action action2 = CheckpointActionData.Action.g;
                iArr[23] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                CheckpointActionData.Action action3 = CheckpointActionData.Action.g;
                iArr[29] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                CheckpointActionData.Action action4 = CheckpointActionData.Action.g;
                iArr[12] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                CheckpointActionData.Action action5 = CheckpointActionData.Action.g;
                iArr[11] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                CheckpointActionData.Action action6 = CheckpointActionData.Action.g;
                iArr[13] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                CheckpointActionData.Action action7 = CheckpointActionData.Action.g;
                iArr[14] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                CheckpointActionData.Action action8 = CheckpointActionData.Action.g;
                iArr[10] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                CheckpointActionData.Action action9 = CheckpointActionData.Action.g;
                iArr[9] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            int[] iArr2 = new int[MetricIncrement.values().length];
            try {
                iArr2[0] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                MetricIncrement metricIncrement = MetricIncrement.f;
                iArr2[1] = 2;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                MetricIncrement metricIncrement2 = MetricIncrement.f;
                iArr2[2] = 3;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                MetricIncrement metricIncrement3 = MetricIncrement.f;
                iArr2[3] = 4;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                MetricIncrement metricIncrement4 = MetricIncrement.f;
                iArr2[4] = 5;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                MetricIncrement metricIncrement5 = MetricIncrement.f;
                iArr2[5] = 6;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                MetricIncrement metricIncrement6 = MetricIncrement.f;
                iArr2[6] = 7;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                MetricIncrement metricIncrement7 = MetricIncrement.f;
                iArr2[7] = 8;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                MetricIncrement metricIncrement8 = MetricIncrement.f;
                iArr2[8] = 9;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                MetricIncrement metricIncrement9 = MetricIncrement.f;
                iArr2[9] = 10;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                MetricIncrement metricIncrement10 = MetricIncrement.f;
                iArr2[10] = 11;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                MetricIncrement metricIncrement11 = MetricIncrement.f;
                iArr2[11] = 12;
            } catch (NoSuchFieldError unused22) {
            }
        }
    }

    public FirmwareAnalyticsController(FirmwareAnalyticsRepository firmwareAnalyticsRepository, BudsDatabaseManager budsDatabaseManager) {
        this.a = firmwareAnalyticsRepository;
        this.b = budsDatabaseManager;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(FirmwareAnalyticsController firmwareAnalyticsController, String str, CheckpointSession checkpointSession, ContinuationImpl continuationImpl) {
        FirmwareAnalyticsController$completeSession$1 firmwareAnalyticsController$completeSession$1;
        MutexImpl mutexImpl;
        if (continuationImpl instanceof FirmwareAnalyticsController$completeSession$1) {
            firmwareAnalyticsController$completeSession$1 = (FirmwareAnalyticsController$completeSession$1) continuationImpl;
            int i = firmwareAnalyticsController$completeSession$1.n;
            if ((i & Integer.MIN_VALUE) != 0) {
                firmwareAnalyticsController$completeSession$1.n = i - Integer.MIN_VALUE;
            } else {
                firmwareAnalyticsController$completeSession$1 = new FirmwareAnalyticsController$completeSession$1(firmwareAnalyticsController, continuationImpl);
            }
        } else {
            firmwareAnalyticsController$completeSession$1 = new FirmwareAnalyticsController$completeSession$1(firmwareAnalyticsController, continuationImpl);
        }
        Object obj = firmwareAnalyticsController$completeSession$1.l;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i2 = firmwareAnalyticsController$completeSession$1.n;
        if (i2 == 0) {
            ResultKt.b(obj);
            mutexImpl = firmwareAnalyticsController.d;
            firmwareAnalyticsController$completeSession$1.i = str;
            firmwareAnalyticsController$completeSession$1.j = checkpointSession;
            firmwareAnalyticsController$completeSession$1.k = mutexImpl;
            firmwareAnalyticsController$completeSession$1.n = 1;
            if (mutexImpl.a(firmwareAnalyticsController$completeSession$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i2 != 1) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            MutexImpl mutexImpl2 = firmwareAnalyticsController$completeSession$1.k;
            checkpointSession = (CheckpointSession) firmwareAnalyticsController$completeSession$1.j;
            String str2 = firmwareAnalyticsController$completeSession$1.i;
            ResultKt.b(obj);
            mutexImpl = mutexImpl2;
            str = str2;
        }
        try {
            if (!firmwareAnalyticsController.e(str, checkpointSession)) {
                mutexImpl.d(null);
                return null;
            }
            checkpointSession.g = true;
            firmwareAnalyticsController.e.remove(str);
            List listK0 = CollectionsKt.k0(checkpointSession.c);
            mutexImpl.d(null);
            checkpointSession.a();
            return listK0;
        } catch (Throwable th) {
            mutexImpl.d(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.String, java.util.ArrayList, kotlin.jvm.internal.Ref$BooleanRef, kotlin.jvm.internal.Ref$IntRef] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final Object b(FirmwareAnalyticsController firmwareAnalyticsController, String str, List list, ContinuationImpl continuationImpl) {
        FirmwareAnalyticsController$consolidateBudsFirmwareData$1 firmwareAnalyticsController$consolidateBudsFirmwareData$1;
        Ref.IntRef intRef;
        Ref.IntRef intRef2;
        Ref.IntRef intRef3;
        Ref.BooleanRef booleanRef;
        Object obj;
        int i;
        Ref.IntRef intRef4;
        ArrayList arrayList;
        String str2 = str;
        BudsDatabaseManager budsDatabaseManager = firmwareAnalyticsController.b;
        if (continuationImpl instanceof FirmwareAnalyticsController$consolidateBudsFirmwareData$1) {
            firmwareAnalyticsController$consolidateBudsFirmwareData$1 = (FirmwareAnalyticsController$consolidateBudsFirmwareData$1) continuationImpl;
            int i2 = firmwareAnalyticsController$consolidateBudsFirmwareData$1.s;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                firmwareAnalyticsController$consolidateBudsFirmwareData$1.s = i2 - Integer.MIN_VALUE;
            } else {
                firmwareAnalyticsController$consolidateBudsFirmwareData$1 = new FirmwareAnalyticsController$consolidateBudsFirmwareData$1(firmwareAnalyticsController, continuationImpl);
            }
        } else {
            firmwareAnalyticsController$consolidateBudsFirmwareData$1 = new FirmwareAnalyticsController$consolidateBudsFirmwareData$1(firmwareAnalyticsController, continuationImpl);
        }
        Object obj2 = firmwareAnalyticsController$consolidateBudsFirmwareData$1.q;
        Object obj3 = CoroutineSingletons.f;
        int i3 = firmwareAnalyticsController$consolidateBudsFirmwareData$1.s;
        Unit unit = Unit.a;
        Object obj4 = null;
        if (i3 == 0) {
            ResultKt.b(obj2);
            Ref.IntRef intRef5 = new Ref.IntRef();
            intRef = new Ref.IntRef();
            intRef2 = new Ref.IntRef();
            intRef3 = new Ref.IntRef();
            booleanRef = new Ref.BooleanRef();
            ArrayList arrayList2 = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                CheckpointActionData checkpointActionData = (CheckpointActionData) it.next();
                Object obj5 = obj4;
                CheckpointActionData.Action action = checkpointActionData.b;
                int i4 = checkpointActionData.a;
                int iOrdinal = action.ordinal();
                if (iOrdinal == 20) {
                    switch (checkpointActionData.c) {
                        case 1:
                            arrayList2.add(MetricIncrement.j);
                            break;
                        case 2:
                            arrayList2.add(MetricIncrement.h);
                            break;
                        case 3:
                            arrayList2.add(MetricIncrement.l);
                            break;
                        case 4:
                            arrayList2.add(MetricIncrement.n);
                            break;
                        case 5:
                            arrayList2.add(MetricIncrement.p);
                            break;
                        case 6:
                            arrayList2.add(MetricIncrement.q);
                            break;
                    }
                } else if (iOrdinal == 21) {
                    switch (checkpointActionData.c) {
                        case 1:
                            arrayList2.add(MetricIncrement.i);
                            break;
                        case 2:
                            arrayList2.add(MetricIncrement.g);
                            break;
                        case 3:
                            arrayList2.add(MetricIncrement.k);
                            break;
                        case 4:
                            arrayList2.add(MetricIncrement.m);
                            break;
                        case 5:
                            arrayList2.add(MetricIncrement.p);
                            break;
                        case 6:
                            arrayList2.add(MetricIncrement.q);
                            break;
                    }
                } else if (iOrdinal == 23) {
                    arrayList2.add(MetricIncrement.o);
                } else if (iOrdinal != 29) {
                    switch (iOrdinal) {
                        case 9:
                        case 10:
                            if ((checkpointActionData.c >> 4) > 1) {
                                booleanRef.f = true;
                            }
                            break;
                        case 11:
                            int i5 = checkpointActionData.c;
                            int i6 = intRef5.f;
                            intRef5.f = i5 == 1 ? i6 - i4 : i6 + i4;
                            break;
                        case 12:
                            int i7 = checkpointActionData.c;
                            int i8 = intRef.f;
                            intRef.f = i7 == 1 ? i8 - i4 : i8 + i4;
                            break;
                        case 13:
                            int i9 = checkpointActionData.c;
                            int i10 = intRef2.f;
                            intRef2.f = i9 == 1 ? i10 - i4 : i10 + i4;
                            break;
                        case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                            int i11 = checkpointActionData.c;
                            int i12 = intRef3.f;
                            intRef3.f = i11 == 1 ? i12 - i4 : i12 + i4;
                            break;
                    }
                } else if (checkpointActionData.c == 0) {
                    arrayList2.add(MetricIncrement.f);
                }
                obj4 = obj5;
            }
            obj = obj4;
            ArrayList arrayList3 = new ArrayList();
            for (Object obj6 : list) {
                if (((CheckpointActionData) obj6).b == CheckpointActionData.Action.g) {
                    arrayList3.add(obj6);
                }
            }
            ArrayList arrayList4 = new ArrayList(CollectionsKt.o(arrayList3, 10));
            int size = arrayList3.size();
            int i13 = 0;
            while (i13 < size) {
                Object obj7 = arrayList3.get(i13);
                i13++;
                arrayList4.add(new Integer(((CheckpointActionData) obj7).c));
                arrayList3 = arrayList3;
            }
            int iIntValue = arrayList4.isEmpty() ? -1 : Intrinsics.a(CollectionsKt.I(arrayList4), CollectionsKt.K(arrayList4)) ? ((Number) CollectionsKt.w(arrayList4)).intValue() : 2;
            firmwareAnalyticsController$consolidateBudsFirmwareData$1.i = str2;
            firmwareAnalyticsController$consolidateBudsFirmwareData$1.j = intRef5;
            firmwareAnalyticsController$consolidateBudsFirmwareData$1.k = intRef;
            firmwareAnalyticsController$consolidateBudsFirmwareData$1.l = intRef2;
            firmwareAnalyticsController$consolidateBudsFirmwareData$1.m = intRef3;
            firmwareAnalyticsController$consolidateBudsFirmwareData$1.n = booleanRef;
            firmwareAnalyticsController$consolidateBudsFirmwareData$1.o = arrayList2;
            firmwareAnalyticsController$consolidateBudsFirmwareData$1.p = iIntValue;
            firmwareAnalyticsController$consolidateBudsFirmwareData$1.s = 1;
            Object objP = budsDatabaseManager.a.a.p(str2, firmwareAnalyticsController$consolidateBudsFirmwareData$1);
            if (objP == obj3) {
                return obj3;
            }
            i = iIntValue;
            obj2 = objP;
            intRef4 = intRef5;
            arrayList = arrayList2;
        } else {
            if (i3 != 1) {
                if (i3 == 2) {
                    ResultKt.b(obj2);
                    return unit;
                }
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            int i14 = firmwareAnalyticsController$consolidateBudsFirmwareData$1.p;
            ArrayList arrayList5 = firmwareAnalyticsController$consolidateBudsFirmwareData$1.o;
            booleanRef = firmwareAnalyticsController$consolidateBudsFirmwareData$1.n;
            intRef3 = firmwareAnalyticsController$consolidateBudsFirmwareData$1.m;
            intRef2 = firmwareAnalyticsController$consolidateBudsFirmwareData$1.l;
            intRef = firmwareAnalyticsController$consolidateBudsFirmwareData$1.k;
            Ref.IntRef intRef6 = firmwareAnalyticsController$consolidateBudsFirmwareData$1.j;
            String str3 = firmwareAnalyticsController$consolidateBudsFirmwareData$1.i;
            ResultKt.b(obj2);
            intRef4 = intRef6;
            obj = null;
            arrayList = arrayList5;
            i = i14;
            str2 = str3;
        }
        BudsMetricsEntity budsMetricsEntity = (BudsMetricsEntity) obj2;
        if (budsMetricsEntity == null) {
            Log.i("FirmwareAnalyticsController", "Skipping checkpoint metric update for " + str2 + ": metrics entity not found");
            return unit;
        }
        int size2 = arrayList.size();
        int i15 = intRef4.f;
        int i16 = intRef.f;
        int i17 = intRef2.f;
        int i18 = intRef3.f;
        FirmwareAnalyticsController$consolidateBudsFirmwareData$1 firmwareAnalyticsController$consolidateBudsFirmwareData$2 = firmwareAnalyticsController$consolidateBudsFirmwareData$1;
        boolean z = booleanRef.f;
        ArrayList arrayList6 = arrayList;
        Ref.IntRef intRef7 = intRef3;
        Ref.IntRef intRef8 = intRef2;
        StringBuilder sbQ = e3.q("Updating checkpoint metrics for ", size2, str2, ", increments=", ", leftMusic=");
        wa.n(sbQ, i15, ", rightMusic=", i16, ", leftCall=");
        wa.n(sbQ, i17, ", rightCall=", i18, ", dualConnected=");
        sbQ.append(z);
        sbQ.append(", connectedDeviceType=");
        sbQ.append(i);
        BudsLogger.a("FirmwareAnalyticsController", sbQ.toString());
        budsMetricsEntity.setDualConnectionUsage(booleanRef.f ? 1 : 0);
        if (i != -1) {
            budsMetricsEntity.setConnectedDeviceType(i);
        }
        budsMetricsEntity.setMusicPlayLeft(intRef4.f / 1000);
        budsMetricsEntity.setMusicPlayRight(intRef.f / 1000);
        budsMetricsEntity.setCallPlayLeft(intRef8.f / 1000);
        budsMetricsEntity.setCallPlayRight(intRef7.f / 1000);
        int size3 = arrayList6.size();
        int i19 = 0;
        while (i19 < size3) {
            ArrayList arrayList7 = arrayList6;
            Object obj8 = arrayList7.get(i19);
            i19++;
            switch (((MetricIncrement) obj8).ordinal()) {
                case 0:
                    budsMetricsEntity.setCaseRecordingCount(budsMetricsEntity.getCaseRecordingCount() + 1);
                    break;
                case 1:
                    budsMetricsEntity.setRightDoubleTapCount(budsMetricsEntity.getRightDoubleTapCount() + 1);
                    break;
                case 2:
                    budsMetricsEntity.setLeftDoubleTapCount(budsMetricsEntity.getLeftDoubleTapCount() + 1);
                    break;
                case 3:
                    budsMetricsEntity.setRightSingleTapCount(budsMetricsEntity.getRightSingleTapCount() + 1);
                    break;
                case 4:
                    budsMetricsEntity.setLeftSingleTapCount(budsMetricsEntity.getLeftSingleTapCount() + 1);
                    break;
                case 5:
                    budsMetricsEntity.setRightTripleTapCount(budsMetricsEntity.getRightTripleTapCount() + 1);
                    break;
                case 6:
                    budsMetricsEntity.setLeftTripleTapCount(budsMetricsEntity.getLeftTripleTapCount() + 1);
                    break;
                case 7:
                    budsMetricsEntity.setRightLongTapCount(budsMetricsEntity.getRightLongTapCount() + 1);
                    break;
                case 8:
                    budsMetricsEntity.setLeftLongTapCount(budsMetricsEntity.getLeftLongTapCount() + 1);
                    break;
                case 9:
                    budsMetricsEntity.setOboePairingCount(budsMetricsEntity.getOboePairingCount() + 1);
                    break;
                case 10:
                    budsMetricsEntity.setNodGestureCount(budsMetricsEntity.getNodGestureCount() + 1);
                    break;
                case 11:
                    budsMetricsEntity.setShakeGestureCount(budsMetricsEntity.getShakeGestureCount() + 1);
                    break;
                default:
                    y5.d();
                    return obj;
            }
            arrayList6 = arrayList7;
        }
        ?? r3 = obj;
        firmwareAnalyticsController$consolidateBudsFirmwareData$2.i = r3;
        firmwareAnalyticsController$consolidateBudsFirmwareData$2.j = r3;
        firmwareAnalyticsController$consolidateBudsFirmwareData$2.k = r3;
        firmwareAnalyticsController$consolidateBudsFirmwareData$2.l = r3;
        firmwareAnalyticsController$consolidateBudsFirmwareData$2.m = r3;
        firmwareAnalyticsController$consolidateBudsFirmwareData$2.n = r3;
        firmwareAnalyticsController$consolidateBudsFirmwareData$2.o = r3;
        firmwareAnalyticsController$consolidateBudsFirmwareData$2.p = i;
        firmwareAnalyticsController$consolidateBudsFirmwareData$2.s = 2;
        return budsDatabaseManager.f(budsMetricsEntity, firmwareAnalyticsController$consolidateBudsFirmwareData$2) == obj3 ? obj3 : unit;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x002b  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00a6, code lost:
    
        if (r9.a(r12) == r13) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x01a9, code lost:
    
        if (r9.a(r12) == r13) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0254, code lost:
    
        if (r9.a(r12) == r13) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0256, code lost:
    
        return r13;
     */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v20, types: [kotlin.coroutines.Continuation, kotlin.coroutines.CoroutineContext, kotlinx.coroutines.CoroutineStart] */
    /* JADX WARN: Type inference failed for: r5v21 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object c(com.motorola.buds.core.analytics.FirmwareAnalyticsController r24, java.lang.String r25, com.motorola.buds.core.analytics.FirmwareAnalyticsController.CheckpointSession r26, com.motorola.budslib.kmp.models.CheckpointConfigResult r27, kotlin.coroutines.Continuation r28) {
        /*
            Method dump skipped, instruction units count: 668
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.motorola.buds.core.analytics.FirmwareAnalyticsController.c(com.motorola.buds.core.analytics.FirmwareAnalyticsController, java.lang.String, com.motorola.buds.core.analytics.FirmwareAnalyticsController$CheckpointSession, com.motorola.budslib.kmp.models.CheckpointConfigResult, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0098, code lost:
    
        if (r12 == r14) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object d(com.motorola.buds.core.analytics.FirmwareAnalyticsController r12, final java.lang.String r13, kotlin.coroutines.jvm.internal.ContinuationImpl r14) {
        /*
            com.motorola.buds.core.analytics.FirmwareAnalyticsRepository r0 = r12.a
            androidx.datastore.preferences.core.PreferenceDataStore r0 = r0.a
            boolean r1 = r14 instanceof com.motorola.buds.core.analytics.FirmwareAnalyticsController$isCoolingPeriodElapsed$1
            if (r1 == 0) goto L17
            r1 = r14
            com.motorola.buds.core.analytics.FirmwareAnalyticsController$isCoolingPeriodElapsed$1 r1 = (com.motorola.buds.core.analytics.FirmwareAnalyticsController$isCoolingPeriodElapsed$1) r1
            int r2 = r1.l
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L17
            int r2 = r2 - r3
            r1.l = r2
            goto L1c
        L17:
            com.motorola.buds.core.analytics.FirmwareAnalyticsController$isCoolingPeriodElapsed$1 r1 = new com.motorola.buds.core.analytics.FirmwareAnalyticsController$isCoolingPeriodElapsed$1
            r1.<init>(r12, r14)
        L1c:
            java.lang.Object r12 = r1.j
            kotlin.coroutines.intrinsics.CoroutineSingletons r14 = kotlin.coroutines.intrinsics.CoroutineSingletons.f
            int r2 = r1.l
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3b
            if (r2 == r5) goto L35
            if (r2 != r4) goto L2f
            kotlin.ResultKt.b(r12)
            goto L9b
        L2f:
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.j.m(r12)
            return r3
        L35:
            java.lang.String r13 = r1.i
            kotlin.ResultKt.b(r12)
            goto L54
        L3b:
            kotlin.ResultKt.b(r12)
            r1.i = r13
            r1.l = r5
            androidx.datastore.core.DataStore r12 = r0.a
            kotlinx.coroutines.flow.Flow r12 = r12.getD()
            com.motorola.buds.core.analytics.FirmwareAnalyticsRepository$getLastCheckInTime$$inlined$map$1 r2 = new com.motorola.buds.core.analytics.FirmwareAnalyticsRepository$getLastCheckInTime$$inlined$map$1
            r2.<init>()
            java.lang.Object r12 = kotlinx.coroutines.flow.FlowKt.o(r2, r1)
            if (r12 != r14) goto L54
            goto L9a
        L54:
            java.lang.Number r12 = (java.lang.Number) r12
            long r6 = r12.longValue()
            kotlinx.datetime.Instant r12 = kotlinx.datetime.Clock.System.a()
            long r8 = r12.a()
            long r10 = r8 - r6
            java.lang.String r12 = "Firmware analytics cooling period: current="
            java.lang.String r2 = ", last="
            java.lang.StringBuilder r12 = defpackage.wa.i(r8, r12, r2)
            r12.append(r6)
            java.lang.String r2 = ", elapsed="
            r12.append(r2)
            r12.append(r10)
            java.lang.String r12 = r12.toString()
            java.lang.String r2 = "FirmwareAnalyticsController"
            com.motorola.budslib.kmp.BudsLogger.a(r2, r12)
            r6 = 0
            int r12 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            if (r12 >= 0) goto L9e
            r1.i = r3
            r1.l = r4
            com.motorola.buds.core.analytics.FirmwareAnalyticsRepository$setLastCheckInTime$2 r12 = new com.motorola.buds.core.analytics.FirmwareAnalyticsRepository$setLastCheckInTime$2
            r12.<init>(r13, r8, r3)
            java.lang.Object r12 = androidx.datastore.preferences.core.PreferencesKt.a(r0, r12, r1)
            if (r12 != r14) goto L96
            goto L98
        L96:
            kotlin.Unit r12 = kotlin.Unit.a
        L98:
            if (r12 != r14) goto L9b
        L9a:
            return r14
        L9b:
            java.lang.Boolean r12 = java.lang.Boolean.FALSE
            return r12
        L9e:
            r12 = 86400000(0x5265c00, double:4.2687272E-316)
            int r12 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r12 < 0) goto La6
            goto La7
        La6:
            r5 = 0
        La7:
            java.lang.Boolean r12 = java.lang.Boolean.valueOf(r5)
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.motorola.buds.core.analytics.FirmwareAnalyticsController.d(com.motorola.buds.core.analytics.FirmwareAnalyticsController, java.lang.String, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final boolean e(String str, CheckpointSession checkpointSession) {
        return this.e.get(str) == checkpointSession && !checkpointSession.g;
    }

    public final void f(CommonBluetoothDevice commonBluetoothDevice, boolean z, FirmwareAnalyticsDeviceClient firmwareAnalyticsDeviceClient) {
        firmwareAnalyticsDeviceClient.getClass();
        String str = commonBluetoothDevice.g;
        if (str == null) {
            str = commonBluetoothDevice.a;
        }
        String str2 = str;
        if (StringsKt.B(str2)) {
            return;
        }
        BuildersKt.c(this.c, null, null, new FirmwareAnalyticsController$onDeviceReady$1(z, this, commonBluetoothDevice, str2, firmwareAnalyticsDeviceClient, null), 3);
    }
}
