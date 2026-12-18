package androidx.window.embedding;

import android.util.ArrayMap;
import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "activityStacks", "", "Landroidx/window/extensions/embedding/ActivityStack;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
final class OverlayControllerImpl$consumer$1 extends Lambda implements Function1<List<? extends androidx.window.extensions.embedding.ActivityStack>, Unit> {
    public final /* synthetic */ OverlayControllerImpl g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OverlayControllerImpl$consumer$1(OverlayControllerImpl overlayControllerImpl) {
        super(1);
        this.g = overlayControllerImpl;
    }

    public final void b(List list) {
        list.getClass();
        OverlayControllerImpl overlayControllerImpl = this.g;
        ReentrantLock reentrantLock = overlayControllerImpl.b;
        reentrantLock.lock();
        try {
            ArrayMap arrayMap = overlayControllerImpl.e;
            Set setKeySet = arrayMap.keySet();
            setKeySet.getClass();
            arrayMap.clear();
            List<androidx.window.extensions.embedding.ActivityStack> listB = OverlayControllerImpl.b(list);
            ArrayList arrayList = new ArrayList(CollectionsKt.o(listB, 10));
            for (androidx.window.extensions.embedding.ActivityStack activityStack : listB) {
                String tag = activityStack.getTag();
                tag.getClass();
                arrayList.add(new Pair(tag, activityStack));
            }
            MapsKt.k(arrayMap, arrayList);
            overlayControllerImpl.a(setKeySet);
        } finally {
            reentrantLock.unlock();
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object i(Object obj) {
        b((List) obj);
        return Unit.a;
    }
}
