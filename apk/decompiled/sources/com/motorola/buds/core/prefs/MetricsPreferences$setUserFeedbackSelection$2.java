package com.motorola.buds.core.prefs;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.datastore.preferences.core.MutablePreferences;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "preferences", "Landroidx/datastore/preferences/core/MutablePreferences;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.buds.core.prefs.MetricsPreferences$setUserFeedbackSelection$2", f = "MetricsPreferences.kt", l = {}, m = "invokeSuspend", v = 2)
final class MetricsPreferences$setUserFeedbackSelection$2 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object j;
    public final /* synthetic */ int k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MetricsPreferences$setUserFeedbackSelection$2(int i, Continuation continuation) {
        super(2, continuation);
        this.k = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        MetricsPreferences$setUserFeedbackSelection$2 metricsPreferences$setUserFeedbackSelection$2 = new MetricsPreferences$setUserFeedbackSelection$2(this.k, continuation);
        metricsPreferences$setUserFeedbackSelection$2.j = obj;
        return metricsPreferences$setUserFeedbackSelection$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        MetricsPreferences$setUserFeedbackSelection$2 metricsPreferences$setUserFeedbackSelection$2 = (MetricsPreferences$setUserFeedbackSelection$2) create((MutablePreferences) obj, (Continuation) obj2);
        Unit unit = Unit.a;
        metricsPreferences$setUserFeedbackSelection$2.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutablePreferences mutablePreferences = (MutablePreferences) this.j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        ResultKt.b(obj);
        mutablePreferences.e(MetricsPreferences.m, new Integer(this.k));
        return Unit.a;
    }
}
