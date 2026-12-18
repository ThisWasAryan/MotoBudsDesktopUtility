package androidx.window.embedding;

import android.util.ArrayMap;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.window.RequiresWindowSdkExtension;
import androidx.window.WindowSdkExtensions;
import androidx.window.WindowSdkExtensionsDecorator;
import androidx.window.extensions.embedding.ActivityEmbeddingComponent;
import defpackage.e1;
import defpackage.za;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\b\u0011\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Landroidx/window/embedding/OverlayControllerImpl;", "", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
@RequiresWindowSdkExtension
@SourceDebugExtension
public class OverlayControllerImpl {
    public final ActivityEmbeddingComponent a;
    public final ReentrantLock b = new ReentrantLock();
    public final ArrayMap c = new ArrayMap();
    public final ArrayMap d = new ArrayMap();
    public final ArrayMap e = new ArrayMap();

    public OverlayControllerImpl(ActivityEmbeddingComponent activityEmbeddingComponent, EmbeddingAdapter embeddingAdapter) {
        this.a = activityEmbeddingComponent;
        new ArrayMap();
        WindowSdkExtensionsDecorator windowSdkExtensionsDecorator = WindowSdkExtensions.b;
        WindowSdkExtensions.Companion.a().a(8);
        activityEmbeddingComponent.setActivityStackAttributesCalculator(new za());
        activityEmbeddingComponent.registerActivityStackCallback(new e1(0), new OverlayControllerActivityStackConsumer(new OverlayControllerImpl$consumer$1(this)));
    }

    public static List b(List list) {
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((androidx.window.extensions.embedding.ActivityStack) obj).getTag() != null) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.k0(arrayList);
    }

    public final void a(Set set) {
        if (set.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Set setKeySet = this.e.keySet();
        setKeySet.getClass();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!setKeySet.contains(str) && this.a.getActivityStackToken(str) == null) {
                arrayList.add(str);
            }
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            String str2 = (String) obj;
            this.c.remove(str2);
            this.d.remove(str2);
        }
    }
}
