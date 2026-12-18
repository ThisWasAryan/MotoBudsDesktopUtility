package com.motorola.motobuds.widget;

import android.bluetooth.BluetoothDevice;
import android.content.Intent;
import androidx.compose.foundation.layout.WindowInsetsSides;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.widget.WidgetUpdateHandler", f = "WidgetUpdateHandler.kt", l = {156, 167, 197, 217, 219}, m = "updateOnReceive", v = 2)
final class WidgetUpdateHandler$updateOnReceive$1 extends ContinuationImpl {
    public Intent i;
    public WidgetUtil.BudData j;
    public BluetoothDevice k;
    public /* synthetic */ Object l;
    public final /* synthetic */ WidgetUpdateHandler m;
    public int n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WidgetUpdateHandler$updateOnReceive$1(WidgetUpdateHandler widgetUpdateHandler, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.m = widgetUpdateHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.l = obj;
        this.n |= Integer.MIN_VALUE;
        return this.m.g(null, this);
    }
}
