package kotlinx.coroutines.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002*(\b\u0002\u0010\u0002\"\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00002\u0010\u0012\u0004\u0012\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0000¨\u0006\u0003"}, d2 = {"Lkotlin/Function1;", "", "Ctor", "kotlinx-coroutines-core"}, k = 2, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ExceptionsConstructorKt {
    public static final int a = a(-1, Throwable.class);

    static {
        try {
            int i = FastServiceLoaderKt.a;
            int i2 = WeakMapCtorCache.a;
        } catch (Throwable unused) {
            int i3 = WeakMapCtorCache.a;
        }
    }

    public static final int a(int i, Class cls) {
        Object failure;
        Reflection.a(cls);
        int i2 = 0;
        do {
            try {
                int i3 = 0;
                for (Field field : cls.getDeclaredFields()) {
                    if (!Modifier.isStatic(field.getModifiers())) {
                        i3++;
                    }
                }
                i2 += i3;
                cls = cls.getSuperclass();
            } catch (Throwable th) {
                failure = new Result.Failure(th);
            }
        } while (cls != null);
        failure = Integer.valueOf(i2);
        Object objValueOf = Integer.valueOf(i);
        if (failure instanceof Result.Failure) {
            failure = objValueOf;
        }
        return ((Number) failure).intValue();
    }
}
