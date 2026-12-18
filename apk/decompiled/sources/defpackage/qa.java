package defpackage;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import androidx.appfunctions.internal.SchemaAppFunctionInventory;
import androidx.datastore.preferences.protobuf.DescriptorProtos;
import androidx.lifecycle.SavedStateHandleSupport;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.os.Recreator;
import androidx.os.SavedStateRegistryOwner;
import androidx.room.RoomDatabase;
import androidx.room.SharedSQLiteStatement;
import androidx.room.coroutines.PassthroughConnectionPool;
import androidx.work.impl.Schedulers;
import androidx.work.impl.WorkContinuationImpl;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.background.systemjob.JobSchedulerExtKt;
import androidx.work.impl.background.systemjob.SystemJobScheduler;
import androidx.work.impl.utils.EnqueueRunnable;
import coil3.BitmapImage;
import coil3.ExtrasKt;
import coil3.decode.DecodeResult;
import coil3.decode.DecodeUtils;
import coil3.decode.ImageSource;
import coil3.request.ImageRequestsKt;
import coil3.request.Options;
import coil3.size.Scale;
import coil3.size.Size;
import coil3.svg.SvgDecoder;
import coil3.svg.SvgImage;
import coil3.svg.internal.Svg;
import coil3.svg.internal.Svg_androidKt;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.odf.ODFLogger;
import java.io.Closeable;
import java.io.File;
import java.net.URI;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.ExceptionsKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt;
import kotlin.text.StringsKt;
import kotlinx.serialization.PolymorphicSerializer;
import kotlinx.serialization.descriptors.ContextAwareKt;
import kotlinx.serialization.descriptors.PolymorphicKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorImpl;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptorKt;
import okhttp3.internal._UtilCommonKt;
import okhttp3.internal.ws.RealWebSocket;
import okhttp3.internal.ws.WebSocketWriter;
import okio.BufferedSource;
import okio.FileSystem;
import okio.Path;
import okio.internal.ResourceFileSystem;
import okio.internal.ZipFilesKt;
import okio.internal.a;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class qa implements Function0 {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;

    public /* synthetic */ qa(int i, Object obj) {
        this.f = i;
        this.g = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws Throwable {
        int iE;
        Pair pair;
        Pair pair2;
        Throwable th;
        Svg svgA;
        float fC;
        float fB;
        float fMax;
        int i = this.f;
        int i2 = 0;
        Unit unit = Unit.a;
        Object obj = this.g;
        switch (i) {
            case 0:
                final ODFLogger oDFLogger = (ODFLogger) obj;
                return new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.motorola.motobuds.odf.b
                    @Override // android.os.Handler.Callback
                    public final boolean handleMessage(Message message) {
                        message.getClass();
                        if (message.what != 200) {
                            return false;
                        }
                        boolean z = Logger.a;
                        Log.d(Logger.Companion.a(), "quitting odf thread: ");
                        ODFLogger.ODFHandler oDFHandler = (ODFLogger.ODFHandler) oDFLogger.b.getValue();
                        HandlerThread handlerThread = oDFHandler.a;
                        if (handlerThread != null) {
                            handlerThread.interrupt();
                        }
                        HandlerThread handlerThread2 = oDFHandler.a;
                        if (handlerThread2 != null) {
                            handlerThread2.quitSafely();
                        }
                        oDFHandler.a = null;
                        oDFHandler.b = null;
                        return true;
                    }
                });
            case 1:
                PassthroughConnectionPool passthroughConnectionPool = (PassthroughConnectionPool) obj;
                return passthroughConnectionPool.f.a(passthroughConnectionPool.g);
            case 2:
                PolymorphicSerializer polymorphicSerializer = (PolymorphicSerializer) obj;
                return ContextAwareKt.b(SerialDescriptorsKt.d("kotlinx.serialization.Polymorphic", PolymorphicKind.OPEN.a, new SerialDescriptor[0], new d8(18, polymorphicSerializer)), polymorphicSerializer.a);
            case 3:
                List list = RealWebSocket.C;
                ((RealWebSocket) obj).cancel();
                return unit;
            case 4:
                List list2 = RealWebSocket.C;
                _UtilCommonKt.b((WebSocketWriter) obj);
                return unit;
            case 5:
                List list3 = RealWebSocket.C;
                _UtilCommonKt.b((Closeable) ((Ref.ObjectRef) obj).f);
                return unit;
            case 6:
                ResourceFileSystem resourceFileSystem = (ResourceFileSystem) obj;
                ClassLoader classLoader = resourceFileSystem.h;
                FileSystem fileSystem = resourceFileSystem.i;
                Enumeration<URL> resources = classLoader.getResources("");
                resources.getClass();
                ArrayList list4 = Collections.list(resources);
                list4.getClass();
                ArrayList arrayList = new ArrayList();
                int size = list4.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = list4.get(i3);
                    i3++;
                    URL url = (URL) obj2;
                    url.getClass();
                    if (Intrinsics.a(url.getProtocol(), "file")) {
                        String str = Path.g;
                        String string = new File(url.toURI()).toString();
                        string.getClass();
                        pair2 = new Pair(fileSystem, Path.Companion.a(string, false));
                    } else {
                        pair2 = null;
                    }
                    if (pair2 != null) {
                        arrayList.add(pair2);
                    }
                }
                Enumeration<URL> resources2 = classLoader.getResources("META-INF/MANIFEST.MF");
                resources2.getClass();
                ArrayList list5 = Collections.list(resources2);
                list5.getClass();
                ArrayList arrayList2 = new ArrayList();
                int size2 = list5.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj3 = list5.get(i4);
                    i4++;
                    URL url2 = (URL) obj3;
                    url2.getClass();
                    String string2 = url2.toString();
                    string2.getClass();
                    if (StringsKt.S(string2, "jar:file:", false) && (iE = StringsKt.E(string2, 6, "!")) != -1) {
                        String str2 = Path.g;
                        String string3 = new File(URI.create(string2.substring(4, iE))).toString();
                        string3.getClass();
                        pair = new Pair(ZipFilesKt.c(Path.Companion.a(string3, false), fileSystem, new a()), ResourceFileSystem.k);
                    } else {
                        pair = null;
                    }
                    if (pair != null) {
                        arrayList2.add(pair);
                    }
                }
                return CollectionsKt.P(arrayList, arrayList2);
            case 7:
                ((Runnable) obj).run();
                return unit;
            case 8:
                return ((Callable) obj).call();
            case 9:
                return SavedStateHandleSupport.c((ViewModelStoreOwner) obj);
            case 10:
                SavedStateRegistryOwner savedStateRegistryOwner = (SavedStateRegistryOwner) obj;
                savedStateRegistryOwner.getK().a(new Recreator(savedStateRegistryOwner));
                return unit;
            case 11:
                return SchemaAppFunctionInventory.schemaFunctionsMap_delegate$lambda$0((SchemaAppFunctionInventory) obj);
            case 12:
                return obj;
            case 13:
                SerialDescriptorImpl serialDescriptorImpl = (SerialDescriptorImpl) obj;
                return Integer.valueOf(PluginGeneratedSerialDescriptorKt.a(serialDescriptorImpl, serialDescriptorImpl.j));
            case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                SharedSQLiteStatement sharedSQLiteStatement = (SharedSQLiteStatement) obj;
                String strB = sharedSQLiteStatement.b();
                RoomDatabase roomDatabase = sharedSQLiteStatement.a;
                roomDatabase.getClass();
                roomDatabase.a();
                roomDatabase.b();
                return roomDatabase.l().N0().U(strB);
            case DescriptorProtos.FieldOptions.UNVERIFIED_LAZY_FIELD_NUMBER /* 15 */:
                SvgDecoder svgDecoder = (SvgDecoder) obj;
                ImageSource imageSource = svgDecoder.a;
                Options options = svgDecoder.b;
                BufferedSource bufferedSourceI1 = imageSource.I1();
                try {
                    svgA = Svg_androidKt.a(bufferedSourceI1);
                    try {
                        bufferedSourceI1.close();
                        th = null;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Throwable th3) {
                    try {
                        bufferedSourceI1.close();
                    } catch (Throwable th4) {
                        ExceptionsKt.a(th3, th4);
                    }
                    th = th3;
                    svgA = null;
                    break;
                }
                if (th != null) {
                    throw th;
                }
                float[] fArrE = svgA.e();
                if (fArrE != null) {
                    fC = fArrE[2] - fArrE[0];
                    fB = fArrE[3] - fArrE[1];
                } else {
                    fC = svgA.c();
                    fB = svgA.b();
                }
                int iB = fC > 0.0f ? MathKt.b(fC) : 512;
                int iB2 = fB > 0.0f ? MathKt.b(fB) : 512;
                Size size3 = options.b;
                Scale scale = options.c;
                long jA = DecodeUtils.a(iB, iB2, size3, scale, (Size) ExtrasKt.b(options, ImageRequestsKt.a));
                int i5 = (int) (jA >> 32);
                int i6 = (int) (4294967295L & jA);
                if (fC > 0.0f && fB > 0.0f) {
                    float f = i5 / fC;
                    float f2 = i6 / fB;
                    int iOrdinal = scale.ordinal();
                    if (iOrdinal == 0) {
                        fMax = Math.max(f, f2);
                    } else {
                        if (iOrdinal != 1) {
                            y5.d();
                            return null;
                        }
                        fMax = Math.min(f, f2);
                    }
                    int i7 = (int) (fMax * fC);
                    i6 = (int) (fMax * fB);
                    if (fArrE == null) {
                        svgA.d(new float[]{0.0f, 0.0f, fC, fB});
                    }
                    i5 = i7;
                }
                svgA.g();
                svgA.f();
                svgA.a(options);
                SvgImage svgImageH = svgA.h(i5, i6);
                Bitmap bitmapCreateBitmap = Bitmap.createBitmap(svgImageH.c, svgImageH.d, Bitmap.Config.ARGB_8888);
                svgImageH.e(new Canvas(bitmapCreateBitmap));
                return new DecodeResult(new BitmapImage(bitmapCreateBitmap), true);
            case 16:
                String str3 = WorkContinuationImpl.i;
                EnqueueRunnable.a((WorkContinuationImpl) obj);
                return unit;
            default:
                WorkManagerImpl workManagerImpl = (WorkManagerImpl) obj;
                WorkDatabase workDatabase = workManagerImpl.c;
                Context context = workManagerImpl.a;
                String str4 = SystemJobScheduler.k;
                if (Build.VERSION.SDK_INT >= 34) {
                    JobSchedulerExtKt.a(context).cancelAll();
                }
                JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
                ArrayList arrayListD = SystemJobScheduler.d(context, jobScheduler);
                if (arrayListD != null && !arrayListD.isEmpty()) {
                    int size4 = arrayListD.size();
                    while (i2 < size4) {
                        Object obj4 = arrayListD.get(i2);
                        i2++;
                        SystemJobScheduler.b(jobScheduler, ((JobInfo) obj4).getId());
                    }
                }
                workDatabase.E().resetScheduledState();
                Schedulers.b(workManagerImpl.b, workDatabase, workManagerImpl.e);
                return unit;
        }
    }
}
