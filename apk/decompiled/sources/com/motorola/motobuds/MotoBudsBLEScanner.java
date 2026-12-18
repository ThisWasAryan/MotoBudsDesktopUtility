package com.motorola.motobuds;

import android.content.Context;
import android.os.Handler;
import android.util.Log;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.features.BudsFeatureManager;
import defpackage.o;
import defpackage.p9;
import defpackage.v2;
import defpackage.v9;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Singleton;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0002\u0002\u0003¨\u0006\u0004"}, d2 = {"Lcom/motorola/motobuds/MotoBudsBLEScanner;", "", "Companion", "BLEScannerCallback", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@Singleton
@SourceDebugExtension
public final class MotoBudsBLEScanner {
    public static final String l;
    public final Context a;
    public final BudsFeatureManager b;
    public final Lazy c;
    public final Lazy d;
    public final HashSet e;
    public final HashSet f;
    public boolean g;
    public final LinkedHashMap h;
    public final int i;
    public final MotoBudsBLEScanner$mBLEScanCallback$1 j;
    public final MotoBudsBLEScanner$checkAdvertisingTimeout$1 k;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Lcom/motorola/motobuds/MotoBudsBLEScanner$BLEScannerCallback;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public interface BLEScannerCallback {
        void c(List list);

        void h();
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/motorola/motobuds/MotoBudsBLEScanner$Companion;", "", "", "TAG", "Ljava/lang/String;", "", "BLE_SCAN_DURATION", "J", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    static {
        boolean z = Logger.a;
        l = Logger.Companion.a();
    }

    /* JADX WARN: Type inference failed for: r1v10, types: [com.motorola.motobuds.MotoBudsBLEScanner$checkAdvertisingTimeout$1] */
    public MotoBudsBLEScanner(Context context, BudsFeatureManager budsFeatureManager) {
        budsFeatureManager.getClass();
        this.a = context;
        this.b = budsFeatureManager;
        this.c = LazyKt.b(new o(24, this));
        this.d = LazyKt.b(new p9(2));
        this.e = new HashSet();
        this.f = new HashSet();
        this.h = new LinkedHashMap();
        this.i = 2000;
        this.j = new MotoBudsBLEScanner$mBLEScanCallback$1(this);
        this.k = new Runnable() { // from class: com.motorola.motobuds.MotoBudsBLEScanner$checkAdvertisingTimeout$1
            @Override // java.lang.Runnable
            public final void run() {
                long jCurrentTimeMillis = System.currentTimeMillis();
                MotoBudsBLEScanner motoBudsBLEScanner = this.f;
                int i = motoBudsBLEScanner.i;
                Iterator it = motoBudsBLEScanner.h.entrySet().iterator();
                boolean z = false;
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    String str = (String) entry.getKey();
                    if (jCurrentTimeMillis - ((Number) entry.getValue()).longValue() > i) {
                        it.remove();
                        if (CollectionsKt.S(motoBudsBLEScanner.e, new v2(str, 14))) {
                            z = true;
                        }
                    }
                }
                if (z) {
                    MotoBudsBLEScanner.a(motoBudsBLEScanner);
                }
                motoBudsBLEScanner.b().postDelayed(this, i);
            }
        };
    }

    public static final void a(MotoBudsBLEScanner motoBudsBLEScanner) {
        Log.d(l, "notifyDevices: " + motoBudsBLEScanner.e);
        motoBudsBLEScanner.b().post(new v9(motoBudsBLEScanner, 0));
    }

    public final Handler b() {
        return (Handler) this.d.getValue();
    }
}
