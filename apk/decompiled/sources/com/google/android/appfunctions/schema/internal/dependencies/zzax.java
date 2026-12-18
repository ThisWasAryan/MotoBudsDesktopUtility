package com.google.android.appfunctions.schema.internal.dependencies;

import com.google.android.appfunctions.schema.internal.dependencies.zzar;
import com.google.android.appfunctions.schema.internal.dependencies.zzax;
import defpackage.h9;
import defpackage.l;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zzax<MessageType extends zzax<MessageType, BuilderType>, BuilderType extends zzar<MessageType, BuilderType>> extends zzc<MessageType, BuilderType> {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Class<?>, zzax<?, ?>> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected zzdd unknownFields;

    public zzax() {
        this.memoizedHashCode = UNINITIALIZED_HASH_CODE;
        this.memoizedSerializedSize = -1;
        this.unknownFields = zzdd.c;
    }

    public static zzbh h() {
        return zzcp.i;
    }

    public static zzax i(Class cls) {
        zzax<?, ?> zzaxVar = defaultInstanceMap.get(cls);
        if (zzaxVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                zzaxVar = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (zzaxVar != null) {
            return zzaxVar;
        }
        zzax<?, ?> zzaxVar2 = (zzax) ((zzax) zzdk.i(cls)).g(zzaw.i);
        if (zzaxVar2 == null) {
            throw new IllegalStateException();
        }
        defaultInstanceMap.put(cls, zzaxVar2);
        return zzaxVar2;
    }

    public static Object j(Method method, zzax zzaxVar, Object... objArr) {
        try {
            return method.invoke(zzaxVar, objArr);
        } catch (IllegalAccessException e) {
            h9.o("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            h9.o("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public static Object m(zzax zzaxVar, String str, Object[] objArr) {
        return new zzcq(zzaxVar, str, objArr);
    }

    public static void n(Class cls, zzax zzaxVar) {
        zzaxVar.l();
        defaultInstanceMap.put(cls, zzaxVar);
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzcf
    public final zzax a() {
        return (zzax) g(zzaw.i);
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzce
    public final int c() {
        return e(null);
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzc
    public final int d() {
        return this.memoizedSerializedSize & Integer.MAX_VALUE;
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzc
    public final int e(zzcs zzcsVar) {
        int iA;
        int iA2;
        if (!k()) {
            if (d() != Integer.MAX_VALUE) {
                return d();
            }
            if (zzcsVar == null) {
                iA = zzco.c.a(getClass()).a(this);
            } else {
                iA = zzcsVar.a(this);
            }
            f(iA);
            return iA;
        }
        if (zzcsVar == null) {
            iA2 = zzco.c.a(getClass()).a(this);
        } else {
            iA2 = zzcsVar.a(this);
        }
        if (iA2 >= 0) {
            return iA2;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(iA2).length() + 42);
        sb.append("serialized size must be non-negative, was ");
        sb.append(iA2);
        throw new IllegalStateException(sb.toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return zzco.c.a(getClass()).d(this, (zzax) obj);
    }

    @Override // com.google.android.appfunctions.schema.internal.dependencies.zzc
    public final void f(int i) {
        if (i >= 0) {
            this.memoizedSerializedSize = i | (this.memoizedSerializedSize & MUTABLE_FLAG_MASK);
            return;
        }
        StringBuilder sb = new StringBuilder(String.valueOf(i).length() + 42);
        sb.append("serialized size must be non-negative, was ");
        sb.append(i);
        throw new IllegalStateException(sb.toString());
    }

    public abstract Object g(zzaw zzawVar);

    public final int hashCode() {
        if (k()) {
            return zzco.c.a(getClass()).e(this);
        }
        if (this.memoizedHashCode == 0) {
            this.memoizedHashCode = zzco.c.a(getClass()).e(this);
        }
        return this.memoizedHashCode;
    }

    public final boolean k() {
        return (this.memoizedSerializedSize & MUTABLE_FLAG_MASK) != 0;
    }

    public final void l() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = zzcg.a;
        StringBuilder sbR = l.r("# ", string);
        zzcg.b(this, sbR, UNINITIALIZED_HASH_CODE);
        return sbR.toString();
    }
}
