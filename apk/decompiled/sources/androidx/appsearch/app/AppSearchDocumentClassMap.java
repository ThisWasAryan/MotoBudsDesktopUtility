package androidx.appsearch.app;

import android.util.Log;
import androidx.annotation.AnyThread;
import androidx.collection.ArrayMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@AnyThread
public abstract class AppSearchDocumentClassMap {
    public static final Object a = new Object();
    public static volatile ArrayMap b = new ArrayMap(0);

    public static Class a(String str) throws ClassNotFoundException {
        Class cls;
        Object obj = a;
        synchronized (obj) {
            cls = (Class) b.get(str);
        }
        if (cls != null) {
            return cls;
        }
        Class<?> cls2 = Class.forName(str);
        synchronized (obj) {
            b.put(str, cls2);
        }
        return cls2;
    }

    public static Class b(Map map, String str, Class cls) {
        List list = (List) map.get(str);
        if (list == null) {
            return null;
        }
        for (int i = 0; i < list.size(); i++) {
            String str2 = (String) list.get(i);
            try {
                Class<?> clsA = a(str2);
                if (cls.isAssignableFrom(clsA)) {
                    return clsA.asSubclass(cls);
                }
                continue;
            } catch (ClassNotFoundException unused) {
                Log.w("AppSearchDocumentClassM", "Failed to load document class \"" + str2 + "\". Perhaps the class was proguarded out?");
            }
        }
        return null;
    }
}
