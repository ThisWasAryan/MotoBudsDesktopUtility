package androidx.compose.foundation;

import android.content.Context;
import android.graphics.Canvas;
import android.widget.EdgeEffect;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.ParcelableSnapshotMutableIntState;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.input.pointer.PointerId;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import androidx.compose.ui.layout.OnRemeasuredModifierKt;
import androidx.compose.ui.node.LayoutNodeDrawScope;
import androidx.compose.ui.platform.InspectableValueKt;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/AndroidEdgeEffectOverscrollEffect;", "Landroidx/compose/foundation/OverscrollEffect;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class AndroidEdgeEffectOverscrollEffect implements OverscrollEffect {
    public final OverscrollConfiguration a;
    public Offset b;
    public final EdgeEffect c;
    public final EdgeEffect d;
    public final EdgeEffect e;
    public final EdgeEffect f;
    public final List g;
    public final EdgeEffect h;
    public final EdgeEffect i;
    public final EdgeEffect j;
    public final EdgeEffect k;
    public int l;
    public final ParcelableSnapshotMutableIntState m;
    public final boolean n;
    public boolean o;
    public long p;
    public final Function1 q;
    public PointerId r;
    public final Modifier s;

    public AndroidEdgeEffectOverscrollEffect(Context context, OverscrollConfiguration overscrollConfiguration) {
        this.a = overscrollConfiguration;
        Api31Impl api31Impl = Api31Impl.a;
        EdgeEffect edgeEffectA = api31Impl.a(context, null);
        this.c = edgeEffectA;
        EdgeEffect edgeEffectA2 = api31Impl.a(context, null);
        this.d = edgeEffectA2;
        EdgeEffect edgeEffectA3 = api31Impl.a(context, null);
        this.e = edgeEffectA3;
        EdgeEffect edgeEffectA4 = api31Impl.a(context, null);
        this.f = edgeEffectA4;
        List listH = CollectionsKt.H(edgeEffectA3, edgeEffectA, edgeEffectA4, edgeEffectA2);
        this.g = listH;
        this.h = api31Impl.a(context, null);
        this.i = api31Impl.a(context, null);
        this.j = api31Impl.a(context, null);
        this.k = api31Impl.a(context, null);
        int size = listH.size();
        for (int i = 0; i < size; i++) {
            ((EdgeEffect) listH.get(i)).setColor(ColorKt.h(this.a.a));
        }
        this.l = -1;
        this.m = SnapshotIntStateKt.a(0);
        this.n = true;
        this.p = Size.b;
        this.s = OnRemeasuredModifierKt.a(SuspendingPointerInputFilterKt.a(AndroidOverscroll_androidKt.a, Unit.a, new AndroidEdgeEffectOverscrollEffect$effectModifier$1(this, null)), new Function1<IntSize, Unit>() { // from class: androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect$onNewSize$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                long j = ((IntSize) obj).a;
                long jC = IntSizeKt.c(j);
                AndroidEdgeEffectOverscrollEffect androidEdgeEffectOverscrollEffect = this.g;
                boolean zA = Size.a(jC, androidEdgeEffectOverscrollEffect.p);
                androidEdgeEffectOverscrollEffect.p = IntSizeKt.c(j);
                if (!zA) {
                    int i2 = (int) (j >> 32);
                    int i3 = (int) (j & 4294967295L);
                    androidEdgeEffectOverscrollEffect.c.setSize(i2, i3);
                    androidEdgeEffectOverscrollEffect.d.setSize(i2, i3);
                    androidEdgeEffectOverscrollEffect.e.setSize(i3, i2);
                    androidEdgeEffectOverscrollEffect.f.setSize(i3, i2);
                    androidEdgeEffectOverscrollEffect.h.setSize(i2, i3);
                    androidEdgeEffectOverscrollEffect.i.setSize(i2, i3);
                    androidEdgeEffectOverscrollEffect.j.setSize(i3, i2);
                    androidEdgeEffectOverscrollEffect.k.setSize(i3, i2);
                }
                if (!zA) {
                    androidEdgeEffectOverscrollEffect.i();
                    androidEdgeEffectOverscrollEffect.e();
                }
                return Unit.a;
            }
        }).K(new DrawOverscrollModifier(this, InspectableValueKt.a()));
    }

    @Override // androidx.compose.foundation.OverscrollEffect
    /* JADX INFO: renamed from: a, reason: from getter */
    public final Modifier getS() {
        return this.s;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0081  */
    /* JADX WARN: Code duplicated, block: B:45:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:72:0x013e  */
    /* JADX WARN: Code duplicated, block: B:74:0x0143  */
    /* JADX WARN: Code duplicated, block: B:76:0x014b  */
    /* JADX WARN: Code duplicated, block: B:77:0x014f  */
    /* JADX WARN: Code duplicated, block: B:79:0x0152 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:81:0x0156  */
    @Override // androidx.compose.foundation.OverscrollEffect
    public final long b(long j, int i, Function1 function1) {
        float fM;
        float fK;
        boolean z;
        boolean zIsFinished;
        boolean z2;
        boolean z3;
        if (Size.e(this.p)) {
            return ((Offset) function1.i(new Offset(j))).a;
        }
        boolean z4 = this.o;
        Api31Impl api31Impl = Api31Impl.a;
        EdgeEffect edgeEffect = this.d;
        EdgeEffect edgeEffect2 = this.c;
        EdgeEffect edgeEffect3 = this.f;
        EdgeEffect edgeEffect4 = this.e;
        if (!z4) {
            long jB = SizeKt.b(this.p);
            if (api31Impl.b(edgeEffect4) != 0.0f) {
                k(Offset.b, jB);
            }
            if (api31Impl.b(edgeEffect3) != 0.0f) {
                l(Offset.b, jB);
            }
            if (api31Impl.b(edgeEffect2) != 0.0f) {
                m(Offset.b, jB);
            }
            if (api31Impl.b(edgeEffect) != 0.0f) {
                j(Offset.b, jB);
            }
            this.o = true;
        }
        Offset offset = this.b;
        long jB2 = offset != null ? offset.a : SizeKt.b(this.p);
        if (Offset.e(j) == 0.0f) {
            fM = 0.0f;
        } else if (api31Impl.b(edgeEffect2) != 0.0f) {
            fM = m(j, jB2);
            if (api31Impl.b(edgeEffect2) == 0.0f) {
                edgeEffect2.onRelease();
            }
        } else if (api31Impl.b(edgeEffect) == 0.0f) {
            fM = 0.0f;
        } else {
            fM = j(j, jB2);
            if (api31Impl.b(edgeEffect) == 0.0f) {
                edgeEffect.onRelease();
            }
        }
        if (Offset.d(j) == 0.0f) {
            fK = 0.0f;
        } else if (api31Impl.b(edgeEffect4) != 0.0f) {
            fK = k(j, jB2);
            if (api31Impl.b(edgeEffect4) == 0.0f) {
                edgeEffect4.onRelease();
            }
        } else if (api31Impl.b(edgeEffect3) == 0.0f) {
            fK = 0.0f;
        } else {
            fK = l(j, jB2);
            if (api31Impl.b(edgeEffect3) == 0.0f) {
                edgeEffect3.onRelease();
            }
        }
        long jA = OffsetKt.a(fK, fM);
        if (!Offset.b(jA, Offset.b)) {
            i();
        }
        long jF = Offset.f(j, jA);
        long j2 = ((Offset) function1.i(new Offset(jF))).a;
        long jF2 = Offset.f(jF, j2);
        boolean z5 = true;
        if (i != 1) {
            z = false;
        } else {
            if (Offset.d(jF2) > 0.5f) {
                k(jF2, jB2);
            } else {
                if (Offset.d(jF2) < -0.5f) {
                    l(jF2, jB2);
                } else {
                    z2 = false;
                }
                if (Offset.e(jF2) > 0.5f) {
                    m(jF2, jB2);
                } else {
                    if (Offset.e(jF2) < -0.5f) {
                        j(jF2, jB2);
                    } else {
                        z3 = false;
                    }
                    if (!z2 || z3) {
                        z = true;
                    } else {
                        z = false;
                    }
                }
                z3 = true;
                if (z2) {
                }
                z = true;
            }
            z2 = true;
            if (Offset.e(jF2) > 0.5f) {
                m(jF2, jB2);
            } else {
                if (Offset.e(jF2) < -0.5f) {
                    j(jF2, jB2);
                } else {
                    z3 = false;
                }
                if (z2) {
                }
                z = true;
            }
            z3 = true;
            if (z2) {
            }
            z = true;
        }
        if (edgeEffect4.isFinished() || Offset.d(j) >= 0.0f) {
            zIsFinished = false;
        } else {
            EdgeEffectCompat.a(edgeEffect4, Offset.d(j));
            zIsFinished = edgeEffect4.isFinished();
        }
        if (!edgeEffect3.isFinished() && Offset.d(j) > 0.0f) {
            EdgeEffectCompat.a(edgeEffect3, Offset.d(j));
            zIsFinished = zIsFinished || edgeEffect3.isFinished();
        }
        if (!edgeEffect2.isFinished() && Offset.e(j) < 0.0f) {
            EdgeEffectCompat.a(edgeEffect2, Offset.e(j));
            zIsFinished = zIsFinished || edgeEffect2.isFinished();
        }
        if (!edgeEffect.isFinished() && Offset.e(j) > 0.0f) {
            EdgeEffectCompat.a(edgeEffect, Offset.e(j));
            zIsFinished = zIsFinished || edgeEffect.isFinished();
        }
        if (!zIsFinished && !z) {
            z5 = false;
        }
        if (z5) {
            i();
        }
        return Offset.g(jA, j2);
    }

    /* JADX WARN: Code duplicated, block: B:29:0x008c  */
    /* JADX WARN: Code duplicated, block: B:31:0x0094  */
    /* JADX WARN: Code duplicated, block: B:34:0x009f  */
    /* JADX WARN: Code duplicated, block: B:35:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:42:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:44:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x011a, code lost:
    
        if (r4 == r6) goto L55;
     */
    @Override // androidx.compose.foundation.OverscrollEffect
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(long r19, kotlin.jvm.functions.Function2 r21, kotlin.coroutines.Continuation r22) {
        /*
            Method dump skipped, instruction units count: 398
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.foundation.AndroidEdgeEffectOverscrollEffect.c(long, kotlin.jvm.functions.Function2, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // androidx.compose.foundation.OverscrollEffect
    public final boolean d() {
        List list = this.g;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (!(Api31Impl.a.b((EdgeEffect) list.get(i)) == 0.0f)) {
                return true;
            }
        }
        return false;
    }

    public final void e() {
        List list = this.g;
        int size = list.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            EdgeEffect edgeEffect = (EdgeEffect) list.get(i);
            edgeEffect.onRelease();
            z = edgeEffect.isFinished() || z;
        }
        if (z) {
            i();
        }
    }

    public final boolean f(LayoutNodeDrawScope layoutNodeDrawScope, EdgeEffect edgeEffect, Canvas canvas) {
        int iSave = canvas.save();
        canvas.rotate(180.0f);
        canvas.translate(-Size.d(this.p), (-Size.b(this.p)) + layoutNodeDrawScope.G0(this.a.b.d));
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    public final boolean g(LayoutNodeDrawScope layoutNodeDrawScope, EdgeEffect edgeEffect, Canvas canvas) {
        int iSave = canvas.save();
        canvas.rotate(270.0f);
        canvas.translate(-Size.b(this.p), layoutNodeDrawScope.G0(this.a.b.b(layoutNodeDrawScope.getLayoutDirection())));
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    public final boolean h(LayoutNodeDrawScope layoutNodeDrawScope, EdgeEffect edgeEffect, Canvas canvas) {
        int iSave = canvas.save();
        int iB = MathKt.b(Size.d(this.p));
        float fC = this.a.b.c(layoutNodeDrawScope.getLayoutDirection());
        canvas.rotate(90.0f);
        canvas.translate(0.0f, layoutNodeDrawScope.G0(fC) + (-iB));
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }

    public final void i() {
        if (this.n) {
            int i = this.l;
            ParcelableSnapshotMutableIntState parcelableSnapshotMutableIntState = this.m;
            if (i == parcelableSnapshotMutableIntState.f()) {
                parcelableSnapshotMutableIntState.m(parcelableSnapshotMutableIntState.f() + 1);
            }
        }
    }

    public final float j(long j, long j2) {
        float fD = Offset.d(j2) / Size.d(this.p);
        float f = -(Offset.e(j) / Size.b(this.p));
        float f2 = 1.0f - fD;
        Api31Impl api31Impl = Api31Impl.a;
        EdgeEffect edgeEffect = this.d;
        return api31Impl.b(edgeEffect) == 0.0f ? Size.b(this.p) * (-api31Impl.c(edgeEffect, f, f2)) : Offset.e(j);
    }

    public final float k(long j, long j2) {
        float fE = Offset.e(j2) / Size.b(this.p);
        float fD = Offset.d(j) / Size.d(this.p);
        float f = 1.0f - fE;
        Api31Impl api31Impl = Api31Impl.a;
        EdgeEffect edgeEffect = this.e;
        return api31Impl.b(edgeEffect) == 0.0f ? Size.d(this.p) * api31Impl.c(edgeEffect, fD, f) : Offset.d(j);
    }

    public final float l(long j, long j2) {
        float fE = Offset.e(j2) / Size.b(this.p);
        float f = -(Offset.d(j) / Size.d(this.p));
        Api31Impl api31Impl = Api31Impl.a;
        EdgeEffect edgeEffect = this.f;
        return api31Impl.b(edgeEffect) == 0.0f ? Size.d(this.p) * (-api31Impl.c(edgeEffect, f, fE)) : Offset.d(j);
    }

    public final float m(long j, long j2) {
        float fD = Offset.d(j2) / Size.d(this.p);
        float fE = Offset.e(j) / Size.b(this.p);
        Api31Impl api31Impl = Api31Impl.a;
        EdgeEffect edgeEffect = this.c;
        return api31Impl.b(edgeEffect) == 0.0f ? Size.b(this.p) * api31Impl.c(edgeEffect, fE, fD) : Offset.e(j);
    }
}
