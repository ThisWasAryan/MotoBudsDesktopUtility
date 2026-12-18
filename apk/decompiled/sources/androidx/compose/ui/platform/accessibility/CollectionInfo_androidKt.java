package androidx.compose.ui.platform.accessibility;

import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.semantics.CollectionInfo;
import androidx.compose.ui.semantics.CollectionItemInfo;
import androidx.compose.ui.semantics.SemanticsNode;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import defpackage.y5;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"ui_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class CollectionInfo_androidKt {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [kotlin.collections.EmptyList] */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.util.ArrayList] */
    public static final boolean a(ArrayList arrayList) {
        ?? arrayList2;
        long j;
        if (arrayList.size() >= 2) {
            if (arrayList.size() == 0 || arrayList.size() == 1) {
                arrayList2 = EmptyList.f;
            } else {
                arrayList2 = new ArrayList();
                Object obj = arrayList.get(0);
                int size = arrayList.size() - 1;
                int i = 0;
                while (i < size) {
                    i++;
                    Object obj2 = arrayList.get(i);
                    SemanticsNode semanticsNode = (SemanticsNode) obj2;
                    SemanticsNode semanticsNode2 = (SemanticsNode) obj;
                    arrayList2.add(new Offset(OffsetKt.a(Math.abs(Offset.d(semanticsNode2.e().c()) - Offset.d(semanticsNode.e().c())), Math.abs(Offset.e(semanticsNode2.e().c()) - Offset.e(semanticsNode.e().c())))));
                    obj = obj2;
                }
            }
            if (arrayList2.size() == 1) {
                j = ((Offset) CollectionsKt.w(arrayList2)).a;
            } else {
                if (arrayList2.isEmpty()) {
                    y5.s("Empty collection can't be reduced.");
                    return false;
                }
                Object objW = CollectionsKt.w(arrayList2);
                int size2 = arrayList2.size() - 1;
                if (1 <= size2) {
                    int i2 = 1;
                    while (true) {
                        objW = new Offset(Offset.g(((Offset) objW).a, ((Offset) arrayList2.get(i2)).a));
                        if (i2 == size2) {
                            break;
                        }
                        i2++;
                    }
                }
                j = ((Offset) objW).a;
            }
            if (Offset.e(j) >= Offset.d(j)) {
                return false;
            }
        }
        return true;
    }

    public static final void b(AccessibilityNodeInfoCompat accessibilityNodeInfoCompat, SemanticsNode semanticsNode) {
        Object obj = semanticsNode.h().f.get(SemanticsProperties.g);
        if (obj == null) {
            obj = null;
        }
        if (((CollectionItemInfo) obj) != null) {
            accessibilityNodeInfoCompat.l(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.a(((Boolean) semanticsNode.h().e(SemanticsProperties.A, CollectionInfo_androidKt$toAccessibilityCollectionItemInfo$1.g)).booleanValue(), 0, 0, 0, 0));
        }
        SemanticsNode semanticsNodeI = semanticsNode.i();
        if (semanticsNodeI == null) {
            return;
        }
        Object obj2 = semanticsNodeI.h().f.get(SemanticsProperties.e);
        if (obj2 == null) {
            obj2 = null;
        }
        if (obj2 != null) {
            Object obj3 = semanticsNodeI.h().f.get(SemanticsProperties.f);
            CollectionInfo collectionInfo = (CollectionInfo) (obj3 != null ? obj3 : null);
            if (collectionInfo == null || (collectionInfo.a >= 0 && collectionInfo.b >= 0)) {
                if (semanticsNode.h().f.containsKey(SemanticsProperties.A)) {
                    ArrayList arrayList = new ArrayList();
                    List listG = semanticsNodeI.g(false, true);
                    int size = listG.size();
                    int i = 0;
                    for (int i2 = 0; i2 < size; i2++) {
                        SemanticsNode semanticsNode2 = (SemanticsNode) listG.get(i2);
                        if (semanticsNode2.h().f.containsKey(SemanticsProperties.A)) {
                            arrayList.add(semanticsNode2);
                            if (semanticsNode2.c.A() < semanticsNode.c.A()) {
                                i++;
                            }
                        }
                    }
                    if (arrayList.isEmpty()) {
                        return;
                    }
                    boolean zA = a(arrayList);
                    accessibilityNodeInfoCompat.l(AccessibilityNodeInfoCompat.CollectionItemInfoCompat.a(((Boolean) semanticsNode.h().e(SemanticsProperties.A, CollectionInfo_androidKt$setCollectionItemInfo$itemInfo$1.g)).booleanValue(), zA ? 0 : i, 1, zA ? i : 0, 1));
                }
            }
        }
    }
}
