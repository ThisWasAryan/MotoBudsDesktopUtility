package defpackage;

import androidx.appsearch.app.AppSearchSchema;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.node.LayoutNode$Companion$ErrorMeasurePolicy$1;
import java.util.Comparator;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d1 implements Comparator {
    public final /* synthetic */ int f;

    public /* synthetic */ d1(int i) {
        this.f = i;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f) {
            case 0:
                return ((AppSearchSchema.PropertyConfig) obj).a.f.compareTo(((AppSearchSchema.PropertyConfig) obj2).a.f);
            case 1:
                byte[] bArr = (byte[]) obj;
                byte[] bArr2 = (byte[]) obj2;
                if (bArr.length != bArr2.length) {
                    return bArr.length - bArr2.length;
                }
                for (int i = 0; i < bArr.length; i++) {
                    byte b = bArr[i];
                    byte b2 = bArr2[i];
                    if (b != b2) {
                        return b - b2;
                    }
                }
                return 0;
            case 2:
                Pair pair = (Pair) obj;
                Pair pair2 = (Pair) obj2;
                return (((Number) pair.g).intValue() - ((Number) pair.f).intValue()) - (((Number) pair2.g).intValue() - ((Number) pair2.f).intValue());
            default:
                LayoutNode layoutNode = (LayoutNode) obj;
                LayoutNode layoutNode2 = (LayoutNode) obj2;
                LayoutNode$Companion$ErrorMeasurePolicy$1 layoutNode$Companion$ErrorMeasurePolicy$1 = LayoutNode.P;
                float f = layoutNode.G.o.D;
                float f2 = layoutNode2.G.o.D;
                return f == f2 ? Intrinsics.b(layoutNode.A(), layoutNode2.A()) : Float.compare(f, f2);
        }
    }
}
