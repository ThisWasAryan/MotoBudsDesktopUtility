package com.google.common.cache;

import com.google.common.annotations.GwtIncompatible;
import defpackage.h9;
import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.Random;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@ElementTypesAreNonnullByDefault
@GwtIncompatible
abstract class Striped64 extends Number {
    public static final ThreadLocal i = new ThreadLocal();
    public static final Random j = new Random();
    public static final int k = Runtime.getRuntime().availableProcessors();
    public static final Unsafe l;
    public static final long m;
    public static final long n;
    public volatile transient Cell[] f;
    public volatile transient long g;
    public volatile transient int h;

    /* JADX INFO: renamed from: com.google.common.cache.Striped64$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    class AnonymousClass1 implements PrivilegedExceptionAction<Unsafe> {
        public static Unsafe a() throws IllegalAccessException {
            for (Field field : Unsafe.class.getDeclaredFields()) {
                field.setAccessible(true);
                Object obj = field.get(null);
                if (Unsafe.class.isInstance(obj)) {
                    return (Unsafe) Unsafe.class.cast(obj);
                }
            }
            throw new NoSuchFieldError("the Unsafe");
        }

        @Override // java.security.PrivilegedExceptionAction
        public final /* bridge */ /* synthetic */ Unsafe run() {
            return a();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class Cell {
        public static final Unsafe b;
        public static final long c;
        public volatile long a;

        static {
            try {
                Unsafe unsafeD = Striped64.d();
                b = unsafeD;
                c = unsafeD.objectFieldOffset(Cell.class.getDeclaredField("a"));
            } catch (Exception e) {
                throw new Error(e);
            }
        }

        public Cell(long j) {
            this.a = j;
        }

        public final boolean a(long j, long j2) {
            return b.compareAndSwapLong(this, c, j, j2);
        }
    }

    static {
        try {
            Unsafe unsafeD = d();
            l = unsafeD;
            m = unsafeD.objectFieldOffset(Striped64.class.getDeclaredField("g"));
            n = unsafeD.objectFieldOffset(Striped64.class.getDeclaredField("h"));
        } catch (Exception e) {
            throw new Error(e);
        }
    }

    public static Unsafe d() {
        try {
            try {
                return Unsafe.getUnsafe();
            } catch (PrivilegedActionException e) {
                h9.o("Could not initialize intrinsics", e.getCause());
                return null;
            }
        } catch (SecurityException unused) {
            return (Unsafe) AccessController.doPrivileged(new AnonymousClass1());
        }
    }

    public final boolean b(long j2, long j3) {
        return l.compareAndSwapLong(this, m, j2, j3);
    }

    public final boolean c() {
        return l.compareAndSwapInt(this, n, 0, 1);
    }
}
