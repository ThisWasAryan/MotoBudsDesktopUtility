package androidx.compose.material3;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.text.NumberFormat;
import java.util.Locale;
import java.util.WeakHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002*\n\u0010\u0001\"\u00020\u00002\u00020\u0000*\u001e\b\u0000\u0010\u0004\u001a\u0004\b\u0000\u0010\u0002\"\b\u0012\u0004\u0012\u00028\u00000\u00032\b\u0012\u0004\u0012\u00028\u00000\u0003¨\u0006\u0005"}, d2 = {"Ljava/util/Locale;", "CalendarLocale", "V", "Ljava/util/concurrent/atomic/AtomicReference;", "InternalAtomicReference", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ActualJvm_jvmKt {
    public static final WeakHashMap a = new WeakHashMap();

    public static String a(int i, int i2) {
        int i3 = (i2 & 1) == 0 ? 2 : 1;
        String str = i3 + ".40.false." + Locale.getDefault().toLanguageTag();
        WeakHashMap weakHashMap = a;
        Object obj = weakHashMap.get(str);
        Object obj2 = obj;
        if (obj == null) {
            NumberFormat integerInstance = NumberFormat.getIntegerInstance();
            integerInstance.setGroupingUsed(false);
            integerInstance.setMinimumIntegerDigits(i3);
            integerInstance.setMaximumIntegerDigits(40);
            weakHashMap.put(str, integerInstance);
            obj2 = integerInstance;
        }
        return ((NumberFormat) obj2).format(Integer.valueOf(i));
    }
}
