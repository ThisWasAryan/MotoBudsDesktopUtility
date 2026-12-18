package androidx.appsearch.app;

import androidx.annotation.AnyThread;
import androidx.annotation.RestrictTo;
import androidx.appsearch.exceptions.AppSearchException;
import defpackage.e3;
import defpackage.l;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@AnyThread
@RestrictTo
public final class DocumentClassFactoryRegistry {
    public static volatile DocumentClassFactoryRegistry b;
    public final HashMap a = new HashMap();

    public static DocumentClassFactoryRegistry a() {
        if (b == null) {
            synchronized (DocumentClassFactoryRegistry.class) {
                try {
                    if (b == null) {
                        b = new DocumentClassFactoryRegistry();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return b;
    }

    public static DocumentClassFactory c(Class cls) throws AppSearchException {
        String str;
        Package r0 = cls.getPackage();
        String canonicalName = cls.getCanonicalName();
        if (canonicalName == null) {
            throw new AppSearchException(2, "Failed to find simple name for document class \"" + cls + "\". Perhaps it is anonymous?", null);
        }
        if (r0 != null) {
            str = r0.getName() + ".";
            canonicalName = canonicalName.substring(str.length()).replace(".", "$$__");
        } else {
            str = "";
        }
        String strL = e3.l(str, "$$__AppSearch__", canonicalName);
        try {
            try {
                return (DocumentClassFactory) Class.forName(strL).getDeclaredConstructor(null).newInstance(null);
            } catch (Exception e) {
                throw new AppSearchException(2, l.k("Failed to construct document class converter \"", strL, "\""), e);
            }
        } catch (ClassNotFoundException e2) {
            Class superclass = cls.getSuperclass();
            Class<?>[] interfaces = cls.getInterfaces();
            Class cls2 = superclass != Object.class ? superclass : null;
            int length = interfaces.length;
            if (cls2 != null) {
                length++;
            }
            if (length == 1) {
                return cls2 != null ? c(cls2) : c(interfaces[0]);
            }
            String strK = l.k("Failed to find document class converter \"", strL, "\". Perhaps the annotation processor was not run or the class was proguarded out?");
            if (length > 1) {
                strK = strK.concat(" Or, this class may not have been annotated with @Document, and there is an ambiguity to determine a unique @Document annotated parent class/interface.");
            }
            throw new AppSearchException(2, strK, e2);
        }
    }

    public final DocumentClassFactory b(Class cls) throws AppSearchException {
        DocumentClassFactory documentClassFactory;
        cls.getClass();
        synchronized (this) {
            documentClassFactory = (DocumentClassFactory) this.a.get(cls);
        }
        if (documentClassFactory != null) {
            return documentClassFactory;
        }
        DocumentClassFactory documentClassFactoryC = c(cls);
        synchronized (this) {
            try {
                DocumentClassFactory documentClassFactory2 = (DocumentClassFactory) this.a.get(cls);
                if (documentClassFactory2 == null) {
                    this.a.put(cls, documentClassFactoryC);
                } else {
                    documentClassFactoryC = documentClassFactory2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return documentClassFactoryC;
    }
}
