package com.motorola.buds.core.metrics;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.buds.core.BudsCore;
import com.motorola.buds.core.database.BudsDatabaseManager;
import com.motorola.buds.core.database.entities.BudsMetricsEntity;
import com.motorola.buds.core.prefs.MetricsPreferences;
import com.motorola.budslib.kmp.BudsLogger;
import defpackage.e3;
import defpackage.j;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.buds.core.metrics.MetricsRecorderKt$recordStateChange$2", f = "MetricsRecorder.kt", l = {94, 97, 117}, m = "invokeSuspend", v = 2)
final class MetricsRecorderKt$recordStateChange$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public String j;
    public int k;
    public final /* synthetic */ MetricsManager l;
    public final /* synthetic */ String m;
    public final /* synthetic */ Attributes n;
    public final /* synthetic */ String o;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Attributes.values().length];
            try {
                iArr[Attributes.T0.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MetricsRecorderKt$recordStateChange$2(MetricsManager metricsManager, String str, Attributes attributes, String str2, Continuation continuation) {
        super(2, continuation);
        this.l = metricsManager;
        this.m = str;
        this.n = attributes;
        this.o = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MetricsRecorderKt$recordStateChange$2(this.l, this.m, this.n, this.o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MetricsRecorderKt$recordStateChange$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x005d  */
    /* JADX WARN: Code duplicated, block: B:26:0x0070  */
    /* JADX WARN: Code duplicated, block: B:29:0x008c  */
    /* JADX WARN: Code duplicated, block: B:31:0x0092  */
    /* JADX WARN: Code duplicated, block: B:32:0x0094  */
    /* JADX WARN: Code duplicated, block: B:36:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:39:0x00cf  */
    /* JADX WARN: Instruction removed from duplicated block: B:39:0x00cf, please report this as an issue */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        BudsMetricsEntity budsMetricsEntityA;
        String scrnView;
        Set setO0;
        String str;
        String scrnView2;
        BudsDatabaseManager budsDatabaseManager;
        String str2;
        MetricsManager metricsManager = this.l;
        BudsCore budsCore = metricsManager.a;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.k;
        Attributes attributes = this.n;
        String str3 = this.m;
        Unit unit = Unit.a;
        if (i == 0) {
            ResultKt.b(obj);
            MetricsPreferences metricsPreferences = metricsManager.b;
            this.k = 1;
            obj = FlowKt.o(metricsPreferences.b, this);
            if (obj != coroutineSingletons) {
            }
            return coroutineSingletons;
        }
        if (i == 1) {
            ResultKt.b(obj);
        } else {
            if (i == 2) {
                ResultKt.b(obj);
                budsMetricsEntityA = (BudsMetricsEntity) obj;
                if (budsMetricsEntityA == null) {
                    BudsMetricsEntity.INSTANCE.getClass();
                    budsMetricsEntityA = BudsMetricsEntity.Companion.a(str3);
                }
                if (WhenMappings.a[attributes.ordinal()] == 1) {
                    BudsLogger.a("MetricsRecorder", "updateMetric (String): Attribute " + attributes + " mapping not implemented.");
                    return unit;
                }
                scrnView = budsMetricsEntityA.getScrnView();
                setO0 = CollectionsKt.o0(StringsKt.N(scrnView, new String[]{","}, 6));
                str = this.o;
                if (!setO0.contains(str)) {
                    if (scrnView.length() == 0) {
                        scrnView = str;
                    } else {
                        scrnView = e3.l(scrnView, ",", str);
                    }
                }
                budsMetricsEntityA.setScrnView(scrnView);
                scrnView2 = budsMetricsEntityA.getScrnView();
                budsDatabaseManager = budsCore.e;
                this.j = scrnView2;
                this.k = 3;
                if (budsDatabaseManager.f(budsMetricsEntityA, this) != coroutineSingletons) {
                    str2 = scrnView2;
                }
                return coroutineSingletons;
            }
            if (i != 3) {
                j.m("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str2 = this.j;
            ResultKt.b(obj);
        }
        BudsLogger.a("MetricsRecorder", "Updated BudsMetricsEntity " + attributes + " to " + str2 + " for " + str3);
        return unit;
        if (!((Boolean) obj).booleanValue()) {
            return unit;
        }
        BudsDatabaseManager budsDatabaseManager2 = budsCore.e;
        this.k = 2;
        obj = budsDatabaseManager2.a.a.p(str3, this);
        if (obj != coroutineSingletons) {
            budsMetricsEntityA = (BudsMetricsEntity) obj;
            if (budsMetricsEntityA == null) {
                BudsMetricsEntity.INSTANCE.getClass();
                budsMetricsEntityA = BudsMetricsEntity.Companion.a(str3);
            }
            if (WhenMappings.a[attributes.ordinal()] == 1) {
                BudsLogger.a("MetricsRecorder", "updateMetric (String): Attribute " + attributes + " mapping not implemented.");
                return unit;
            }
            scrnView = budsMetricsEntityA.getScrnView();
            setO0 = CollectionsKt.o0(StringsKt.N(scrnView, new String[]{","}, 6));
            str = this.o;
            if (!setO0.contains(str)) {
                if (scrnView.length() == 0) {
                    scrnView = str;
                } else {
                    scrnView = e3.l(scrnView, ",", str);
                }
            }
            budsMetricsEntityA.setScrnView(scrnView);
            scrnView2 = budsMetricsEntityA.getScrnView();
            budsDatabaseManager = budsCore.e;
            this.j = scrnView2;
            this.k = 3;
            if (budsDatabaseManager.f(budsMetricsEntityA, this) != coroutineSingletons) {
                str2 = scrnView2;
                BudsLogger.a("MetricsRecorder", "Updated BudsMetricsEntity " + attributes + " to " + str2 + " for " + str3);
                return unit;
            }
        }
        return coroutineSingletons;
    }
}
