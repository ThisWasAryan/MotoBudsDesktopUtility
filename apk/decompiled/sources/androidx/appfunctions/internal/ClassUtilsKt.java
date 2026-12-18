package androidx.appfunctions.internal;

import androidx.compose.foundation.layout.WindowInsetsSides;
import defpackage.e3;
import defpackage.j;
import defpackage.y5;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0002\n\u0000¨\u0006\u0000"}, d2 = {"appfunctions"}, k = 2, mv = {2, 1, 0}, xi = WindowInsetsSides.e)
public final class ClassUtilsKt {
    public static final Object a(Class cls, String str, String str2) throws InvocationTargetException {
        String packageName = cls.getPackageName();
        String canonicalName = cls.getCanonicalName();
        if (canonicalName == null) {
            j.x("Required value was null.");
            return null;
        }
        String strL = e3.l(str, canonicalName.substring(packageName.length() + 1), str2);
        try {
            Class<?> cls2 = Class.forName(packageName + '.' + strL, true, cls.getClassLoader());
            cls2.getClass();
            Object objNewInstance = cls2.getDeclaredConstructor(null).newInstance(null);
            objNewInstance.getClass();
            return objNewInstance;
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("Cannot find implementation for " + cls.getCanonicalName() + ". " + strL + " does not exist. Is AppFunction annotation processor correctly configured?", e);
        } catch (IllegalAccessException e2) {
            y5.m("Cannot access the constructor ", cls.getCanonicalName(), e2);
            return null;
        } catch (InstantiationException e3) {
            y5.m("Failed to create an instance of ", cls.getCanonicalName(), e3);
            return null;
        }
    }
}
