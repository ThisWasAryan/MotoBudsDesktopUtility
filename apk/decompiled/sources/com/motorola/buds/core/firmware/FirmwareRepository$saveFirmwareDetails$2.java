package com.motorola.buds.core.firmware;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.datastore.preferences.core.MutablePreferences;
import androidx.datastore.preferences.core.Preferences;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "prefs", "Landroidx/datastore/preferences/core/MutablePreferences;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.buds.core.firmware.FirmwareRepository$saveFirmwareDetails$2", f = "FirmwareRepository.kt", l = {}, m = "invokeSuspend", v = 2)
@SourceDebugExtension
final class FirmwareRepository$saveFirmwareDetails$2 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object j;
    public final /* synthetic */ String k;
    public final /* synthetic */ long l;
    public final /* synthetic */ String m;
    public final /* synthetic */ long n;
    public final /* synthetic */ String o;
    public final /* synthetic */ boolean p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FirmwareRepository$saveFirmwareDetails$2(String str, long j, String str2, long j2, String str3, boolean z, Continuation continuation) {
        super(2, continuation);
        this.k = str;
        this.l = j;
        this.m = str2;
        this.n = j2;
        this.o = str3;
        this.p = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        FirmwareRepository$saveFirmwareDetails$2 firmwareRepository$saveFirmwareDetails$2 = new FirmwareRepository$saveFirmwareDetails$2(this.k, this.l, this.m, this.n, this.o, this.p, continuation);
        firmwareRepository$saveFirmwareDetails$2.j = obj;
        return firmwareRepository$saveFirmwareDetails$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        FirmwareRepository$saveFirmwareDetails$2 firmwareRepository$saveFirmwareDetails$2 = (FirmwareRepository$saveFirmwareDetails$2) create((MutablePreferences) obj, (Continuation) obj2);
        Unit unit = Unit.a;
        firmwareRepository$saveFirmwareDetails$2.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutablePreferences mutablePreferences = (MutablePreferences) this.j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        ResultKt.b(obj);
        Preferences.Key key = FirmwareRepository.b;
        String str = this.k;
        Preferences.Key keyF = FirmwareRepository.Companion.f(str);
        Long l = new Long(this.l);
        mutablePreferences.getClass();
        mutablePreferences.f(keyF, l);
        String str2 = this.m;
        if (str2 != null) {
            mutablePreferences.f(FirmwareRepository.Companion.b(str), str2);
        }
        mutablePreferences.f(FirmwareRepository.Companion.e(str), new Long(this.n));
        String str3 = this.o;
        if (str3 != null) {
            mutablePreferences.f(FirmwareRepository.Companion.c(str), str3);
        }
        mutablePreferences.f(FirmwareRepository.Companion.a(str), Boolean.valueOf(this.p));
        return Unit.a;
    }
}
