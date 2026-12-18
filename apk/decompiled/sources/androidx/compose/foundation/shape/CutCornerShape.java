package androidx.compose.foundation.shape;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.geometry.SizeKt;
import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/shape/CutCornerShape;", "Landroidx/compose/foundation/shape/CornerBasedShape;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public final class CutCornerShape extends CornerBasedShape {
    @Override // androidx.compose.foundation.shape.CornerBasedShape
    public final CornerBasedShape b(CornerSize cornerSize, CornerSize cornerSize2, CornerSize cornerSize3, CornerSize cornerSize4) {
        return new CutCornerShape(cornerSize, cornerSize2, cornerSize3, cornerSize4);
    }

    @Override // androidx.compose.foundation.shape.CornerBasedShape
    public final Outline d(long j, float f, float f2, float f3, float f4, LayoutDirection layoutDirection) {
        if (f + f2 + f4 + f3 == 0.0f) {
            return new Outline.Rectangle(SizeKt.c(j));
        }
        AndroidPath androidPathA = AndroidPath_androidKt.a();
        LayoutDirection layoutDirection2 = LayoutDirection.f;
        float f5 = layoutDirection == layoutDirection2 ? f : f2;
        androidPathA.a(0.0f, f5);
        androidPathA.c(f5, 0.0f);
        if (layoutDirection == layoutDirection2) {
            f = f2;
        }
        androidPathA.c(Size.d(j) - f, 0.0f);
        androidPathA.c(Size.d(j), f);
        float f6 = layoutDirection == layoutDirection2 ? f3 : f4;
        androidPathA.c(Size.d(j), Size.b(j) - f6);
        androidPathA.c(Size.d(j) - f6, Size.b(j));
        if (layoutDirection == layoutDirection2) {
            f3 = f4;
        }
        androidPathA.c(f3, Size.b(j));
        androidPathA.c(0.0f, Size.b(j) - f3);
        androidPathA.close();
        return new Outline.Generic(androidPathA);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CutCornerShape)) {
            return false;
        }
        CutCornerShape cutCornerShape = (CutCornerShape) obj;
        return Intrinsics.a(this.a, cutCornerShape.a) && Intrinsics.a(this.b, cutCornerShape.b) && Intrinsics.a(this.c, cutCornerShape.c) && Intrinsics.a(this.d, cutCornerShape.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "CutCornerShape(topStart = " + this.a + ", topEnd = " + this.b + ", bottomEnd = " + this.c + ", bottomStart = " + this.d + ')';
    }
}
