package com.google.android.gms.common.internal;

import android.content.ServiceConnection;
import android.os.HandlerThread;
import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
@KeepForSdk
public abstract class GmsClientSupervisor {
    public static final Object a = new Object();
    public static zzs b;
    public static HandlerThread c;

    public abstract void a(zzo zzoVar, ServiceConnection serviceConnection);

    public abstract boolean b(zzo zzoVar, zze zzeVar, String str, Executor executor);
}
