package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.e3;
import defpackage.h9;
import defpackage.j;
import defpackage.y5;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.collections.builders.MapBuilder;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/text/selection/MultiSelectionLayout;", "Landroidx/compose/foundation/text/selection/SelectionLayout;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
final class MultiSelectionLayout implements SelectionLayout {
    public final Map a;
    public final List b;
    public final int c;
    public final int d;
    public final boolean e;
    public final Selection f;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[CrossStatus.values().length];
            try {
                iArr[2] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[0] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public MultiSelectionLayout(Map map, List list, int i, int i2, boolean z, Selection selection) {
        this.a = map;
        this.b = list;
        this.c = i;
        this.d = i2;
        this.e = z;
        this.f = selection;
        if (list.size() > 1) {
            return;
        }
        y5.k("MultiSelectionLayout requires an infoList size greater than 1, was ", list.size(), 46);
        throw null;
    }

    public static void n(MapBuilder mapBuilder, Selection selection, SelectableInfo selectableInfo, int i, int i2) {
        Selection selection2;
        if (selection.c) {
            selection2 = new Selection(selectableInfo.a(i2), selectableInfo.a(i), i2 > i);
        } else {
            selection2 = new Selection(selectableInfo.a(i), selectableInfo.a(i2), i > i2);
        }
        if (i <= i2) {
            mapBuilder.put(Long.valueOf(selectableInfo.a), selection2);
        } else {
            h9.t(selection2, "minOffset should be less than or equal to maxOffset: ");
        }
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public final int a() {
        return this.b.size();
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getE() {
        return this.e;
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    /* JADX INFO: renamed from: c */
    public final SelectableInfo getE() {
        return this.e ? l() : i();
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    /* JADX INFO: renamed from: d, reason: from getter */
    public final Selection getF() {
        return this.f;
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public final SelectableInfo e() {
        return j() == CrossStatus.f ? i() : l();
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public final Map f(final Selection selection) {
        Selection.AnchorInfo anchorInfo = selection.a;
        boolean z = selection.c;
        long j = anchorInfo.c;
        int i = anchorInfo.b;
        Selection.AnchorInfo anchorInfo2 = selection.b;
        long j2 = anchorInfo2.c;
        int i2 = anchorInfo2.b;
        if (j == j2) {
            if ((z && i >= i2) || (!z && i <= i2)) {
                return MapsKt.f(new Pair(Long.valueOf(j), selection));
            }
            h9.t(selection, "unexpectedly miss-crossed selection: ");
            return null;
        }
        final MapBuilder mapBuilder = new MapBuilder();
        n(mapBuilder, selection, e(), (z ? anchorInfo2 : anchorInfo).b, e().f.a.a.f.length());
        k(new Function1<SelectableInfo, Unit>(this) { // from class: androidx.compose.foundation.text.selection.MultiSelectionLayout$createSubSelections$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object i(Object obj) {
                SelectableInfo selectableInfo = (SelectableInfo) obj;
                MultiSelectionLayout.n(mapBuilder, selection, selectableInfo, 0, selectableInfo.f.a.a.f.length());
                return Unit.a;
            }
        });
        if (!z) {
            anchorInfo = anchorInfo2;
        }
        n(mapBuilder, selection, j() == CrossStatus.f ? l() : i(), 0, anchorInfo.b);
        return mapBuilder.b();
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public final boolean g(SelectionLayout selectionLayout) {
        if (this.f != null && selectionLayout != null && (selectionLayout instanceof MultiSelectionLayout)) {
            MultiSelectionLayout multiSelectionLayout = (MultiSelectionLayout) selectionLayout;
            List list = multiSelectionLayout.b;
            if (this.e == multiSelectionLayout.e && this.c == multiSelectionLayout.c && this.d == multiSelectionLayout.d) {
                List list2 = this.b;
                if (list2.size() == list.size()) {
                    int size = list2.size();
                    for (int i = 0; i < size; i++) {
                        SelectableInfo selectableInfo = (SelectableInfo) list2.get(i);
                        SelectableInfo selectableInfo2 = (SelectableInfo) list.get(i);
                        if (selectableInfo.a != selectableInfo2.a || selectableInfo.c != selectableInfo2.c || selectableInfo.d != selectableInfo2.d) {
                            return true;
                        }
                    }
                    return false;
                }
            }
        }
        return true;
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    /* JADX INFO: renamed from: h, reason: from getter */
    public final int getD() {
        return this.d;
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public final SelectableInfo i() {
        return (SelectableInfo) this.b.get(p(this.d, false));
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public final CrossStatus j() {
        int i = this.c;
        int i2 = this.d;
        if (i < i2) {
            return CrossStatus.g;
        }
        if (i > i2) {
            return CrossStatus.f;
        }
        return ((SelectableInfo) this.b.get(i / 2)).b();
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public final void k(Function1 function1) {
        int iO = o(e().a);
        int iO2 = o((j() == CrossStatus.f ? l() : i()).a);
        int i = iO + 1;
        if (i >= iO2) {
            return;
        }
        while (i < iO2) {
            function1.i(this.b.get(i));
            i++;
        }
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    public final SelectableInfo l() {
        return (SelectableInfo) this.b.get(p(this.c, true));
    }

    @Override // androidx.compose.foundation.text.selection.SelectionLayout
    /* JADX INFO: renamed from: m, reason: from getter */
    public final int getC() {
        return this.c;
    }

    public final int o(long j) {
        Object obj = this.a.get(Long.valueOf(j));
        if (obj != null) {
            return ((Number) obj).intValue();
        }
        j.v(e3.f(j, "Invalid selectableId: "));
        return 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int p(int i, boolean z) {
        int iOrdinal = j().ordinal();
        boolean z2 = z;
        if (iOrdinal == 0) {
            z2 = !z ? 1 : 0;
        } else if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                y5.d();
                return 0;
            }
        }
        return (i - (!z2)) / 2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MultiSelectionLayout(isStartHandle=");
        sb.append(this.e);
        sb.append(", startPosition=");
        boolean z = true;
        sb.append((this.c + 1) / 2.0f);
        sb.append(", endPosition=");
        sb.append((this.d + 1) / 2.0f);
        sb.append(", crossed=");
        sb.append(j());
        sb.append(", infos=");
        StringBuilder sb2 = new StringBuilder("[\n\t");
        List list = this.b;
        int size = list.size();
        int i = 0;
        while (i < size) {
            SelectableInfo selectableInfo = (SelectableInfo) list.get(i);
            if (z) {
                z = false;
            } else {
                sb2.append(",\n\t");
            }
            StringBuilder sb3 = new StringBuilder();
            i++;
            sb3.append(i);
            sb3.append(" -> ");
            sb3.append(selectableInfo);
            sb2.append(sb3.toString());
        }
        sb2.append("\n]");
        sb.append(sb2.toString());
        sb.append(')');
        return sb.toString();
    }
}
