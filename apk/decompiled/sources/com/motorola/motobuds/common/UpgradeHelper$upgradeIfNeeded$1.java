package com.motorola.motobuds.common;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.datastore.preferences.protobuf.DescriptorProtos;
import androidx.fragment.app.FragmentActivity;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.common.UpgradeHelper", f = "UpgradeHelper.kt", l = {DescriptorProtos.MethodOptions.FEATURES_FIELD_NUMBER, 49}, m = "upgradeIfNeeded", v = 2)
final class UpgradeHelper$upgradeIfNeeded$1 extends ContinuationImpl {
    public FragmentActivity i;
    public UpdateType j;
    public MotoBudsPreferencesManager k;
    public long l;
    public /* synthetic */ Object m;
    public final /* synthetic */ UpgradeHelper n;
    public int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpgradeHelper$upgradeIfNeeded$1(UpgradeHelper upgradeHelper, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.n = upgradeHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.o |= Integer.MIN_VALUE;
        return this.n.a(null, 0L, null, null, this);
    }
}
