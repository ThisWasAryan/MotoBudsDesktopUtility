package com.motorola.buds.core.analytics;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.datastore.preferences.core.MutablePreferences;
import androidx.datastore.preferences.core.Preferences;
import defpackage.l;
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
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "prefs", "Landroidx/datastore/preferences/core/MutablePreferences;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.buds.core.analytics.FirmwareAnalyticsRepository$setLastCheckInTime$2", f = "FirmwareAnalyticsRepository.kt", l = {}, m = "invokeSuspend", v = 2)
final class FirmwareAnalyticsRepository$setLastCheckInTime$2 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object j;
    public final /* synthetic */ String k;
    public final /* synthetic */ long l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FirmwareAnalyticsRepository$setLastCheckInTime$2(String str, long j, Continuation continuation) {
        super(2, continuation);
        this.k = str;
        this.l = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        FirmwareAnalyticsRepository$setLastCheckInTime$2 firmwareAnalyticsRepository$setLastCheckInTime$2 = new FirmwareAnalyticsRepository$setLastCheckInTime$2(this.k, this.l, continuation);
        firmwareAnalyticsRepository$setLastCheckInTime$2.j = obj;
        return firmwareAnalyticsRepository$setLastCheckInTime$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        FirmwareAnalyticsRepository$setLastCheckInTime$2 firmwareAnalyticsRepository$setLastCheckInTime$2 = (FirmwareAnalyticsRepository$setLastCheckInTime$2) create((MutablePreferences) obj, (Continuation) obj2);
        Unit unit = Unit.a;
        firmwareAnalyticsRepository$setLastCheckInTime$2.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutablePreferences mutablePreferences = (MutablePreferences) this.j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        ResultKt.b(obj);
        Preferences.Key key = new Preferences.Key(l.j("last_check_in_time_fw_", this.k));
        Long l = new Long(this.l);
        mutablePreferences.getClass();
        mutablePreferences.f(key, l);
        return Unit.a;
    }
}
