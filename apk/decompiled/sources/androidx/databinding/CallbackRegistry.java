package androidx.databinding;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class CallbackRegistry<C, T, A> implements Cloneable {
    public ArrayList f = new ArrayList();
    public long g = 0;
    public long[] h;
    public int i;
    public final NotifierCallback j;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static abstract class NotifierCallback<C, T, A> {
        public abstract void a(int i, Object obj, Object obj2, Object obj3);
    }

    public CallbackRegistry(NotifierCallback notifierCallback) {
        this.j = notifierCallback;
    }

    public final synchronized void a(Object obj) {
        try {
            if (obj == null) {
                throw new IllegalArgumentException("callback cannot be null");
            }
            int iLastIndexOf = this.f.lastIndexOf(obj);
            if (iLastIndexOf < 0 || b(iLastIndexOf)) {
                this.f.add(obj);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final boolean b(int i) {
        int i2;
        if (i < 64) {
            return (this.g & (1 << i)) != 0;
        }
        long[] jArr = this.h;
        if (jArr != null && (i2 = (i / 64) - 1) < jArr.length) {
            return ((1 << (i % 64)) & jArr[i2]) != 0;
        }
        return false;
    }

    public synchronized void c(Object obj, int i, Object obj2) throws Throwable {
        try {
            try {
                this.i++;
                int size = this.f.size();
                long[] jArr = this.h;
                int length = jArr == null ? -1 : jArr.length - 1;
                f(i, length, obj, obj2);
                d(obj, i, obj2, (length + 2) * 64, size, 0L);
                int i2 = this.i - 1;
                this.i = i2;
                if (i2 == 0) {
                    long[] jArr2 = this.h;
                    if (jArr2 != null) {
                        for (int length2 = jArr2.length - 1; length2 >= 0; length2--) {
                            long j = this.h[length2];
                            if (j != 0) {
                                i(j, (length2 + 1) * 64);
                                this.h[length2] = 0;
                            }
                        }
                    }
                    long j2 = this.g;
                    if (j2 != 0) {
                        i(j2, 0);
                        this.g = 0L;
                    }
                }
            } catch (Throwable th) {
                th = th;
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final Object clone() {
        CallbackRegistry callbackRegistry;
        CloneNotSupportedException e;
        synchronized (this) {
            try {
                callbackRegistry = (CallbackRegistry) super.clone();
                try {
                    callbackRegistry.g = 0L;
                    callbackRegistry.h = null;
                    callbackRegistry.i = 0;
                    callbackRegistry.f = new ArrayList();
                    int size = this.f.size();
                    for (int i = 0; i < size; i++) {
                        if (!b(i)) {
                            callbackRegistry.f.add(this.f.get(i));
                        }
                    }
                } catch (CloneNotSupportedException e2) {
                    e = e2;
                    e.printStackTrace();
                }
            } catch (CloneNotSupportedException e3) {
                callbackRegistry = null;
                e = e3;
            }
        }
        return callbackRegistry;
    }

    public final void d(Object obj, int i, Object obj2, int i2, int i3, long j) {
        long j2 = 1;
        while (i2 < i3) {
            if ((j & j2) == 0) {
                this.j.a(i, this.f.get(i2), obj, obj2);
            }
            j2 <<= 1;
            i2++;
        }
    }

    public final void f(int i, int i2, Object obj, Object obj2) {
        if (i2 < 0) {
            d(obj, i, obj2, 0, Math.min(64, this.f.size()), this.g);
            return;
        }
        long j = this.h[i2];
        int i3 = (i2 + 1) * 64;
        int iMin = Math.min(this.f.size(), i3 + 64);
        f(i, i2 - 1, obj, obj2);
        d(obj, i, obj2, i3, iMin, j);
    }

    public final synchronized void h(Object obj) {
        try {
            int i = this.i;
            ArrayList arrayList = this.f;
            if (i == 0) {
                arrayList.remove(obj);
            } else {
                int iLastIndexOf = arrayList.lastIndexOf(obj);
                if (iLastIndexOf >= 0) {
                    j(iLastIndexOf);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void i(long j, int i) {
        long j2 = Long.MIN_VALUE;
        for (int i2 = i + 63; i2 >= i; i2--) {
            if ((j & j2) != 0) {
                this.f.remove(i2);
            }
            j2 >>>= 1;
        }
    }

    public final void j(int i) {
        if (i < 64) {
            this.g = (1 << i) | this.g;
            return;
        }
        int i2 = (i / 64) - 1;
        long[] jArr = this.h;
        if (jArr == null) {
            this.h = new long[this.f.size() / 64];
        } else if (jArr.length <= i2) {
            long[] jArr2 = new long[this.f.size() / 64];
            long[] jArr3 = this.h;
            System.arraycopy(jArr3, 0, jArr2, 0, jArr3.length);
            this.h = jArr2;
        }
        long[] jArr4 = this.h;
        jArr4[i2] = (1 << (i % 64)) | jArr4[i2];
    }
}
