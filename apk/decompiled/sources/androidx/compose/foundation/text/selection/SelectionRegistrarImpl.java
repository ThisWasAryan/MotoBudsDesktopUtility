package androidx.compose.foundation.text.selection;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.StructuralEqualityPolicy;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.runtime.saveable.SaverKt;
import androidx.compose.runtime.saveable.SaverKt$Saver$1;
import androidx.compose.ui.layout.LayoutCoordinates;
import defpackage.h9;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyMap;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/foundation/text/selection/SelectionRegistrarImpl;", "Landroidx/compose/foundation/text/selection/SelectionRegistrar;", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class SelectionRegistrarImpl implements SelectionRegistrar {
    public static final /* synthetic */ int f = 0;
    public boolean a;
    public final AtomicLong d;
    public final ArrayList b = new ArrayList();
    public final LinkedHashMap c = new LinkedHashMap();
    public final ParcelableSnapshotMutableState e = SnapshotStateKt.e(EmptyMap.f, StructuralEqualityPolicy.a);

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/foundation/text/selection/SelectionRegistrarImpl$Companion;", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    static {
        SaverKt$Saver$1 saverKt$Saver$1 = SaverKt.a;
        new SaverKt$Saver$1(SelectionRegistrarImpl$Companion$Saver$2.g, SelectionRegistrarImpl$Companion$Saver$1.g);
    }

    public SelectionRegistrarImpl(long j) {
        this.d = new AtomicLong(j);
    }

    @Override // androidx.compose.foundation.text.selection.SelectionRegistrar
    public final long a() {
        AtomicLong atomicLong = this.d;
        long andIncrement = atomicLong.getAndIncrement();
        while (andIncrement == 0) {
            andIncrement = atomicLong.getAndIncrement();
        }
        return andIncrement;
    }

    @Override // androidx.compose.foundation.text.selection.SelectionRegistrar
    public final Map c() {
        return (Map) this.e.getF();
    }

    @Override // androidx.compose.foundation.text.selection.SelectionRegistrar
    public final Selectable d(MultiWidgetSelectionDelegate multiWidgetSelectionDelegate) {
        long j = multiWidgetSelectionDelegate.a;
        if (j == 0) {
            throw new IllegalArgumentException(("The selectable contains an invalid id: " + j).toString());
        }
        Long lValueOf = Long.valueOf(j);
        LinkedHashMap linkedHashMap = this.c;
        if (linkedHashMap.containsKey(lValueOf)) {
            h9.j(multiWidgetSelectionDelegate, ".selectableId has already subscribed.", "Another selectable with the id: ");
            return null;
        }
        linkedHashMap.put(Long.valueOf(j), multiWidgetSelectionDelegate);
        this.b.add(multiWidgetSelectionDelegate);
        this.a = false;
        return multiWidgetSelectionDelegate;
    }

    @Override // androidx.compose.foundation.text.selection.SelectionRegistrar
    public final void e(long j) {
        this.a = false;
    }

    @Override // androidx.compose.foundation.text.selection.SelectionRegistrar
    public final void g(Selectable selectable) {
        Long lValueOf = Long.valueOf(selectable.getA());
        LinkedHashMap linkedHashMap = this.c;
        if (linkedHashMap.containsKey(lValueOf)) {
            this.b.remove(selectable);
            linkedHashMap.remove(Long.valueOf(selectable.getA()));
        }
    }

    @Override // androidx.compose.foundation.text.selection.SelectionRegistrar
    public final boolean h(LayoutCoordinates layoutCoordinates, long j, long j2, SelectionAdjustment selectionAdjustment, boolean z) {
        return true;
    }

    public final ArrayList i(LayoutCoordinates layoutCoordinates) {
        boolean z = this.a;
        ArrayList arrayList = this.b;
        if (!z) {
            final SelectionRegistrarImpl$sort$1 selectionRegistrarImpl$sort$1 = new SelectionRegistrarImpl$sort$1(layoutCoordinates);
            CollectionsKt.Z(arrayList, new Comparator() { // from class: androidx.compose.foundation.text.selection.b
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    int i = SelectionRegistrarImpl.f;
                    return ((Number) ((SelectionRegistrarImpl$sort$1) selectionRegistrarImpl$sort$1).invoke(obj, obj2)).intValue();
                }
            });
            this.a = true;
        }
        return arrayList;
    }

    @Override // androidx.compose.foundation.text.selection.SelectionRegistrar
    public final void b() {
    }

    @Override // androidx.compose.foundation.text.selection.SelectionRegistrar
    public final void f(LayoutCoordinates layoutCoordinates, long j, SelectionAdjustment selectionAdjustment, boolean z) {
    }
}
