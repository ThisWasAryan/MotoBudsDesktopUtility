package androidx.compose.runtime;

import androidx.collection.MutableScatterSet;
import androidx.collection.ScatterSetKt;
import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.l;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"runtime_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ComposerKt {
    public static final OpaqueKey a = new OpaqueKey("provider");
    public static final OpaqueKey b = new OpaqueKey("provider");
    public static final OpaqueKey c = new OpaqueKey("compositionLocalMap");
    public static final OpaqueKey d = new OpaqueKey("providers");
    public static final OpaqueKey e = new OpaqueKey("reference");
    public static final a f = new a();

    public static final void a(ArrayList arrayList, int i, int i2) {
        int iE = e(i, arrayList);
        if (iE < 0) {
            iE = -(iE + 1);
        }
        while (iE < arrayList.size() && ((Invalidation) arrayList.get(iE)).b < i2) {
            arrayList.remove(iE);
        }
    }

    public static final void b(SlotReader slotReader, ArrayList arrayList, int i) {
        int[] iArr = slotReader.b;
        if (SlotTableKt.d(iArr, i)) {
            arrayList.add(slotReader.i(i));
            return;
        }
        int i2 = iArr[(i * 5) + 3] + i;
        for (int i3 = i + 1; i3 < i2; i3 += iArr[(i3 * 5) + 3]) {
            b(slotReader, arrayList, i3);
        }
    }

    public static final void c(String str) {
        throw new ComposeRuntimeError(l.k("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (", str, "). Please report to Google or use https://goo.gle/compose-feedback"));
    }

    public static final void d(SlotWriter slotWriter, RememberManager rememberManager) {
        int i = slotWriter.r;
        int i2 = slotWriter.s;
        while (i < i2) {
            Object objX = slotWriter.x(i);
            if (objX instanceof ComposeNodeLifecycleCallback) {
                ((CompositionImpl.RememberEventDispatcher) rememberManager).c.add((ComposeNodeLifecycleCallback) objX);
            }
            int iG = slotWriter.G(slotWriter.b, slotWriter.n(i));
            int i3 = i + 1;
            int iF = slotWriter.f(slotWriter.b, slotWriter.n(i3));
            for (int i4 = iG; i4 < iF; i4++) {
                int i5 = i4 - iG;
                Object obj = slotWriter.c[slotWriter.g(i4)];
                boolean z = obj instanceof RememberObserverHolder;
                Composer$Companion$Empty$1 composer$Companion$Empty$1 = Composer.Companion.a;
                if (z) {
                    RememberObserver rememberObserver = ((RememberObserverHolder) obj).a;
                    if (rememberObserver instanceof ReusableRememberObserver) {
                        continue;
                    } else {
                        if (obj != slotWriter.D(i, i5, composer$Companion$Empty$1)) {
                            c("Slot table is out of sync");
                            throw null;
                        }
                        ((CompositionImpl.RememberEventDispatcher) rememberManager).c(rememberObserver);
                    }
                } else if (!(obj instanceof RecomposeScopeImpl)) {
                    continue;
                } else {
                    if (obj != slotWriter.D(i, i5, composer$Companion$Empty$1)) {
                        c("Slot table is out of sync");
                        throw null;
                    }
                    RecomposeScopeImpl recomposeScopeImpl = (RecomposeScopeImpl) obj;
                    RecomposeScopeOwner recomposeScopeOwner = recomposeScopeImpl.b;
                    if (recomposeScopeOwner != null) {
                        recomposeScopeOwner.e();
                    }
                    recomposeScopeImpl.b = null;
                    recomposeScopeImpl.f = null;
                    recomposeScopeImpl.g = null;
                }
            }
            i = i3;
        }
    }

    public static final int e(int i, List list) {
        int size = list.size() - 1;
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) >>> 1;
            int iB = Intrinsics.b(((Invalidation) list.get(i3)).b, i);
            if (iB < 0) {
                i2 = i3 + 1;
            } else {
                if (iB <= 0) {
                    return i3;
                }
                size = i3 - 1;
            }
        }
        return -(i2 + 1);
    }

    public static final void f(SlotWriter slotWriter, RememberManager rememberManager) {
        int iF = slotWriter.f(slotWriter.b, slotWriter.n(slotWriter.r));
        int[] iArr = slotWriter.b;
        int i = slotWriter.r;
        SlotWriter$groupSlots$1 slotWriter$groupSlots$1 = new SlotWriter$groupSlots$1(iF, slotWriter.f(iArr, slotWriter.n(slotWriter.o(i) + i)), slotWriter);
        while (slotWriter$groupSlots$1.hasNext()) {
            Object next = slotWriter$groupSlots$1.next();
            if (next instanceof ComposeNodeLifecycleCallback) {
                ComposeNodeLifecycleCallback composeNodeLifecycleCallback = (ComposeNodeLifecycleCallback) next;
                CompositionImpl.RememberEventDispatcher rememberEventDispatcher = (CompositionImpl.RememberEventDispatcher) rememberManager;
                MutableScatterSet mutableScatterSet = rememberEventDispatcher.e;
                if (mutableScatterSet == null) {
                    int i2 = ScatterSetKt.a;
                    mutableScatterSet = new MutableScatterSet();
                    rememberEventDispatcher.e = mutableScatterSet;
                }
                mutableScatterSet.b[mutableScatterSet.e(composeNodeLifecycleCallback)] = composeNodeLifecycleCallback;
                rememberEventDispatcher.c.add(composeNodeLifecycleCallback);
            }
            if (next instanceof RememberObserverHolder) {
                ((CompositionImpl.RememberEventDispatcher) rememberManager).c(((RememberObserverHolder) next).a);
            }
            if (next instanceof RecomposeScopeImpl) {
                RecomposeScopeImpl recomposeScopeImpl = (RecomposeScopeImpl) next;
                RecomposeScopeOwner recomposeScopeOwner = recomposeScopeImpl.b;
                if (recomposeScopeOwner != null) {
                    recomposeScopeOwner.e();
                }
                recomposeScopeImpl.b = null;
                recomposeScopeImpl.f = null;
                recomposeScopeImpl.g = null;
            }
        }
        slotWriter.A();
    }

    public static final void g(boolean z) {
        if (z) {
            return;
        }
        c("Check failed");
        throw null;
    }
}
