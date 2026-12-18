package defpackage;

import android.content.Context;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import com.motorola.motobuds.iotsdk.database.IotDeviceDatabase;
import com.motorola.motobuds.iotsdk.database.IotDeviceDbManager;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class i8 implements Function0 {
    public final /* synthetic */ int f;
    public final /* synthetic */ Context g;

    public /* synthetic */ i8(Context context, int i) {
        this.f = i;
        this.g = context;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.f;
        Context context = this.g;
        switch (i) {
            case 0:
                IotDeviceDbManager iotDeviceDbManager = new IotDeviceDbManager();
                IotDeviceDatabase.Companion companion = IotDeviceDatabase.l;
                IotDeviceDatabase iotDeviceDatabase = IotDeviceDatabase.m;
                if (iotDeviceDatabase == null) {
                    synchronized (companion) {
                        Context applicationContext = context.getApplicationContext();
                        applicationContext.getClass();
                        RoomDatabase.Builder builderA = Room.a(applicationContext, IotDeviceDatabase.class, "IotDeviceDatabase");
                        builderA.j = true;
                        builderA.q = true;
                        builderA.r = true;
                        iotDeviceDatabase = (IotDeviceDatabase) builderA.b();
                        IotDeviceDatabase.m = iotDeviceDatabase;
                    }
                }
                iotDeviceDbManager.a = iotDeviceDatabase.y();
                return iotDeviceDbManager;
            case 1:
                return context.getSharedPreferences("metric_upload_config", 0);
            case 2:
                return context.getSharedPreferences("mot_mc_migrate_preference", 0);
            default:
                return context.getSharedPreferences("registration_config_name", 0);
        }
    }
}
