package androidx.compose.ui.focus;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.collection.MutableVector;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.compose.ui.node.DelegatableNodeKt;
import defpackage.j;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/compose/ui/focus/FocusTransactionManager;", "", "ui_release"}, k = 1, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class FocusTransactionManager {
    public final LinkedHashMap a = new LinkedHashMap();
    public final MutableVector b = new MutableVector(new Function0[16]);
    public boolean c;

    public static final void a(FocusTransactionManager focusTransactionManager) {
        MutableVector mutableVector = focusTransactionManager.b;
        int i = mutableVector.h;
        if (i > 0) {
            Object[] objArr = mutableVector.f;
            int i2 = 0;
            do {
                ((Function0) objArr[i2]).invoke();
                i2++;
            } while (i2 < i);
        }
        mutableVector.h();
        focusTransactionManager.a.clear();
        focusTransactionManager.c = false;
    }

    public static final void b(FocusTransactionManager focusTransactionManager) {
        LinkedHashMap linkedHashMap = focusTransactionManager.a;
        for (FocusTargetNode focusTargetNode : linkedHashMap.keySet()) {
            focusTargetNode.getClass();
            FocusStateImpl focusStateImpl = (FocusStateImpl) DelegatableNodeKt.f(focusTargetNode).getFocusOwner().h().a.get(focusTargetNode);
            if (focusStateImpl == null) {
                j.m("committing a node that was not updated in the current transaction");
                return;
            }
            focusTargetNode.u = focusStateImpl;
        }
        linkedHashMap.clear();
        focusTransactionManager.c = false;
    }
}
