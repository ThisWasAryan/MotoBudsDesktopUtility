package androidx.room.util;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"androidx/room/util/RelationUtil__RelationUtilKt", "androidx/room/util/RelationUtil__RelationUtil_androidKt"}, k = 4, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
public final class RelationUtil {
    public static final void a(HashMap map, Function1 function1) {
        int i;
        map.getClass();
        HashMap map2 = new HashMap(999);
        Iterator it = map.keySet().iterator();
        loop0: while (true) {
            i = 0;
            do {
                if (!it.hasNext()) {
                    break loop0;
                }
                Object next = it.next();
                next.getClass();
                map2.put(next, map.get(next));
                i++;
            } while (i != 999);
            function1.i(map2);
            map2.clear();
        }
        if (i > 0) {
            function1.i(map2);
        }
    }
}
