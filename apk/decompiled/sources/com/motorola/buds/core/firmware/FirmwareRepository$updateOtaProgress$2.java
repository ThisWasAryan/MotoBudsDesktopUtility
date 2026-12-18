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

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Landroidx/datastore/preferences/core/MutablePreferences;"}, k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.buds.core.firmware.FirmwareRepository$updateOtaProgress$2", f = "FirmwareRepository.kt", l = {}, m = "invokeSuspend", v = 2)
final class FirmwareRepository$updateOtaProgress$2 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object j;
    public final /* synthetic */ String k;
    public final /* synthetic */ int l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FirmwareRepository$updateOtaProgress$2(String str, int i, Continuation continuation) {
        super(2, continuation);
        this.k = str;
        this.l = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        FirmwareRepository$updateOtaProgress$2 firmwareRepository$updateOtaProgress$2 = new FirmwareRepository$updateOtaProgress$2(this.k, this.l, continuation);
        firmwareRepository$updateOtaProgress$2.j = obj;
        return firmwareRepository$updateOtaProgress$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        FirmwareRepository$updateOtaProgress$2 firmwareRepository$updateOtaProgress$2 = (FirmwareRepository$updateOtaProgress$2) create((MutablePreferences) obj, (Continuation) obj2);
        Unit unit = Unit.a;
        firmwareRepository$updateOtaProgress$2.invokeSuspend(unit);
        return unit;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutablePreferences mutablePreferences = (MutablePreferences) this.j;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.f;
        ResultKt.b(obj);
        Preferences.Key key = FirmwareRepository.b;
        Preferences.Key keyD = FirmwareRepository.Companion.d(this.k);
        Integer num = new Integer(this.l);
        mutablePreferences.getClass();
        mutablePreferences.f(keyD, num);
        return Unit.a;
    }
}
