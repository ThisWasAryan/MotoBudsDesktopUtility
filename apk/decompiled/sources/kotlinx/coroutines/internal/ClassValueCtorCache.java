package kotlinx.coroutines.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.c;
import defpackage.w1;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.ExceptionsConstructorKt;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bÃ\u0002\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lkotlinx/coroutines/internal/ClassValueCtorCache;", "Lkotlinx/coroutines/internal/CtorCache;", "kotlinx-coroutines-core"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@IgnoreJRERequirement
final class ClassValueCtorCache extends CtorCache {
    static {
        new ClassValue<Function1<? super Throwable, ? extends Throwable>>() { // from class: kotlinx.coroutines.internal.ClassValueCtorCache$cache$1
            @Override // java.lang.ClassValue
            public final Function1<? super Throwable, ? extends Throwable> computeValue(Class cls) {
                Function1<? super Throwable, ? extends Throwable> function1;
                Pair pair;
                Pair pair2;
                cls.getClass();
                int i = ExceptionsConstructorKt.a;
                Object next = null;
                try {
                    return new c(20, cls.getMethod("copyForStackTraceRecovery", null));
                } catch (NoSuchMethodException | SecurityException unused) {
                    int i2 = ExceptionsConstructorKt.a;
                    final int i3 = 0;
                    int iA = ExceptionsConstructorKt.a(0, cls);
                    ExceptionsConstructorKt$createConstructor$nullResult$1 exceptionsConstructorKt$createConstructor$nullResult$1 = ExceptionsConstructorKt$createConstructor$nullResult$1.f;
                    if (i2 != iA) {
                        return exceptionsConstructorKt$createConstructor$nullResult$1;
                    }
                    Constructor<?>[] constructors = cls.getConstructors();
                    ArrayList arrayList = new ArrayList(constructors.length);
                    for (final Constructor<?> constructor : constructors) {
                        Class<?>[] parameterTypes = constructor.getParameterTypes();
                        int length = parameterTypes.length;
                        final int i4 = 3;
                        final int i5 = 1;
                        if (length != 0) {
                            final int i6 = 2;
                            if (length == 1) {
                                Class<?> cls2 = parameterTypes[0];
                                if (Intrinsics.a(cls2, String.class)) {
                                    pair = new Pair(new w1(i5, new Function1() { // from class: x5
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object i(Object obj) throws IllegalAccessException, InstantiationException, InvocationTargetException {
                                            int i7 = i5;
                                            Constructor constructor2 = constructor;
                                            Throwable th = (Throwable) obj;
                                            switch (i7) {
                                                case 0:
                                                    int i8 = ExceptionsConstructorKt.a;
                                                    Object objNewInstance = constructor2.newInstance(th.getMessage(), th);
                                                    objNewInstance.getClass();
                                                    return (Throwable) objNewInstance;
                                                case 1:
                                                    int i9 = ExceptionsConstructorKt.a;
                                                    Object objNewInstance2 = constructor2.newInstance(th.getMessage());
                                                    objNewInstance2.getClass();
                                                    Throwable th2 = (Throwable) objNewInstance2;
                                                    th2.initCause(th);
                                                    return th2;
                                                case 2:
                                                    int i10 = ExceptionsConstructorKt.a;
                                                    Object objNewInstance3 = constructor2.newInstance(th);
                                                    objNewInstance3.getClass();
                                                    return (Throwable) objNewInstance3;
                                                default:
                                                    int i11 = ExceptionsConstructorKt.a;
                                                    Object objNewInstance4 = constructor2.newInstance(null);
                                                    objNewInstance4.getClass();
                                                    Throwable th3 = (Throwable) objNewInstance4;
                                                    th3.initCause(th);
                                                    return th3;
                                            }
                                        }
                                    }), 2);
                                } else if (Intrinsics.a(cls2, Throwable.class)) {
                                    pair = new Pair(new w1(i5, new Function1() { // from class: x5
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object i(Object obj) throws IllegalAccessException, InstantiationException, InvocationTargetException {
                                            int i7 = i6;
                                            Constructor constructor2 = constructor;
                                            Throwable th = (Throwable) obj;
                                            switch (i7) {
                                                case 0:
                                                    int i8 = ExceptionsConstructorKt.a;
                                                    Object objNewInstance = constructor2.newInstance(th.getMessage(), th);
                                                    objNewInstance.getClass();
                                                    return (Throwable) objNewInstance;
                                                case 1:
                                                    int i9 = ExceptionsConstructorKt.a;
                                                    Object objNewInstance2 = constructor2.newInstance(th.getMessage());
                                                    objNewInstance2.getClass();
                                                    Throwable th2 = (Throwable) objNewInstance2;
                                                    th2.initCause(th);
                                                    return th2;
                                                case 2:
                                                    int i10 = ExceptionsConstructorKt.a;
                                                    Object objNewInstance3 = constructor2.newInstance(th);
                                                    objNewInstance3.getClass();
                                                    return (Throwable) objNewInstance3;
                                                default:
                                                    int i11 = ExceptionsConstructorKt.a;
                                                    Object objNewInstance4 = constructor2.newInstance(null);
                                                    objNewInstance4.getClass();
                                                    Throwable th3 = (Throwable) objNewInstance4;
                                                    th3.initCause(th);
                                                    return th3;
                                            }
                                        }
                                    }), 1);
                                } else {
                                    pair2 = new Pair(null, -1);
                                }
                            } else if (length != 2) {
                                pair2 = new Pair(null, -1);
                            } else if (Intrinsics.a(parameterTypes[0], String.class) && Intrinsics.a(parameterTypes[1], Throwable.class)) {
                                pair = new Pair(new w1(i5, new Function1() { // from class: x5
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object i(Object obj) throws IllegalAccessException, InstantiationException, InvocationTargetException {
                                        int i7 = i3;
                                        Constructor constructor2 = constructor;
                                        Throwable th = (Throwable) obj;
                                        switch (i7) {
                                            case 0:
                                                int i8 = ExceptionsConstructorKt.a;
                                                Object objNewInstance = constructor2.newInstance(th.getMessage(), th);
                                                objNewInstance.getClass();
                                                return (Throwable) objNewInstance;
                                            case 1:
                                                int i9 = ExceptionsConstructorKt.a;
                                                Object objNewInstance2 = constructor2.newInstance(th.getMessage());
                                                objNewInstance2.getClass();
                                                Throwable th2 = (Throwable) objNewInstance2;
                                                th2.initCause(th);
                                                return th2;
                                            case 2:
                                                int i10 = ExceptionsConstructorKt.a;
                                                Object objNewInstance3 = constructor2.newInstance(th);
                                                objNewInstance3.getClass();
                                                return (Throwable) objNewInstance3;
                                            default:
                                                int i11 = ExceptionsConstructorKt.a;
                                                Object objNewInstance4 = constructor2.newInstance(null);
                                                objNewInstance4.getClass();
                                                Throwable th3 = (Throwable) objNewInstance4;
                                                th3.initCause(th);
                                                return th3;
                                        }
                                    }
                                }), 3);
                            } else {
                                pair2 = new Pair(null, -1);
                            }
                            arrayList.add(pair2);
                        } else {
                            pair = new Pair(new w1(i5, new Function1() { // from class: x5
                                @Override // kotlin.jvm.functions.Function1
                                public final Object i(Object obj) throws IllegalAccessException, InstantiationException, InvocationTargetException {
                                    int i7 = i4;
                                    Constructor constructor2 = constructor;
                                    Throwable th = (Throwable) obj;
                                    switch (i7) {
                                        case 0:
                                            int i8 = ExceptionsConstructorKt.a;
                                            Object objNewInstance = constructor2.newInstance(th.getMessage(), th);
                                            objNewInstance.getClass();
                                            return (Throwable) objNewInstance;
                                        case 1:
                                            int i9 = ExceptionsConstructorKt.a;
                                            Object objNewInstance2 = constructor2.newInstance(th.getMessage());
                                            objNewInstance2.getClass();
                                            Throwable th2 = (Throwable) objNewInstance2;
                                            th2.initCause(th);
                                            return th2;
                                        case 2:
                                            int i10 = ExceptionsConstructorKt.a;
                                            Object objNewInstance3 = constructor2.newInstance(th);
                                            objNewInstance3.getClass();
                                            return (Throwable) objNewInstance3;
                                        default:
                                            int i11 = ExceptionsConstructorKt.a;
                                            Object objNewInstance4 = constructor2.newInstance(null);
                                            objNewInstance4.getClass();
                                            Throwable th3 = (Throwable) objNewInstance4;
                                            th3.initCause(th);
                                            return th3;
                                    }
                                }
                            }), 0);
                        }
                        pair2 = pair;
                        arrayList.add(pair2);
                    }
                    Iterator it = arrayList.iterator();
                    if (it.hasNext()) {
                        next = it.next();
                        if (it.hasNext()) {
                            int iIntValue = ((Number) ((Pair) next).g).intValue();
                            do {
                                Object next2 = it.next();
                                int iIntValue2 = ((Number) ((Pair) next2).g).intValue();
                                if (iIntValue < iIntValue2) {
                                    next = next2;
                                    iIntValue = iIntValue2;
                                }
                            } while (it.hasNext());
                        }
                    }
                    Pair pair3 = (Pair) next;
                    return (pair3 == null || (function1 = (Function1) pair3.f) == null) ? exceptionsConstructorKt$createConstructor$nullResult$1 : function1;
                }
            }
        };
    }
}
