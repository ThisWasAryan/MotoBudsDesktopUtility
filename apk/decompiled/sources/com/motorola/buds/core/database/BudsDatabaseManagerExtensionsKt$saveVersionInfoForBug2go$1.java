package com.motorola.buds.core.database;

import android.content.Context;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.datastore.preferences.protobuf.DescriptorProtos;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.buds.core.database.BudsDatabaseManagerExtensionsKt", f = "BudsDatabaseManagerExtensions.kt", l = {DescriptorProtos.FieldOptions.TARGETS_FIELD_NUMBER, DescriptorProtos.FieldOptions.TARGETS_FIELD_NUMBER}, m = "saveVersionInfoForBug2go", v = 2)
final class BudsDatabaseManagerExtensionsKt$saveVersionInfoForBug2go$1 extends ContinuationImpl {
    public BudsDatabaseManager i;
    public Context j;
    public String k;
    public /* synthetic */ Object l;
    public int m;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.l = obj;
        this.m |= Integer.MIN_VALUE;
        return BudsDatabaseManagerExtensionsKt.a(null, null, null, this);
    }
}
