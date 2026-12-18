package defpackage;

import android.bluetooth.BluetoothDevice;
import android.util.Log;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.internal.ComposableLambdaImpl;
import com.motorola.motobuds.R;
import com.motorola.motobuds.data.BTDeviceDetails;
import com.motorola.motobuds.data.BTDeviceState;
import com.motorola.motobuds.ui.fragment.AmbientSoundFragmentKt;
import com.motorola.motobuds.ui.fragment.DevicesListFragment;
import com.motorola.otalib.platform.AndroidBackgroundDownloader;
import com.motorola.otalib.platform.DownloadProgress;
import io.ktor.client.engine.UtilsKt;
import io.ktor.client.engine.okhttp.OkHttpEngineKt$convertToOkHttpRequest$lambda$0$$inlined$forEachHeader$1;
import io.ktor.client.plugins.HttpRetryDelayContext;
import io.ktor.client.plugins.compression.ContentEncodingKt;
import io.ktor.client.statement.HttpResponse;
import io.ktor.http.Headers;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.URLBuilder;
import io.ktor.http.URLParserKt;
import io.ktor.util.StringValuesBuilderImpl;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.text.StringsKt;
import kotlinx.coroutines.ChildHandle;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.flow.internal.SafeCollector;
import kotlinx.coroutines.internal.ScopeCoroutine;
import org.slf4j.Logger;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class z implements Function2 {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;

    public /* synthetic */ z(int i, ComposableLambdaImpl composableLambdaImpl) {
        this.f = 0;
        this.g = composableLambdaImpl;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ca A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x00d1  */
    /* JADX WARN: Instruction removed from duplicated block: B:44:0x00d1, please report this as an issue */
    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Headers headersA;
        String strC;
        Long lE0;
        int i = this.f;
        Long lValueOf = null;
        Job job = null;
        lValueOf = null;
        lValueOf = null;
        lValueOf = null;
        Unit unit = Unit.a;
        Object obj3 = this.g;
        switch (i) {
            case 0:
                ((Integer) obj2).getClass();
                AmbientSoundFragmentKt.b((ComposableLambdaImpl) obj3, (Composer) obj, RecomposeScopeImplKt.a(7));
                return unit;
            case 1:
                ((AndroidBackgroundDownloader) obj3).c.setValue(new DownloadProgress(((Long) obj).longValue(), ((Long) obj2).longValue(), 0, false, (String) null, 28, (DefaultConstructorMarker) null));
                return unit;
            case 2:
                HeadersBuilder headersBuilder = (HeadersBuilder) obj3;
                String str = (String) obj;
                List list = (List) obj2;
                Logger logger = ContentEncodingKt.a;
                str.getClass();
                list.getClass();
                if (!str.equalsIgnoreCase("Content-Encoding") && !str.equalsIgnoreCase("Content-Length")) {
                    headersBuilder.c(str, list);
                }
                return unit;
            case 3:
                DevicesListFragment devicesListFragment = (DevicesListFragment) obj3;
                List<BluetoothDevice> list2 = (List) obj;
                List<BluetoothDevice> list3 = (List) obj2;
                String str2 = DevicesListFragment.E0;
                list2.getClass();
                list3.getClass();
                String str3 = DevicesListFragment.E0;
                Log.d(str3, "init: connected devices updated");
                HashSet hashSet = devicesListFragment.t0;
                hashSet.clear();
                HashSet hashSet2 = devicesListFragment.u0;
                hashSet2.clear();
                ArrayList arrayList = new ArrayList();
                for (BluetoothDevice bluetoothDevice : list2) {
                    Log.d(str3, "init: connected to: " + bluetoothDevice.getName() + " " + bluetoothDevice.getAddress());
                    String alias = bluetoothDevice.getAlias();
                    if (alias == null && (alias = bluetoothDevice.getName()) == null) {
                        alias = devicesListFragment.x(R.string.moto_buds_txt);
                        alias.getClass();
                    }
                    String address = bluetoothDevice.getAddress();
                    address.getClass();
                    arrayList.add(new BTDeviceDetails(bluetoothDevice, alias, address, "", "", BTDeviceState.f));
                }
                ArrayList arrayList2 = new ArrayList();
                if (!list3.isEmpty()) {
                    for (BluetoothDevice bluetoothDevice2 : list3) {
                        Log.d(str3, "init: paired: " + bluetoothDevice2.getAddress());
                        String alias2 = bluetoothDevice2.getAlias();
                        if (alias2 == null && (alias2 = bluetoothDevice2.getName()) == null) {
                            alias2 = devicesListFragment.x(R.string.moto_buds_txt);
                            alias2.getClass();
                        }
                        String address2 = bluetoothDevice2.getAddress();
                        address2.getClass();
                        arrayList2.add(new BTDeviceDetails(bluetoothDevice2, alias2, address2, "", "", BTDeviceState.g));
                    }
                }
                devicesListFragment.s0 = arrayList.size();
                hashSet.addAll(arrayList);
                hashSet2.addAll(arrayList2);
                devicesListFragment.C0();
                return unit;
            case 4:
                Function2 function2 = (Function2) obj3;
                HttpRetryDelayContext httpRetryDelayContext = (HttpRetryDelayContext) obj;
                Object obj4 = (Integer) obj2;
                obj4.getClass();
                httpRetryDelayContext.getClass();
                HttpResponse httpResponse = httpRetryDelayContext.a;
                if (httpResponse != null && (headersA = httpResponse.a()) != null && (strC = headersA.c("Retry-After")) != null && (lE0 = StringsKt.e0(strC)) != null) {
                    lValueOf = Long.valueOf(lE0.longValue() * 1000);
                }
                return Long.valueOf(Math.max(((Number) function2.invoke(httpRetryDelayContext, obj4)).longValue(), lValueOf != null ? lValueOf.longValue() : 0L));
            case 5:
                int iIntValue = ((Integer) obj).intValue();
                CoroutineContext.Element element = (CoroutineContext.Element) obj2;
                CoroutineContext.Key f = element.getF();
                CoroutineContext.Element elementF = ((SafeCollector) obj3).j.F(f);
                if (f == Job.Key.f) {
                    Job job2 = (Job) elementF;
                    Job parent = (Job) element;
                    while (parent != null) {
                        if (parent != job2 && (parent instanceof ScopeCoroutine)) {
                            ChildHandle childHandle = (ChildHandle) JobSupport.g.get((ScopeCoroutine) parent);
                            parent = childHandle != null ? childHandle.getParent() : null;
                        } else {
                            job = parent;
                            if (job == job2) {
                                throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + job + ", expected child of " + job2 + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
                            }
                            if (job2 != null) {
                                iIntValue++;
                            }
                        }
                    }
                    if (job == job2) {
                        throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + job + ", expected child of " + job2 + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
                    }
                    if (job2 != null) {
                        iIntValue++;
                    }
                } else if (element != elementF) {
                    iIntValue = Integer.MIN_VALUE;
                } else {
                    iIntValue++;
                }
                return Integer.valueOf(iIntValue);
            case 6:
                String str4 = (String) obj;
                List list4 = (List) obj2;
                str4.getClass();
                list4.getClass();
                ((StringValuesBuilderImpl) obj3).c(str4, list4);
                return unit;
            case 7:
                String str5 = (String) obj;
                List list5 = (List) obj2;
                List list6 = URLParserKt.a;
                str5.getClass();
                list5.getClass();
                ((URLBuilder) obj3).i.c(str5, list5);
                return unit;
            default:
                OkHttpEngineKt$convertToOkHttpRequest$lambda$0$$inlined$forEachHeader$1 okHttpEngineKt$convertToOkHttpRequest$lambda$0$$inlined$forEachHeader$1 = (OkHttpEngineKt$convertToOkHttpRequest$lambda$0$$inlined$forEachHeader$1) obj3;
                String str6 = (String) obj;
                List list7 = (List) obj2;
                Set set = UtilsKt.a;
                str6.getClass();
                list7.getClass();
                if (!"Content-Length".equals(str6) && !"Content-Type".equals(str6)) {
                    if (UtilsKt.a.contains(str6)) {
                        Iterator it = list7.iterator();
                        while (it.hasNext()) {
                            okHttpEngineKt$convertToOkHttpRequest$lambda$0$$inlined$forEachHeader$1.invoke(str6, (String) it.next());
                        }
                    } else {
                        okHttpEngineKt$convertToOkHttpRequest$lambda$0$$inlined$forEachHeader$1.invoke(str6, CollectionsKt.D(list7, "Cookie".equals(str6) ? "; " : ",", null, null, null, 62));
                    }
                }
                return unit;
        }
    }

    public /* synthetic */ z(int i, Object obj) {
        this.f = i;
        this.g = obj;
    }
}
