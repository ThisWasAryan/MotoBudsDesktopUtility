package androidx.remotecallback;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import androidx.collection.ArrayMap;
import defpackage.l;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class CallbackHandlerRegistry {
    public static final CallbackHandlerRegistry b = new CallbackHandlerRegistry();
    public final ArrayMap a = new ArrayMap(0);

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public interface CallbackHandler<T extends CallbackReceiver> {
        void a();
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public static class ClsHandler {
        public final ArrayMap a = new ArrayMap(0);
        public CallbackReceiver b;
    }

    public static Class a(Class cls) {
        return Class.forName(cls.getPackage().getName() + "." + cls.getSimpleName() + "Initializer", false, cls.getClassLoader());
    }

    public final ClsHandler b(Class cls) {
        ClsHandler clsHandler;
        synchronized (this) {
            clsHandler = (ClsHandler) this.a.get(cls);
        }
        if (clsHandler != null) {
            return clsHandler;
        }
        if (cls.getSuperclass() != null) {
            return b(cls.getSuperclass());
        }
        return null;
    }

    public final void c(Context context, CallbackReceiver callbackReceiver, Bundle bundle) {
        Class<?> cls = callbackReceiver.getClass();
        synchronized (this) {
            try {
                if (!this.a.containsKey(cls)) {
                    d(cls);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ClsHandler clsHandlerB = b(cls);
        if (clsHandlerB == null) {
            Log.e("CallbackHandlerRegistry", "No map found for ".concat(cls.getName()));
            return;
        }
        String string = bundle.getString("remotecallback.method");
        CallbackHandler callbackHandler = (CallbackHandler) clsHandlerB.a.get(string);
        if (callbackHandler != null) {
            callbackHandler.a();
            return;
        }
        StringBuilder sbS = l.s("No handler found for ", string, " on ");
        sbS.append(cls.getName());
        Log.e("CallbackHandlerRegistry", sbS.toString());
    }

    public final void d(Class cls) {
        try {
            ClsHandler clsHandler = new ClsHandler();
            this.a.put(cls, clsHandler);
            clsHandler.b = (CallbackReceiver) a(cls).getDeclaredConstructor(null).newInstance(null);
        } catch (ClassNotFoundException e) {
            Log.e("CallbackHandlerRegistry", "Unable to initialize ".concat(cls.getName()), e);
        } catch (IllegalAccessException e2) {
            Log.e("CallbackHandlerRegistry", "Unable to initialize ".concat(cls.getName()), e2);
        } catch (InstantiationException e3) {
            Log.e("CallbackHandlerRegistry", "Unable to initialize ".concat(cls.getName()), e3);
        } catch (NoSuchMethodException e4) {
            Log.e("CallbackHandlerRegistry", "Unable to initialize ".concat(cls.getName()), e4);
        } catch (InvocationTargetException e5) {
            Log.e("CallbackHandlerRegistry", "Unable to initialize ".concat(cls.getName()), e5);
        }
    }
}
