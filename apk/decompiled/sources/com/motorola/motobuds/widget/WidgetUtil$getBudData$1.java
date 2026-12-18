package com.motorola.motobuds.widget;

import android.content.Context;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.buds.core.database.entities.BudsEntity;
import com.motorola.motobuds.DeviceClientImpl;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@DebugMetadata(c = "com.motorola.motobuds.widget.WidgetUtil", f = "WidgetUtil.kt", l = {89, 90}, m = "getBudData", v = 2)
final class WidgetUtil$getBudData$1 extends ContinuationImpl {
    public Context i;
    public String j;
    public DeviceClientImpl k;
    public BudsEntity l;
    public /* synthetic */ Object m;
    public final /* synthetic */ WidgetUtil n;
    public int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WidgetUtil$getBudData$1(WidgetUtil widgetUtil, ContinuationImpl continuationImpl) {
        super(continuationImpl);
        this.n = widgetUtil;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.m = obj;
        this.o |= Integer.MIN_VALUE;
        return this.n.a(null, null, null, this);
    }
}
