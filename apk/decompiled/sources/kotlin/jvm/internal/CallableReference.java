package kotlin.jvm.internal;

import java.io.Serializable;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Method;
import kotlin.SinceKotlin;
import kotlin.reflect.KCallable;
import kotlin.reflect.KDeclarationContainer;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class CallableReference implements KCallable, Serializable, KotlinGenericDeclaration {
    public static final Object l = null;
    public transient KCallable f;
    public final Object g;
    public final Class h;
    public final String i;
    public final String j;
    public final boolean k;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @SinceKotlin
    public static class NoReceiver implements Serializable {
        public static final NoReceiver f = new NoReceiver();
    }

    public CallableReference(Object obj, Class cls, String str, String str2, boolean z) {
        this.g = obj;
        this.h = cls;
        this.i = str;
        this.j = str2;
        this.k = z;
    }

    @Override // kotlin.jvm.internal.KotlinGenericDeclaration
    public final GenericDeclaration f() {
        KDeclarationContainer kDeclarationContainerT = t();
        if (!(kDeclarationContainerT instanceof ClassBasedDeclarationContainer)) {
            return null;
        }
        String str = this.j;
        String strX = StringsKt.X(str, '(');
        if (strX.equals("<init>")) {
            throw new UnsupportedOperationException("Generic Java constructors are not supported: " + kDeclarationContainerT + '/' + str);
        }
        Method[] declaredMethods = ((ClassBasedDeclarationContainer) kDeclarationContainerT).getF().getDeclaredMethods();
        declaredMethods.getClass();
        for (Method method : declaredMethods) {
            if (Intrinsics.a(method.getName(), strX)) {
                StringBuilder sb = new StringBuilder();
                sb.append(method.getName());
                sb.append("(");
                Class<?>[] parameterTypes = method.getParameterTypes();
                parameterTypes.getClass();
                for (Class<?> cls : parameterTypes) {
                    cls.getClass();
                    KotlinGenericDeclarationKt.a(sb, cls);
                }
                sb.append(")");
                Class<?> returnType = method.getReturnType();
                returnType.getClass();
                KotlinGenericDeclarationKt.a(sb, returnType);
                if (sb.toString().equals(str)) {
                    return method;
                }
            }
        }
        return null;
    }

    @Override // kotlin.reflect.KCallable
    public final String getName() {
        return this.i;
    }

    public abstract KCallable s();

    public KDeclarationContainer t() {
        Class cls = this.h;
        if (cls == null) {
            return null;
        }
        if (!this.k) {
            return Reflection.a(cls);
        }
        Reflection.a.getClass();
        return new PackageReference(cls);
    }
}
