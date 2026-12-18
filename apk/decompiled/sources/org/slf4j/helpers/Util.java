package org.slf4j.helpers;

import defpackage.j;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final class Util {
    public static ClassContextSecurityManager a = null;
    public static boolean b = false;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static final class ClassContextSecurityManager extends SecurityManager {
        @Override // java.lang.SecurityManager
        public final Class[] getClassContext() {
            return super.getClassContext();
        }
    }

    public static Class a() {
        int i;
        ClassContextSecurityManager classContextSecurityManager = a;
        if (classContextSecurityManager == null) {
            if (b) {
                classContextSecurityManager = null;
            } else {
                try {
                    classContextSecurityManager = new ClassContextSecurityManager();
                } catch (SecurityException unused) {
                    classContextSecurityManager = null;
                }
                a = classContextSecurityManager;
                b = true;
            }
        }
        if (classContextSecurityManager == null) {
            return null;
        }
        Class[] classContext = classContextSecurityManager.getClassContext();
        String name = Util.class.getName();
        int i2 = 0;
        while (i2 < classContext.length && !name.equals(classContext[i2].getName())) {
            i2++;
        }
        if (i2 < classContext.length && (i = i2 + 2) < classContext.length) {
            return classContext[i];
        }
        j.m("Failed to find org.slf4j.helpers.Util or its caller in the stack; this should not happen");
        return null;
    }
}
