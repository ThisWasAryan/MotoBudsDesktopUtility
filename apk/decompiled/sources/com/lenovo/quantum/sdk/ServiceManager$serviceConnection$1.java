package com.lenovo.quantum.sdk;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.RemoteException;
import androidx.compose.foundation.layout.WindowInsetsSides;
import com.lenovo.quantum.IQuantumServer;
import com.lenovo.quantum.sdk.connection.ConnectionStatus;
import com.lenovo.quantum.sdk.logging.Logger;
import defpackage.jc;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\n\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\t\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u0019\u0010\f\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\f\u0010\n¨\u0006\r"}, d2 = {"com/lenovo/quantum/sdk/ServiceManager$serviceConnection$1", "Landroid/content/ServiceConnection;", "Landroid/content/ComponentName;", "name", "Landroid/os/IBinder;", "service", "", "onServiceConnected", "(Landroid/content/ComponentName;Landroid/os/IBinder;)V", "onServiceDisconnected", "(Landroid/content/ComponentName;)V", "onNullBinding", "onBindingDied", "sdk_release"}, k = 1, mv = {2, 2, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class ServiceManager$serviceConnection$1 implements ServiceConnection {
    public static final void onServiceConnected$lambda$1() {
        Logger logger = Logger.INSTANCE;
        logger.w(logger.getTag(), "detected server death, notify all clients");
        ServiceManager.INSTANCE.serviceCleanup(ConnectionStatus.DIED);
    }

    @Override // android.content.ServiceConnection
    public void onBindingDied(ComponentName name) {
        Logger logger = Logger.INSTANCE;
        logger.w(logger.getTag(), "onBindingDied from " + name);
        ServiceManager.INSTANCE.serviceCleanup(ConnectionStatus.DIED);
    }

    @Override // android.content.ServiceConnection
    public void onNullBinding(ComponentName name) {
        Logger logger = Logger.INSTANCE;
        logger.w(logger.getTag(), "onNullBinding from " + name + ", service returned null binder");
        ServiceManager.INSTANCE.serviceCleanup(ConnectionStatus.NOT_AVAILABLE);
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName name, IBinder service) {
        List listK0;
        Logger logger = Logger.INSTANCE;
        String tag = logger.getTag();
        if (logger.getDEBUG()) {
            logger.d(tag, "service connected with " + name + " and service " + service);
        }
        ServiceManager serviceManager = ServiceManager.INSTANCE;
        IQuantumServer iQuantumServerAsInterface = IQuantumServer.Stub.asInterface(service);
        ServiceManager.qtService = iQuantumServerAsInterface;
        if (iQuantumServerAsInterface != null) {
            try {
                IBinder iBinderAsBinder = iQuantumServerAsInterface.asBinder();
                if (iBinderAsBinder != null) {
                    iBinderAsBinder.linkToDeath(new jc(), 0);
                }
            } catch (DeadObjectException e) {
                Logger logger2 = Logger.INSTANCE;
                logger2.e(logger2.getTag(), "Service already dead when trying to link death recipient: " + e.getMessage());
                ServiceManager.INSTANCE.serviceCleanup(ConnectionStatus.DIED);
                return;
            } catch (RemoteException e2) {
                Logger logger3 = Logger.INSTANCE;
                logger3.e(logger3.getTag(), "RemoteException when linking death recipient: " + e2.getMessage());
                ServiceManager.INSTANCE.serviceCleanup(ConnectionStatus.ERROR);
                return;
            }
        }
        IQuantumServer iQuantumServer = ServiceManager.qtService;
        if (iQuantumServer != null) {
            iQuantumServer.registerCallback(ServiceManager.callbackHandler);
        }
        ServiceManager.isConnected = true;
        ServiceManager.isBinding = false;
        synchronized (ServiceManager.INSTANCE) {
            listK0 = CollectionsKt.k0(ServiceManager.clientCallbacks.values());
        }
        try {
            Iterator it = listK0.iterator();
            while (it.hasNext()) {
                ((QTCallback) it.next()).onConnectionStatus(ConnectionStatus.CONNECTED);
            }
        } catch (Exception e3) {
            Logger logger4 = Logger.INSTANCE;
            logger4.e(logger4.getTag(), "failure to notify client " + e3);
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName name) {
        Logger logger = Logger.INSTANCE;
        String tag = logger.getTag();
        if (logger.getDEBUG()) {
            logger.d(tag, "service disconnected with " + name);
        }
        ServiceManager.INSTANCE.serviceCleanup(ConnectionStatus.DISCONNECTED);
    }
}
