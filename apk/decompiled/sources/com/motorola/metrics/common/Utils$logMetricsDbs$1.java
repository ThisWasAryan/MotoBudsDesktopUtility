package com.motorola.metrics.common;

import android.content.Context;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.metrics.dao.InstantMetricDao;
import com.motorola.metrics.dao.MetricsDao;
import com.motorola.metrics.repository.MetricsRepository;
import defpackage.j;
import defpackage.wa;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.internal.ContextScope;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.metrics.common.Utils$logMetricsDbs$1", f = "Utils.kt", l = {253, 254}, m = "invokeSuspend", v = 2)
@SourceDebugExtension
final class Utils$logMetricsDbs$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public StringBuilder j;
    public int k;
    public final /* synthetic */ Context l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Utils$logMetricsDbs$1(Context context, Continuation continuation) {
        super(2, continuation);
        this.l = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new Utils$logMetricsDbs$1(this.l, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((Utils$logMetricsDbs$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        StringBuilder sb;
        Object dataCount;
        StringBuilder sb2;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        int i = this.k;
        MetricsRepository.Companion companion = MetricsRepository.h;
        Context context = this.l;
        try {
            if (i == 0) {
                ResultKt.b(obj);
                sb = new StringBuilder();
                sb.append("Number of items in instant DB: ");
                InstantMetricDao instantMetricDaoY = companion.a(context).y();
                this.j = sb;
                this.k = 1;
                dataCount = instantMetricDaoY.getDataCount(this);
                if (dataCount == coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i == 1) {
                StringBuilder sb3 = this.j;
                ResultKt.b(obj);
                dataCount = obj;
                sb = sb3;
            } else {
                if (i != 2) {
                    j.m("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                sb2 = this.j;
                ResultKt.b(obj);
            }
            sb2.append(((Number) obj).intValue());
            String string = sb2.toString();
            String strA = Logger.a();
            Log.d(strA, string);
            ContextScope contextScope = FileLogger.a;
            FileLogger.b(context, strA + " DEBUG: " + string);
            return Unit.a;
            sb.append(((Number) dataCount).intValue());
            sb.append(", daily DB: ");
            MetricsDao metricsDaoZ = companion.a(context).z();
            this.j = sb;
            this.k = 2;
            Object dataCount2 = metricsDaoZ.getDataCount(this);
            if (dataCount2 != coroutineSingletons) {
                StringBuilder sb4 = sb;
                obj = dataCount2;
                sb2 = sb4;
                sb2.append(((Number) obj).intValue());
                String string2 = sb2.toString();
                String strA2 = Logger.a();
                Log.d(strA2, string2);
                ContextScope contextScope2 = FileLogger.a;
                FileLogger.b(context, strA2 + " DEBUG: " + string2);
                return Unit.a;
            }
            return coroutineSingletons;
        } catch (Exception e) {
            String str = "Can't read db, " + e;
            String strA3 = Logger.a();
            Log.d(strA3, str);
            ContextScope contextScope3 = FileLogger.a;
            wa.l(context, strA3, " DEBUG: ", str);
        }
    }
}
