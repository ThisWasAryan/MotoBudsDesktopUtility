package androidx.compose.runtime;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.node.LayoutNode;
import defpackage.j;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002¨\u0006\u0003"}, d2 = {"Landroidx/compose/runtime/AbstractApplier;", "T", "Landroidx/compose/runtime/Applier;", "runtime_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public abstract class AbstractApplier<T> implements Applier<T> {
    public final Object a;
    public final ArrayList b = new ArrayList();
    public Object c;

    public AbstractApplier(LayoutNode layoutNode) {
        this.a = layoutNode;
        this.c = layoutNode;
    }

    @Override // androidx.compose.runtime.Applier
    public final void b(Object obj) {
        this.b.add(this.c);
        this.c = obj;
    }

    @Override // androidx.compose.runtime.Applier
    public final void e() {
        ArrayList arrayList = this.b;
        if (arrayList.isEmpty()) {
            j.m("empty stack");
        } else {
            this.c = arrayList.remove(arrayList.size() - 1);
        }
    }

    @Override // androidx.compose.runtime.Applier
    /* JADX INFO: renamed from: g, reason: from getter */
    public final Object getC() {
        return this.c;
    }

    public final void h() {
        this.b.clear();
        this.c = this.a;
        i();
    }

    public abstract void i();
}
