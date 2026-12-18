package androidx.window.core;

import android.annotation.SuppressLint;
import android.util.Pair;
import androidx.compose.foundation.layout.WindowInsetsSides;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ClassReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClasses;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Landroidx/window/core/PredicateAdapter;", "", "BaseHandler", "PairPredicateStubHandler", "PredicateStubHandler", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
@SuppressLint({"BanUncheckedReflection"})
public final class PredicateAdapter {
    public final ClassLoader a;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\b\"\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003¨\u0006\u0004"}, d2 = {"Landroidx/window/core/PredicateAdapter$BaseHandler;", "", "T", "Ljava/lang/reflect/InvocationHandler;", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    public static abstract class BaseHandler<T> implements InvocationHandler {
        public final ClassReference a;

        public BaseHandler(ClassReference classReference) {
            this.a = classReference;
        }

        public abstract boolean a(Object obj, Object obj2);

        @Override // java.lang.reflect.InvocationHandler
        public final Object invoke(Object obj, Method method, Object[] objArr) {
            obj.getClass();
            method.getClass();
            boolean zA = Intrinsics.a(method.getName(), "test");
            Class cls = Boolean.TYPE;
            if (zA && method.getReturnType().equals(cls) && objArr != null && objArr.length == 1) {
                Object obj2 = objArr[0];
                KClasses.a(this.a, obj2);
                return Boolean.valueOf(a(obj, obj2));
            }
            if (Intrinsics.a(method.getName(), "equals") && method.getReturnType().equals(cls) && objArr != null && objArr.length == 1) {
                Object obj3 = objArr[0];
                obj3.getClass();
                return Boolean.valueOf(obj == obj3);
            }
            if (Intrinsics.a(method.getName(), "hashCode") && method.getReturnType().equals(Integer.TYPE) && objArr == null) {
                return Integer.valueOf(hashCode());
            }
            if (Intrinsics.a(method.getName(), "toString") && method.getReturnType().equals(String.class) && objArr == null) {
                return toString();
            }
            throw new UnsupportedOperationException("Unexpected method call object:" + obj + ", method: " + method + ", args: " + objArr);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0003*\u00020\u00012\u0010\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00050\u0004¨\u0006\u0006"}, d2 = {"Landroidx/window/core/PredicateAdapter$PairPredicateStubHandler;", "", "T", "U", "Landroidx/window/core/PredicateAdapter$BaseHandler;", "Landroid/util/Pair;", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    public static final class PairPredicateStubHandler<T, U> extends BaseHandler<Pair<?, ?>> {
        public final ClassReference b;
        public final ClassReference c;
        public final Function2 d;

        public PairPredicateStubHandler(ClassReference classReference, ClassReference classReference2, Function2 function2) {
            super(Reflection.a(Pair.class));
            this.b = classReference;
            this.c = classReference2;
            this.d = function2;
        }

        @Override // androidx.window.core.PredicateAdapter.BaseHandler
        public final boolean a(Object obj, Object obj2) {
            Pair pair = (Pair) obj2;
            Object obj3 = pair.first;
            KClasses.a(this.b, obj3);
            Object obj4 = pair.second;
            KClasses.a(this.c, obj4);
            return ((Boolean) this.d.invoke(obj3, obj4)).booleanValue();
        }

        public final int hashCode() {
            return this.d.hashCode();
        }

        public final String toString() {
            return this.d.toString();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003¨\u0006\u0004"}, d2 = {"Landroidx/window/core/PredicateAdapter$PredicateStubHandler;", "", "T", "Landroidx/window/core/PredicateAdapter$BaseHandler;", "window_release"}, k = 1, mv = {1, 9, 0}, xi = WindowInsetsSides.e)
    public static final class PredicateStubHandler<T> extends BaseHandler<T> {
        public final Function1 b;

        public PredicateStubHandler(ClassReference classReference, Function1 function1) {
            super(classReference);
            this.b = function1;
        }

        @Override // androidx.window.core.PredicateAdapter.BaseHandler
        public final boolean a(Object obj, Object obj2) {
            return ((Boolean) this.b.i(obj2)).booleanValue();
        }

        public final int hashCode() {
            return this.b.hashCode();
        }

        public final String toString() {
            return this.b.toString();
        }
    }

    public PredicateAdapter(ClassLoader classLoader) {
        this.a = classLoader;
    }

    public final Object a(ClassReference classReference, ClassReference classReference2, Function2 function2) throws ClassNotFoundException {
        PairPredicateStubHandler pairPredicateStubHandler = new PairPredicateStubHandler(classReference, classReference2, function2);
        ClassLoader classLoader = this.a;
        Class<?> clsLoadClass = classLoader.loadClass("java.util.function.Predicate");
        clsLoadClass.getClass();
        Object objNewProxyInstance = Proxy.newProxyInstance(classLoader, new Class[]{clsLoadClass}, pairPredicateStubHandler);
        objNewProxyInstance.getClass();
        return objNewProxyInstance;
    }

    public final Object b(ClassReference classReference, Function1 function1) throws ClassNotFoundException {
        PredicateStubHandler predicateStubHandler = new PredicateStubHandler(classReference, function1);
        ClassLoader classLoader = this.a;
        Class<?> clsLoadClass = classLoader.loadClass("java.util.function.Predicate");
        clsLoadClass.getClass();
        Object objNewProxyInstance = Proxy.newProxyInstance(classLoader, new Class[]{clsLoadClass}, predicateStubHandler);
        objNewProxyInstance.getClass();
        return objNewProxyInstance;
    }
}
