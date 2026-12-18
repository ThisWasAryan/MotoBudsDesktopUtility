package androidx.versionedparcelable;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import androidx.annotation.RestrictTo;
import androidx.collection.ArrayMap;
import defpackage.h9;
import defpackage.j;
import defpackage.l;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.ObjectStreamClass;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@RestrictTo
public abstract class VersionedParcel {
    public final ArrayMap a;
    public final ArrayMap b;
    public final ArrayMap c;

    /* JADX INFO: renamed from: androidx.versionedparcelable.VersionedParcel$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass1 extends ObjectInputStream {
        @Override // java.io.ObjectInputStream
        public final Class resolveClass(ObjectStreamClass objectStreamClass) throws ClassNotFoundException {
            Class<?> cls = Class.forName(objectStreamClass.getName(), false, getClass().getClassLoader());
            return cls != null ? cls : super.resolveClass(objectStreamClass);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class ParcelException extends RuntimeException {
    }

    public VersionedParcel(ArrayMap arrayMap, ArrayMap arrayMap2, ArrayMap arrayMap3) {
        this.a = arrayMap;
        this.b = arrayMap2;
        this.c = arrayMap3;
    }

    public abstract void A(int i);

    public abstract void B(long j);

    public abstract void C(Parcelable parcelable);

    public final void D(int i, String str) {
        t(i);
        E(str);
    }

    public abstract void E(String str);

    public abstract void F(IBinder iBinder);

    public final void G(VersionedParcelable versionedParcelable) {
        if (versionedParcelable == null) {
            E(null);
            return;
        }
        try {
            E(c(versionedParcelable.getClass()).getName());
            VersionedParcel versionedParcelB = b();
            try {
                e(versionedParcelable.getClass()).invoke(null, versionedParcelable, versionedParcelB);
                versionedParcelB.a();
            } catch (ClassNotFoundException e) {
                h9.o("VersionedParcel encountered ClassNotFoundException", e);
            } catch (IllegalAccessException e2) {
                h9.o("VersionedParcel encountered IllegalAccessException", e2);
            } catch (NoSuchMethodException e3) {
                h9.o("VersionedParcel encountered NoSuchMethodException", e3);
            } catch (InvocationTargetException e4) {
                if (e4.getCause() instanceof RuntimeException) {
                    throw ((RuntimeException) e4.getCause());
                }
                h9.o("VersionedParcel encountered InvocationTargetException", e4);
            }
        } catch (ClassNotFoundException e5) {
            h9.o(versionedParcelable.getClass().getSimpleName().concat(" does not have a Parcelizer"), e5);
        }
    }

    public abstract void a();

    public abstract VersionedParcel b();

    public final Class c(Class cls) throws ClassNotFoundException {
        String name = cls.getName();
        ArrayMap arrayMap = this.c;
        Class cls2 = (Class) arrayMap.get(name);
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(cls.getPackage().getName() + "." + cls.getSimpleName() + "Parcelizer", false, cls.getClassLoader());
        arrayMap.put(cls.getName(), cls3);
        return cls3;
    }

    public final Method d(String str) throws NoSuchMethodException {
        ArrayMap arrayMap = this.a;
        Method method = (Method) arrayMap.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, VersionedParcel.class.getClassLoader()).getDeclaredMethod("read", VersionedParcel.class);
        arrayMap.put(str, declaredMethod);
        return declaredMethod;
    }

    public final Method e(Class cls) throws NoSuchMethodException, ClassNotFoundException {
        String name = cls.getName();
        ArrayMap arrayMap = this.b;
        Method method = (Method) arrayMap.get(name);
        if (method != null) {
            return method;
        }
        Class clsC = c(cls);
        System.currentTimeMillis();
        Method declaredMethod = clsC.getDeclaredMethod("write", cls, VersionedParcel.class);
        arrayMap.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    public boolean f() {
        return this instanceof VersionedParcelStream;
    }

    public final Object[] g(Object[] objArr) {
        Serializable serializable;
        int iM = m();
        if (iM >= 0) {
            ArrayList arrayList = new ArrayList(iM);
            if (iM != 0) {
                int iM2 = m();
                if (iM >= 0) {
                    if (iM2 == 1) {
                        while (iM > 0) {
                            arrayList.add(s());
                            iM--;
                        }
                    } else if (iM2 == 2) {
                        while (iM > 0) {
                            arrayList.add(o());
                            iM--;
                        }
                    } else if (iM2 == 3) {
                        while (iM > 0) {
                            String strP = p();
                            if (strP == null) {
                                serializable = null;
                            } else {
                                try {
                                    serializable = (Serializable) new AnonymousClass1(new ByteArrayInputStream(j())).readObject();
                                } catch (IOException e) {
                                    h9.o(l.k("VersionedParcelable encountered IOException reading a Serializable object (name = ", strP, ")"), e);
                                    return null;
                                } catch (ClassNotFoundException e2) {
                                    h9.o(l.k("VersionedParcelable encountered ClassNotFoundException reading a Serializable object (name = ", strP, ")"), e2);
                                    return null;
                                }
                            }
                            arrayList.add(serializable);
                            iM--;
                        }
                    } else if (iM2 == 4) {
                        while (iM > 0) {
                            arrayList.add(p());
                            iM--;
                        }
                    } else if (iM2 == 5) {
                        while (iM > 0) {
                            arrayList.add(r());
                            iM--;
                        }
                    }
                }
            }
            return arrayList.toArray(objArr);
        }
        return null;
    }

    public abstract boolean h();

    public abstract Bundle i();

    public abstract byte[] j();

    public abstract CharSequence k();

    public abstract boolean l(int i);

    public abstract int m();

    public abstract long n();

    public abstract Parcelable o();

    public abstract String p();

    public final String q(int i, String str) {
        return !l(i) ? str : p();
    }

    public abstract IBinder r();

    public final VersionedParcelable s() {
        String strP = p();
        if (strP == null) {
            return null;
        }
        try {
            return (VersionedParcelable) d(strP).invoke(null, b());
        } catch (ClassNotFoundException e) {
            h9.o("VersionedParcel encountered ClassNotFoundException", e);
            return null;
        } catch (IllegalAccessException e2) {
            h9.o("VersionedParcel encountered IllegalAccessException", e2);
            return null;
        } catch (NoSuchMethodException e3) {
            h9.o("VersionedParcel encountered NoSuchMethodException", e3);
            return null;
        } catch (InvocationTargetException e4) {
            if (e4.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e4.getCause());
            }
            h9.o("VersionedParcel encountered InvocationTargetException", e4);
            return null;
        }
    }

    public abstract void t(int i);

    public final void v(Object[] objArr) {
        int i;
        if (objArr == null) {
            A(-1);
            return;
        }
        int length = objArr.length;
        A(length);
        if (length > 0) {
            int i2 = 0;
            Object obj = objArr[0];
            if (obj instanceof String) {
                i = 4;
            } else if (obj instanceof Parcelable) {
                i = 2;
            } else if (obj instanceof VersionedParcelable) {
                i = 1;
            } else if (obj instanceof Serializable) {
                i = 3;
            } else if (obj instanceof IBinder) {
                i = 5;
            } else if (obj instanceof Integer) {
                i = 7;
            } else {
                if (!(obj instanceof Float)) {
                    j.x(obj.getClass().getName().concat(" cannot be VersionedParcelled"));
                    return;
                }
                i = 8;
            }
            A(i);
            if (i == 1) {
                while (i2 < length) {
                    G((VersionedParcelable) objArr[i2]);
                    i2++;
                }
                return;
            }
            if (i == 2) {
                while (i2 < length) {
                    C((Parcelable) objArr[i2]);
                    i2++;
                }
                return;
            }
            if (i != 3) {
                if (i == 4) {
                    while (i2 < length) {
                        E((String) objArr[i2]);
                        i2++;
                    }
                    return;
                } else {
                    if (i != 5) {
                        return;
                    }
                    while (i2 < length) {
                        F((IBinder) objArr[i2]);
                        i2++;
                    }
                    return;
                }
            }
            while (i2 < length) {
                Serializable serializable = (Serializable) objArr[i2];
                if (serializable == null) {
                    E(null);
                } else {
                    String name = serializable.getClass().getName();
                    E(name);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                        objectOutputStream.writeObject(serializable);
                        objectOutputStream.close();
                        y(byteArrayOutputStream.toByteArray());
                    } catch (IOException e) {
                        h9.o(l.k("VersionedParcelable encountered IOException writing serializable object (name = ", name, ")"), e);
                        return;
                    }
                }
                i2++;
            }
        }
    }

    public abstract void w(boolean z);

    public abstract void x(Bundle bundle);

    public abstract void y(byte[] bArr);

    public abstract void z(CharSequence charSequence);

    public void u(boolean z, boolean z2) {
    }
}
