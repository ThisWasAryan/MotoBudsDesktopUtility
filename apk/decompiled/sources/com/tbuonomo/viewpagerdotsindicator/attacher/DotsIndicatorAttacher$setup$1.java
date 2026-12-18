package com.tbuonomo.viewpagerdotsindicator.attacher;

import androidx.compose.foundation.layout.WindowInsetsSides;
import com.tbuonomo.viewpagerdotsindicator.BaseDotsIndicator;
import defpackage.l2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0003H\n¢\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "", "Attachable", "Adapter", "invoke"}, k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class DotsIndicatorAttacher$setup$1 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ BaseDotsIndicator g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DotsIndicatorAttacher$setup$1(BaseDotsIndicator baseDotsIndicator) {
        super(0);
        this.g = baseDotsIndicator;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        BaseDotsIndicator baseDotsIndicator = this.g;
        baseDotsIndicator.post(new l2(baseDotsIndicator, 3));
        return Unit.a;
    }
}
