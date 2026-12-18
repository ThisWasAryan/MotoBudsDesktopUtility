package com.motorola.uxcore.sdk;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.motorola.uxcore.sdk.model.QueryRequest;
import defpackage.e3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "success", "", "invoke"}, k = 3, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
final class MotoAiManager$sendQueryToMotoAI$1 extends Lambda implements Function1<Boolean, Unit> {
    public final /* synthetic */ MotoAiManager g;
    public final /* synthetic */ long h;
    public final /* synthetic */ QueryRequest i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MotoAiManager$sendQueryToMotoAI$1(MotoAiManager motoAiManager, long j, QueryRequest queryRequest) {
        super(1);
        this.g = motoAiManager;
        this.h = j;
        this.i = queryRequest;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        e3.A("bind status : ", "AI_M_M", zBooleanValue);
        if (zBooleanValue) {
            MotoAiManager motoAiManager = this.g;
            String str = motoAiManager.d;
            if (str == null) {
                Intrinsics.f("mSessionId");
                throw null;
            }
            motoAiManager.c(str, this.h, this.i);
        }
        return Unit.a;
    }
}
