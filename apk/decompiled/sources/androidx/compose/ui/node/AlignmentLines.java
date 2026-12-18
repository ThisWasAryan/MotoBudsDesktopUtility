package androidx.compose.ui.node;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.layout.AlignmentLine;
import androidx.compose.ui.layout.AlignmentLineKt;
import androidx.compose.ui.layout.HorizontalAlignmentLine;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b0\u0018\u00002\u00020\u0001\u0082\u0001\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Landroidx/compose/ui/node/AlignmentLines;", "", "Landroidx/compose/ui/node/LayoutNodeAlignmentLines;", "Landroidx/compose/ui/node/LookaheadAlignmentLines;", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
public abstract class AlignmentLines {
    public final AlignmentLinesOwner a;
    public boolean c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public AlignmentLinesOwner h;
    public boolean b = true;
    public final HashMap i = new HashMap();

    public AlignmentLines(AlignmentLinesOwner alignmentLinesOwner) {
        this.a = alignmentLinesOwner;
    }

    public static final void a(AlignmentLines alignmentLines, AlignmentLine alignmentLine, int i, NodeCoordinator nodeCoordinator) {
        HashMap map = alignmentLines.i;
        float f = i;
        long jA = OffsetKt.a(f, f);
        while (true) {
            jA = alignmentLines.b(nodeCoordinator, jA);
            nodeCoordinator = nodeCoordinator.p;
            nodeCoordinator.getClass();
            if (nodeCoordinator.equals(alignmentLines.a.i())) {
                break;
            } else if (alignmentLines.c(nodeCoordinator).containsKey(alignmentLine)) {
                float fD = alignmentLines.d(nodeCoordinator, alignmentLine);
                jA = OffsetKt.a(fD, fD);
            }
        }
        int iB = alignmentLine instanceof HorizontalAlignmentLine ? MathKt.b(Offset.e(jA)) : MathKt.b(Offset.d(jA));
        if (map.containsKey(alignmentLine)) {
            int iIntValue = ((Number) MapsKt.c(alignmentLine, map)).intValue();
            HorizontalAlignmentLine horizontalAlignmentLine = AlignmentLineKt.a;
            iB = ((Number) alignmentLine.a.invoke(Integer.valueOf(iIntValue), Integer.valueOf(iB))).intValue();
        }
        map.put(alignmentLine, Integer.valueOf(iB));
    }

    public abstract long b(NodeCoordinator nodeCoordinator, long j);

    public abstract Map c(NodeCoordinator nodeCoordinator);

    public abstract int d(NodeCoordinator nodeCoordinator, AlignmentLine alignmentLine);

    public final boolean e() {
        return this.c || this.e || this.f || this.g;
    }

    public final boolean f() {
        i();
        return this.h != null;
    }

    public final void g() {
        this.b = true;
        AlignmentLinesOwner alignmentLinesOwner = this.a;
        AlignmentLinesOwner alignmentLinesOwnerM = alignmentLinesOwner.m();
        if (alignmentLinesOwnerM == null) {
            return;
        }
        if (this.c) {
            alignmentLinesOwnerM.M();
        } else if (this.e || this.d) {
            alignmentLinesOwnerM.requestLayout();
        }
        if (this.f) {
            alignmentLinesOwner.M();
        }
        if (this.g) {
            alignmentLinesOwner.requestLayout();
        }
        alignmentLinesOwnerM.g().g();
    }

    public final void h() {
        HashMap map = this.i;
        map.clear();
        Function1<AlignmentLinesOwner, Unit> function1 = new Function1<AlignmentLinesOwner, Unit>() { // from class: androidx.compose.ui.node.AlignmentLines$recalculate$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                AlignmentLines alignmentLines;
                AlignmentLinesOwner alignmentLinesOwner = (AlignmentLinesOwner) obj;
                if (alignmentLinesOwner.E()) {
                    if (alignmentLinesOwner.g().b) {
                        alignmentLinesOwner.C();
                    }
                    Iterator it = alignmentLinesOwner.g().i.entrySet().iterator();
                    while (true) {
                        boolean zHasNext = it.hasNext();
                        alignmentLines = this.g;
                        if (!zHasNext) {
                            break;
                        }
                        Map.Entry entry = (Map.Entry) it.next();
                        AlignmentLines.a(alignmentLines, (AlignmentLine) entry.getKey(), ((Number) entry.getValue()).intValue(), alignmentLinesOwner.i());
                    }
                    NodeCoordinator nodeCoordinator = alignmentLinesOwner.i().p;
                    nodeCoordinator.getClass();
                    while (!nodeCoordinator.equals(alignmentLines.a.i())) {
                        for (AlignmentLine alignmentLine : alignmentLines.c(nodeCoordinator).keySet()) {
                            AlignmentLines.a(alignmentLines, alignmentLine, alignmentLines.d(nodeCoordinator, alignmentLine), nodeCoordinator);
                        }
                        nodeCoordinator = nodeCoordinator.p;
                        nodeCoordinator.getClass();
                    }
                }
                return Unit.a;
            }
        };
        AlignmentLinesOwner alignmentLinesOwner = this.a;
        alignmentLinesOwner.K(function1);
        map.putAll(c(alignmentLinesOwner.i()));
        this.b = false;
    }

    public final void i() {
        AlignmentLines alignmentLinesG;
        AlignmentLines alignmentLinesG2;
        boolean zE = e();
        AlignmentLinesOwner alignmentLinesOwner = this.a;
        if (!zE) {
            AlignmentLinesOwner alignmentLinesOwnerM = alignmentLinesOwner.m();
            if (alignmentLinesOwnerM == null) {
                return;
            }
            alignmentLinesOwner = alignmentLinesOwnerM.g().h;
            if (alignmentLinesOwner == null || !alignmentLinesOwner.g().e()) {
                AlignmentLinesOwner alignmentLinesOwner2 = this.h;
                if (alignmentLinesOwner2 == null || alignmentLinesOwner2.g().e()) {
                    return;
                }
                AlignmentLinesOwner alignmentLinesOwnerM2 = alignmentLinesOwner2.m();
                if (alignmentLinesOwnerM2 != null && (alignmentLinesG2 = alignmentLinesOwnerM2.g()) != null) {
                    alignmentLinesG2.i();
                }
                AlignmentLinesOwner alignmentLinesOwnerM3 = alignmentLinesOwner2.m();
                alignmentLinesOwner = (alignmentLinesOwnerM3 == null || (alignmentLinesG = alignmentLinesOwnerM3.g()) == null) ? null : alignmentLinesG.h;
            }
        }
        this.h = alignmentLinesOwner;
    }
}
