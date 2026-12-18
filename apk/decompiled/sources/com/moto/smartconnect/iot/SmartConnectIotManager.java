package com.moto.smartconnect.iot;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.util.Log;
import com.moto.smartconnect.plugin.IChannelInfoListener;
import com.moto.smartconnect.plugin.IDeviceListener;
import com.moto.smartconnect.plugin.IRecvMsgListener;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public class SmartConnectIotManager {

    /* JADX INFO: renamed from: com.moto.smartconnect.iot.SmartConnectIotManager$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass1 extends IDeviceListener.Stub {
        @Override // com.moto.smartconnect.plugin.IDeviceListener
        public final void M2() {
            throw null;
        }

        @Override // com.moto.smartconnect.plugin.IDeviceListener
        public final void O0() {
            throw null;
        }

        @Override // com.moto.smartconnect.plugin.IDeviceListener
        public final void Z1() {
            throw null;
        }
    }

    /* JADX INFO: renamed from: com.moto.smartconnect.iot.SmartConnectIotManager$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass2 extends IChannelInfoListener.Stub {
        @Override // com.moto.smartconnect.plugin.IChannelInfoListener
        public final void C2() {
            throw null;
        }

        @Override // com.moto.smartconnect.plugin.IChannelInfoListener
        public final void Q3() {
            throw null;
        }

        @Override // com.moto.smartconnect.plugin.IChannelInfoListener
        public final void y4() {
            throw null;
        }
    }

    /* JADX INFO: renamed from: com.moto.smartconnect.iot.SmartConnectIotManager$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass3 extends IRecvMsgListener.Stub {
        @Override // com.moto.smartconnect.plugin.IRecvMsgListener
        public final void S2() {
            throw null;
        }
    }

    /* JADX INFO: renamed from: com.moto.smartconnect.iot.SmartConnectIotManager$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass4 implements ServiceConnection {
        @Override // android.content.ServiceConnection
        public final void onBindingDied(ComponentName componentName) {
            super.onBindingDied(componentName);
            Log.i("SmartConnectIotManager", "onBindingDied");
            throw null;
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            Log.i("SmartConnectIotManager", "onServiceConnected");
            throw null;
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            Log.i("SmartConnectIotManager", "onServiceDisconnected");
            throw null;
        }
    }

    /* JADX INFO: renamed from: com.moto.smartconnect.iot.SmartConnectIotManager$5, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public class AnonymousClass5 implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            throw null;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public interface BindListener {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public interface ChannelInfoListener {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public interface DeviceListener {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    public interface RecvMsgListener {
    }
}
