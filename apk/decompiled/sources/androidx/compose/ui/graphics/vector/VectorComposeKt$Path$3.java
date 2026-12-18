package androidx.compose.ui.graphics.vector;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.graphics.Brush;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
final class VectorComposeKt$Path$3 extends Lambda implements Function2<Composer, Integer, Unit> {
    public final /* synthetic */ List g;
    public final /* synthetic */ int h;
    public final /* synthetic */ String i;
    public final /* synthetic */ Brush j;
    public final /* synthetic */ float k;
    public final /* synthetic */ Brush l;
    public final /* synthetic */ float m;
    public final /* synthetic */ float n;
    public final /* synthetic */ int o;
    public final /* synthetic */ int p;
    public final /* synthetic */ float q;
    public final /* synthetic */ float r;
    public final /* synthetic */ float s;
    public final /* synthetic */ float t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VectorComposeKt$Path$3(List list, int i, String str, Brush brush, float f, Brush brush2, float f2, float f3, int i2, int i3, float f4, float f5, float f6, float f7, int i4) {
        super(2);
        this.g = list;
        this.h = i;
        this.i = str;
        this.j = brush;
        this.k = f;
        this.l = brush2;
        this.m = f2;
        this.n = f3;
        this.o = i2;
        this.p = i3;
        this.q = f4;
        this.r = f5;
        this.s = f6;
        this.t = f7;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Number) obj2).intValue();
        int iA = RecomposeScopeImplKt.a(9);
        VectorComposeKt.b(this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, (Composer) obj, iA);
        return Unit.a;
    }
}
