package org.slf4j;

import defpackage.j;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.URL;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.ServiceConfigurationError;
import java.util.ServiceLoader;
import java.util.concurrent.LinkedBlockingQueue;
import org.slf4j.LoggerFactory;
import org.slf4j.event.SubstituteLoggingEvent;
import org.slf4j.helpers.NOPLogger;
import org.slf4j.helpers.NOP_FallbackServiceProvider;
import org.slf4j.helpers.Reporter;
import org.slf4j.helpers.SubstituteLogger;
import org.slf4j.helpers.SubstituteLoggerFactory;
import org.slf4j.helpers.SubstituteServiceProvider;
import org.slf4j.spi.MDCAdapter;
import org.slf4j.spi.SLF4JServiceProvider;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final class LoggerFactory {
    public static volatile int a;
    public static final SubstituteServiceProvider b = new SubstituteServiceProvider();
    public static final NOP_FallbackServiceProvider c = new NOP_FallbackServiceProvider();
    public static final boolean d;
    public static volatile SLF4JServiceProvider e;
    public static final String[] f;

    static {
        String property;
        try {
            property = System.getProperty("slf4j.detectLoggerNameMismatch");
        } catch (SecurityException unused) {
            property = null;
        }
        d = property == null ? false : property.equalsIgnoreCase("true");
        f = new String[]{"2.0"};
    }

    public static ArrayList a() {
        ArrayList arrayList = new ArrayList();
        final ClassLoader classLoader = LoggerFactory.class.getClassLoader();
        String property = System.getProperty("slf4j.provider");
        SLF4JServiceProvider sLF4JServiceProvider = null;
        if (property != null && !property.isEmpty()) {
            try {
                Reporter.e("Attempting to load provider \"" + property + "\" specified via \"slf4j.provider\" system property");
                sLF4JServiceProvider = (SLF4JServiceProvider) classLoader.loadClass(property).getConstructor(null).newInstance(null);
            } catch (ClassCastException e2) {
                Reporter.c("Specified SLF4JServiceProvider (" + property + ") does not implement SLF4JServiceProvider interface", e2);
            } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e3) {
                Reporter.c("Failed to instantiate the specified SLF4JServiceProvider (" + property + ")", e3);
            }
        }
        if (sLF4JServiceProvider != null) {
            arrayList.add(sLF4JServiceProvider);
            return arrayList;
        }
        Iterator it = (System.getSecurityManager() == null ? ServiceLoader.load(SLF4JServiceProvider.class, classLoader) : (ServiceLoader) AccessController.doPrivileged(new PrivilegedAction() { // from class: c9
            @Override // java.security.PrivilegedAction
            public final Object run() {
                ClassLoader classLoader2 = classLoader;
                int i = LoggerFactory.a;
                return ServiceLoader.load(SLF4JServiceProvider.class, classLoader2);
            }
        })).iterator();
        while (it.hasNext()) {
            try {
                arrayList.add((SLF4JServiceProvider) it.next());
            } catch (ServiceConfigurationError e4) {
                Reporter.b("A service provider failed to instantiate:\n" + e4.getMessage());
            }
        }
        return arrayList;
    }

    public static Logger b(String str) {
        return c().b().a(str);
    }

    public static SLF4JServiceProvider c() {
        if (a == 0) {
            synchronized (LoggerFactory.class) {
                try {
                    if (a == 0) {
                        a = 1;
                        d();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        int i = a;
        if (i == 1) {
            return b;
        }
        if (i == 2) {
            j.m("org.slf4j.LoggerFactory in failed state. Original exception was thrown EARLIER. See also https://www.slf4j.org/codes.html#unsuccessfulInit");
            return null;
        }
        if (i == 3) {
            return e;
        }
        if (i == 4) {
            return c;
        }
        j.m("Unreachable code");
        return null;
    }

    public static final void d() {
        try {
            ArrayList arrayListA = a();
            h(arrayListA);
            if (arrayListA.isEmpty()) {
                a = 4;
                Reporter.f("No SLF4J providers were found.");
                Reporter.f("Defaulting to no-operation (NOP) logger implementation");
                Reporter.f("See https://www.slf4j.org/codes.html#noProviders for further details.");
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                try {
                    ClassLoader classLoader = LoggerFactory.class.getClassLoader();
                    Enumeration<URL> systemResources = classLoader == null ? ClassLoader.getSystemResources("org/slf4j/impl/StaticLoggerBinder.class") : classLoader.getResources("org/slf4j/impl/StaticLoggerBinder.class");
                    while (systemResources.hasMoreElements()) {
                        linkedHashSet.add(systemResources.nextElement());
                    }
                } catch (IOException e2) {
                    Reporter.c("Error getting resources from path", e2);
                }
                g(linkedHashSet);
            } else {
                e = (SLF4JServiceProvider) arrayListA.get(0);
                MDCAdapter mDCAdapterA = e.a();
                if (mDCAdapterA != null) {
                    MDC.a = mDCAdapterA;
                }
                e.getClass();
                a = 3;
                f(arrayListA);
            }
            e();
            if (a == 3) {
                try {
                    String strC = e.c();
                    boolean z = false;
                    for (String str : f) {
                        if (strC.startsWith(str)) {
                            z = true;
                        }
                    }
                    if (z) {
                        return;
                    }
                    Reporter.f("The requested version " + strC + " by your slf4j provider is not compatible with " + Arrays.asList(f).toString());
                    Reporter.f("See https://www.slf4j.org/codes.html#version_mismatch for further details.");
                } catch (Throwable th) {
                    Reporter.c("Unexpected problem occurred during version sanity check", th);
                }
            }
        } catch (Exception e3) {
            a = 2;
            Reporter.c("Failed to instantiate SLF4J LoggerFactory", e3);
            throw new IllegalStateException("Unexpected initialization failure", e3);
        }
    }

    public static void e() {
        SubstituteServiceProvider substituteServiceProvider = b;
        synchronized (substituteServiceProvider) {
            try {
                substituteServiceProvider.a.a = true;
                SubstituteLoggerFactory substituteLoggerFactory = substituteServiceProvider.a;
                substituteLoggerFactory.getClass();
                ArrayList arrayList = new ArrayList(substituteLoggerFactory.b.values());
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    SubstituteLogger substituteLogger = (SubstituteLogger) obj;
                    substituteLogger.g = b(substituteLogger.f);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        LinkedBlockingQueue linkedBlockingQueue = b.a.c;
        int size2 = linkedBlockingQueue.size();
        ArrayList arrayList2 = new ArrayList(128);
        int i2 = 0;
        while (linkedBlockingQueue.drainTo(arrayList2, 128) != 0) {
            int size3 = arrayList2.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj2 = arrayList2.get(i3);
                i3++;
                SubstituteLoggingEvent substituteLoggingEvent = (SubstituteLoggingEvent) obj2;
                if (substituteLoggingEvent != null) {
                    SubstituteLogger substituteLogger2 = substituteLoggingEvent.b;
                    String str = substituteLogger2.f;
                    if (substituteLogger2.g == null) {
                        j.m("Delegate logger cannot be null at this state.");
                        return;
                    } else if (!(substituteLogger2.g instanceof NOPLogger)) {
                        if (!substituteLogger2.l()) {
                            Reporter.f(str);
                        } else if (substituteLogger2.f(substituteLoggingEvent.a) && substituteLogger2.l()) {
                            try {
                                substituteLogger2.i.invoke(substituteLogger2.g, substituteLoggingEvent);
                            } catch (IllegalAccessException | IllegalArgumentException | InvocationTargetException unused) {
                            }
                        }
                    }
                }
                int i4 = i2 + 1;
                if (i2 == 0) {
                    if (substituteLoggingEvent.b.l()) {
                        Reporter.f("A number (" + size2 + ") of logging calls during the initialization phase have been intercepted and are");
                        Reporter.f("now being replayed. These are subject to the filtering rules of the underlying logging system.");
                        Reporter.f("See also https://www.slf4j.org/codes.html#replay");
                    } else if (!(substituteLoggingEvent.b.g instanceof NOPLogger)) {
                        Reporter.f("The following set of substitute loggers may have been accessed");
                        Reporter.f("during the initialization phase. Logging calls during this");
                        Reporter.f("phase were not honored. However, subsequent logging calls to these");
                        Reporter.f("loggers will work as normally expected.");
                        Reporter.f("See also https://www.slf4j.org/codes.html#substituteLogger");
                    }
                }
                i2 = i4;
            }
            arrayList2.clear();
        }
        SubstituteLoggerFactory substituteLoggerFactory2 = b.a;
        substituteLoggerFactory2.b.clear();
        substituteLoggerFactory2.c.clear();
    }

    public static void f(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            j.m("No providers were found which is impossible after successful initialization.");
            return;
        }
        if (arrayList.size() > 1) {
            Reporter.e("Actual provider is of type [" + arrayList.get(0) + "]");
            return;
        }
        Reporter.a("Connected with provider of type [" + ((SLF4JServiceProvider) arrayList.get(0)).getClass().getName() + "]");
    }

    public static void g(LinkedHashSet linkedHashSet) {
        if (linkedHashSet.isEmpty()) {
            return;
        }
        Reporter.f("Class path contains SLF4J bindings targeting slf4j-api versions 1.7.x or earlier.");
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            Reporter.f("Ignoring binding found at [" + ((URL) it.next()) + "]");
        }
        Reporter.f("See https://www.slf4j.org/codes.html#ignoredBindings for an explanation.");
    }

    public static void h(ArrayList arrayList) {
        if (arrayList.size() > 1) {
            Reporter.f("Class path contains multiple SLF4J providers.");
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                Reporter.f("Found provider [" + ((SLF4JServiceProvider) obj) + "]");
            }
            Reporter.f("See https://www.slf4j.org/codes.html#multiple_bindings for an explanation.");
        }
    }
}
