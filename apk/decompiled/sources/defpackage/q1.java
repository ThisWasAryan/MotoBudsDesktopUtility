package defpackage;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.database.SQLException;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageButton;
import androidx.activity.EdgeToEdge;
import androidx.activity.SystemBarStyle;
import androidx.appfunctions.AppFunctionUriGrant;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.datastore.preferences.protobuf.DescriptorProtos;
import androidx.lifecycle.MutableLiveData;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavController;
import androidx.navigation.NavDestination;
import androidx.navigation.NavGraph;
import androidx.navigation.NavOptions;
import androidx.navigation.NavOptionsBuilder;
import androidx.navigation.Navigator;
import androidx.navigation.internal.NavBackStackEntryImpl;
import androidx.navigation.internal.NavControllerImpl;
import androidx.recyclerview.widget.RecyclerView;
import androidx.room.EntityUpsertAdapter;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import androidx.viewpager2.widget.ViewPager2;
import app.cash.sqldelight.db.SqlPreparedStatement;
import com.moto.smartconnect.iot.provider.bean.IotDevice;
import com.motorola.buds.core.BudsCore;
import com.motorola.buds.core.database.dao.AudioShareDao_Impl;
import com.motorola.buds.core.database.dao.BudsDAO_Impl;
import com.motorola.buds.core.database.dao.GeminiMetricsDao_Impl;
import com.motorola.buds.core.database.entities.AudioShareScannedDeviceEntity;
import com.motorola.buds.core.database.entities.BudsEntity;
import com.motorola.buds.core.database.entities.BudsUsageEntity;
import com.motorola.buds.core.database.entities.FirmwareEntity;
import com.motorola.buds.core.database.entities.GeminiMetricsEntity;
import com.motorola.buds.core.firmware.FirmwareDevice;
import com.motorola.buds.core.firmware.FirmwareStateCallback;
import com.motorola.buds.core.firmware.FirmwareUpgradeData;
import com.motorola.buds.core.metrics.Attributes;
import com.motorola.metrics.dao.MetricsDao_Impl;
import com.motorola.metrics.dao.RequestInfoDao_Impl;
import com.motorola.metrics.entity.MetricsEntity;
import com.motorola.metrics.entity.RequestInfoEntity;
import com.motorola.motobuds.BudsListenManager;
import com.motorola.motobuds.R;
import com.motorola.motobuds.adapters.SliderAdapter;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.common.MotoBudsModel;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.data.BTDeviceDetails;
import com.motorola.motobuds.data.SlidingDialogDetails;
import com.motorola.motobuds.databinding.CustomDialogViewBinding;
import com.motorola.motobuds.databinding.FragmentDevicePairedSetUpBinding;
import com.motorola.motobuds.databinding.FragmentSoundBinding;
import com.motorola.motobuds.databinding.LayoutWelcomeScreenBinding;
import com.motorola.motobuds.iotsdk.database.IotDeviceDao_Impl;
import com.motorola.motobuds.ui.dialog.AdaptiveAlertDialog;
import com.motorola.motobuds.ui.fragment.AudioSharerFragment;
import com.motorola.motobuds.ui.fragment.DevicePairedSetUpFragment;
import com.motorola.motobuds.ui.fragment.EqualizerFragment;
import com.motorola.motobuds.ui.fragment.SoundsFragment;
import com.motorola.motobuds.viewmodel.AudioShareViewModel;
import com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel;
import com.motorola.motobuds.viewmodel.EqualizerViewModel;
import com.tbuonomo.viewpagerdotsindicator.DotsIndicator;
import defpackage.y1;
import io.ktor.client.HttpClient;
import io.ktor.client.plugins.compression.ContentEncodingKt;
import io.ktor.client.plugins.sse.BuildersKt;
import io.ktor.client.request.HttpRequestBuilder;
import io.ktor.client.statement.HttpResponse;
import io.ktor.client.utils.ClientEventsKt;
import io.ktor.http.HeadersBuilder;
import io.ktor.http.URLParserKt;
import io.ktor.util.AttributeKey;
import io.ktor.utils.io.ByteChannel;
import io.ktor.utils.io.ByteWriteChannel;
import io.ktor.utils.io.ByteWriteChannelOperationsKt;
import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlinx.coroutines.android.HandlerContext;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.ClassSerialDescriptorBuilder;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q1 implements Function1 {
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ q1(Object obj, int i, Object obj2) {
        this.f = i;
        this.g = obj;
        this.h = obj2;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object i(Object obj) {
        long jD;
        NavDestination navDestinationC;
        ImageButton imageButton;
        ImageButton imageButton2;
        int i = 5;
        int i2 = 8;
        int i3 = 2;
        int i4 = 0;
        switch (this.f) {
            case 0:
                AudioShareDao_Impl audioShareDao_Impl = (AudioShareDao_Impl) this.g;
                List list = (List) this.h;
                SQLiteConnection sQLiteConnection = (SQLiteConnection) obj;
                sQLiteConnection.getClass();
                AudioShareDao_Impl.AnonymousClass1 anonymousClass1 = audioShareDao_Impl.b;
                if (list != null) {
                    SQLiteStatement sQLiteStatementS1 = sQLiteConnection.S1("INSERT OR REPLACE INTO `audio_share_scanned_device_table` (`mac_address`,`name`,`model_id`,`color_id`,`last_seen`,`broadcast_id`,`is_encrypted`,`source_address`,`broadcast_name`,`broadcast_code`) VALUES (?,?,?,?,?,?,?,?,?,?)");
                    try {
                        for (Object obj2 : list) {
                            if (obj2 != null) {
                                anonymousClass1.a(sQLiteStatementS1, obj2);
                                sQLiteStatementS1.J1();
                                sQLiteStatementS1.reset();
                            }
                        }
                        AutoCloseableKt.a(sQLiteStatementS1, null);
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            AutoCloseableKt.a(sQLiteStatementS1, th);
                            throw th2;
                        }
                    }
                }
                return Unit.a;
            case 1:
                AudioShareDao_Impl audioShareDao_Impl2 = (AudioShareDao_Impl) this.g;
                AudioShareScannedDeviceEntity audioShareScannedDeviceEntity = (AudioShareScannedDeviceEntity) this.h;
                SQLiteConnection sQLiteConnection2 = (SQLiteConnection) obj;
                sQLiteConnection2.getClass();
                audioShareDao_Impl2.b.c(sQLiteConnection2, audioShareScannedDeviceEntity);
                return Unit.a;
            case 2:
                AudioShareViewModel audioShareViewModel = (AudioShareViewModel) this.g;
                BudsDetailedInfoViewModel budsDetailedInfoViewModel = (BudsDetailedInfoViewModel) this.h;
                if (((Boolean) obj).booleanValue()) {
                    audioShareViewModel.q();
                } else {
                    audioShareViewModel.r();
                    budsDetailedInfoViewModel.x();
                }
                return Unit.a;
            case 3:
                final AudioSharerFragment audioSharerFragment = (AudioSharerFragment) this.g;
                final ArrayList arrayList = (ArrayList) this.h;
                View view = (View) obj;
                int i5 = AudioSharerFragment.x0;
                view.getClass();
                int i6 = CustomDialogViewBinding.J;
                final CustomDialogViewBinding customDialogViewBinding = (CustomDialogViewBinding) DataBindingUtil.a.b(null, view, R.layout.custom_dialog_view);
                customDialogViewBinding.I.setAdapter(null);
                SliderAdapter sliderAdapter = new SliderAdapter(audioSharerFragment.d0(), arrayList, SliderAdapter.VIEW.f);
                customDialogViewBinding.I.setAdapter(sliderAdapter);
                Set set = Utils.a;
                final boolean zJ = Utils.j();
                DotsIndicator dotsIndicator = zJ ? customDialogViewBinding.H : customDialogViewBinding.B;
                dotsIndicator.getClass();
                ImageButton imageButton3 = zJ ? customDialogViewBinding.F : customDialogViewBinding.E;
                imageButton3.getClass();
                final ImageButton imageButton4 = zJ ? customDialogViewBinding.G : customDialogViewBinding.D;
                imageButton4.getClass();
                ConstraintLayout constraintLayout = customDialogViewBinding.A;
                if (zJ) {
                    constraintLayout.setVisibility(0);
                    customDialogViewBinding.z.setVisibility(8);
                } else {
                    constraintLayout.setVisibility(8);
                    customDialogViewBinding.z.setVisibility(0);
                }
                ViewPager2 viewPager2 = customDialogViewBinding.I;
                viewPager2.getClass();
                dotsIndicator.b(viewPager2);
                customDialogViewBinding.C.setVisibility(8);
                int iC = RangesKt.c(audioSharerFragment.v0().o, 0, arrayList.size() - 1);
                customDialogViewBinding.I.setCurrentItem(iC);
                if (iC > 0) {
                    imageButton4.setVisibility(0);
                    if (zJ) {
                        imageButton3.setRotation(0.0f);
                    }
                    imageButton3.setImageResource(R.drawable.ic_done_indicator_black);
                }
                customDialogViewBinding.I.setUserInputEnabled(false);
                ViewPager2 viewPager3 = customDialogViewBinding.I;
                viewPager3.getClass();
                viewPager3.post(new q(viewPager3, i3, new u0(viewPager3, 3, sliderAdapter)));
                customDialogViewBinding.I.b(new ViewPager2.OnPageChangeCallback() { // from class: com.motorola.motobuds.ui.fragment.AudioSharerFragment$showTutorialDialog$1$1
                    /* JADX WARN: Type inference failed for: r0v1, types: [com.motorola.motobuds.ui.fragment.AudioSharerFragment$showTutorialDialog$1$1$onPageSelected$2] */
                    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
                    public final void c(final int i7) {
                        final CustomDialogViewBinding customDialogViewBinding2 = customDialogViewBinding;
                        ViewPager2 viewPager4 = customDialogViewBinding2.I;
                        int i8 = 0;
                        View childAt = viewPager4.getChildAt(0);
                        RecyclerView recyclerView = childAt instanceof RecyclerView ? (RecyclerView) childAt : null;
                        if (recyclerView == null) {
                            return;
                        }
                        final RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                        final AudioSharerFragment audioSharerFragment2 = audioSharerFragment;
                        AudioSharerFragment$showTutorialDialog$1$1$onPageSelected$2 audioSharerFragment$showTutorialDialog$1$1$onPageSelected$2 = audioSharerFragment2.w0;
                        if (audioSharerFragment$showTutorialDialog$1$1$onPageSelected$2 != null) {
                            recyclerView.getViewTreeObserver().removeOnGlobalLayoutListener(audioSharerFragment$showTutorialDialog$1$1$onPageSelected$2);
                        }
                        audioSharerFragment2.w0 = null;
                        View viewQ = layoutManager != null ? layoutManager.q(i7) : null;
                        if (viewQ != null) {
                            viewPager4.getClass();
                            viewQ.post(new y1(viewPager4, viewQ, i8));
                        } else {
                            final RecyclerView recyclerView2 = recyclerView;
                            audioSharerFragment2.w0 = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.motorola.motobuds.ui.fragment.AudioSharerFragment$showTutorialDialog$1$1$onPageSelected$2
                                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                                public final void onGlobalLayout() {
                                    recyclerView2.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                                    AudioSharerFragment audioSharerFragment3 = audioSharerFragment2;
                                    if (Intrinsics.a(audioSharerFragment3.w0, this)) {
                                        audioSharerFragment3.w0 = null;
                                    }
                                    RecyclerView.LayoutManager layoutManager2 = layoutManager;
                                    View viewQ2 = layoutManager2 != null ? layoutManager2.q(i7) : null;
                                    if (viewQ2 != null) {
                                        ViewPager2 viewPager5 = customDialogViewBinding2.I;
                                        viewPager5.getClass();
                                        viewQ2.post(new y1(viewPager5, viewQ2, 0));
                                    }
                                }
                            };
                            recyclerView2.getViewTreeObserver().addOnGlobalLayoutListener(audioSharerFragment2.w0);
                        }
                    }
                });
                customDialogViewBinding.C.setOnClickListener(new e2(i4, audioSharerFragment));
                final int i7 = 0;
                final ImageButton imageButton5 = imageButton3;
                imageButton5.setOnClickListener(new View.OnClickListener() { // from class: f2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        switch (i7) {
                            case 0:
                                CustomDialogViewBinding customDialogViewBinding2 = customDialogViewBinding;
                                ArrayList arrayList2 = (ArrayList) arrayList;
                                AudioSharerFragment audioSharerFragment2 = (AudioSharerFragment) audioSharerFragment;
                                ImageButton imageButton6 = imageButton4;
                                boolean z = zJ;
                                ImageButton imageButton7 = imageButton5;
                                int i8 = AudioSharerFragment.x0;
                                if (customDialogViewBinding2.I.getCurrentItem() < arrayList2.size() - 1) {
                                    imageButton6.setVisibility(0);
                                    if (z) {
                                        imageButton7.setRotation(0.0f);
                                    }
                                    imageButton7.setImageResource(R.drawable.ic_done_indicator_black);
                                    int currentItem = customDialogViewBinding2.I.getCurrentItem() + 1;
                                    customDialogViewBinding2.I.setCurrentItem(currentItem);
                                    audioSharerFragment2.v0().o = currentItem;
                                    return;
                                }
                                MotoBudsPreferencesManager motoBudsPreferencesManager = audioSharerFragment2.t0;
                                if (motoBudsPreferencesManager == null) {
                                    Intrinsics.f("motoBudsPreferencesManager");
                                    throw null;
                                }
                                motoBudsPreferencesManager.f().edit().putBoolean("audio_share_tutorial_shown", true).apply();
                                AudioShareViewModel audioShareViewModelV0 = audioSharerFragment2.v0();
                                audioShareViewModelV0.n = false;
                                audioShareViewModelV0.o = 0;
                                audioShareViewModelV0.l.k(Boolean.FALSE);
                                AdaptiveAlertDialog adaptiveAlertDialog = audioSharerFragment2.u0;
                                if (adaptiveAlertDialog != null) {
                                    adaptiveAlertDialog.b();
                                }
                                audioSharerFragment2.u0 = null;
                                return;
                            default:
                                CustomDialogViewBinding customDialogViewBinding3 = customDialogViewBinding;
                                SliderAdapter sliderAdapter2 = (SliderAdapter) arrayList;
                                SoundsFragment soundsFragment = (SoundsFragment) audioSharerFragment;
                                ImageButton imageButton8 = imageButton4;
                                boolean z2 = zJ;
                                ImageButton imageButton9 = imageButton5;
                                String str = SoundsFragment.y0;
                                ViewPager2 viewPager4 = customDialogViewBinding3.I;
                                if (viewPager4.getCurrentItem() != sliderAdapter2.d.size() - 1) {
                                    imageButton8.setVisibility(0);
                                    if (z2) {
                                        imageButton9.setRotation(0.0f);
                                    }
                                    imageButton9.setImageResource(R.drawable.ic_done_indicator);
                                    viewPager4.setCurrentItem(viewPager4.getCurrentItem() + 1);
                                    return;
                                }
                                ViewDataBinding viewDataBinding = soundsFragment.l0;
                                viewDataBinding.getClass();
                                ((FragmentSoundBinding) viewDataBinding).z(Boolean.FALSE);
                                soundsFragment.w0(false, true, false);
                                MotoBudsPreferencesManager motoBudsPreferencesManager2 = soundsFragment.u0;
                                if (motoBudsPreferencesManager2 == null) {
                                    Intrinsics.f("mMotoBudsPreferencesManager");
                                    throw null;
                                }
                                motoBudsPreferencesManager2.y("alert_dialog_mutex_hi_res");
                                AdaptiveAlertDialog adaptiveAlertDialog2 = soundsFragment.k0;
                                if (adaptiveAlertDialog2 != null) {
                                    adaptiveAlertDialog2.b();
                                }
                                soundsFragment.k0 = null;
                                return;
                        }
                    }
                });
                imageButton4.setOnClickListener(new View.OnClickListener() { // from class: g2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        ImageButton imageButton6 = imageButton4;
                        ImageButton imageButton7 = imageButton5;
                        boolean z = zJ;
                        CustomDialogViewBinding customDialogViewBinding2 = customDialogViewBinding;
                        AudioSharerFragment audioSharerFragment2 = audioSharerFragment;
                        int i8 = AudioSharerFragment.x0;
                        imageButton6.setVisibility(8);
                        imageButton7.setImageResource(R.drawable.ic_right_indicator);
                        if (z) {
                            imageButton7.setRotation(180.0f);
                        }
                        int currentItem = customDialogViewBinding2.I.getCurrentItem() - 1;
                        customDialogViewBinding2.I.setCurrentItem(currentItem);
                        audioSharerFragment2.v0().o = currentItem;
                    }
                });
                return Unit.a;
            case 4:
                BudsDAO_Impl budsDAO_Impl = (BudsDAO_Impl) this.g;
                BudsEntity budsEntity = (BudsEntity) this.h;
                SQLiteConnection sQLiteConnection3 = (SQLiteConnection) obj;
                sQLiteConnection3.getClass();
                budsDAO_Impl.e.b(sQLiteConnection3, budsEntity);
                return Unit.a;
            case 5:
                BudsDAO_Impl budsDAO_Impl2 = (BudsDAO_Impl) this.g;
                FirmwareEntity firmwareEntity = (FirmwareEntity) this.h;
                SQLiteConnection sQLiteConnection4 = (SQLiteConnection) obj;
                sQLiteConnection4.getClass();
                budsDAO_Impl2.g.b(sQLiteConnection4, firmwareEntity);
                return Unit.a;
            case 6:
                BudsDAO_Impl budsDAO_Impl3 = (BudsDAO_Impl) this.g;
                BudsUsageEntity budsUsageEntity = (BudsUsageEntity) this.h;
                SQLiteConnection sQLiteConnection5 = (SQLiteConnection) obj;
                sQLiteConnection5.getClass();
                budsDAO_Impl3.h.b(sQLiteConnection5, budsUsageEntity);
                return Unit.a;
            case 7:
                BluetoothDevice bluetoothDevice = (BluetoothDevice) this.g;
                BudsListenManager budsListenManager = (BudsListenManager) this.h;
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                boolean z = Logger.a;
                Log.d(Logger.Companion.a(), "initTwsLib for " + bluetoothDevice.getAddress() + ": bind service success: " + zBooleanValue);
                BudsListenManager.e = null;
                if (zBooleanValue) {
                    budsListenManager.a(bluetoothDevice, true);
                }
                return Unit.a;
            case 8:
                String str = (String) this.g;
                k kVar = (k) this.h;
                HttpRequestBuilder httpRequestBuilder = (HttpRequestBuilder) obj;
                AttributeKey attributeKey = BuildersKt.a;
                httpRequestBuilder.getClass();
                URLParserKt.b(httpRequestBuilder.a, str);
                kVar.i(httpRequestBuilder);
                return Unit.a;
            case 9:
                ByteWriteChannel byteWriteChannel = (ByteWriteChannel) this.g;
                ByteChannel byteChannel = (ByteChannel) this.h;
                Throwable th3 = (Throwable) obj;
                Unit unit = Unit.a;
                if (th3 != null) {
                    ByteWriteChannelOperationsKt.a(byteWriteChannel, th3);
                    ByteWriteChannelOperationsKt.a(byteChannel, th3);
                }
                return unit;
            case 10:
                ByteChannel byteChannel2 = (ByteChannel) this.g;
                ByteChannel byteChannel3 = (ByteChannel) this.h;
                Throwable th4 = (Throwable) obj;
                Unit unit2 = Unit.a;
                if (th4 != null) {
                    byteChannel2.b(th4);
                    byteChannel3.b(th4);
                }
                return unit2;
            case 11:
                Ref.IntRef intRef = (Ref.IntRef) this.g;
                ReadableByteChannel readableByteChannel = (ReadableByteChannel) this.h;
                ByteBuffer byteBuffer = (ByteBuffer) obj;
                byteBuffer.getClass();
                intRef.f = readableByteChannel.read(byteBuffer);
                return Unit.a;
            case 12:
                HttpResponse httpResponse = (HttpResponse) this.g;
                ArrayList arrayList2 = (ArrayList) this.h;
                HeadersBuilder headersBuilder = (HeadersBuilder) obj;
                org.slf4j.Logger logger = ContentEncodingKt.a;
                headersBuilder.getClass();
                httpResponse.getL().d(new z(i3, headersBuilder));
                ArrayList arrayList3 = new ArrayList();
                int size = arrayList2.size();
                while (i4 < size) {
                    Object obj3 = arrayList2.get(i4);
                    i4++;
                    if (!arrayList2.contains((String) obj3)) {
                        arrayList3.add(obj3);
                    }
                }
                if (!arrayList3.isEmpty()) {
                    headersBuilder.d("Content-Encoding", CollectionsKt.D(arrayList3, ",", null, null, null, 62));
                }
                return Unit.a;
            case 13:
                final DevicePairedSetUpFragment devicePairedSetUpFragment = (DevicePairedSetUpFragment) this.g;
                final BTDeviceDetails bTDeviceDetails = (BTDeviceDetails) this.h;
                String str2 = DevicePairedSetUpFragment.t0;
                if (Intrinsics.a((Boolean) obj, Boolean.TRUE)) {
                    devicePairedSetUpFragment.o0().j.i("");
                    devicePairedSetUpFragment.o0().s(true);
                    ViewDataBinding viewDataBinding = devicePairedSetUpFragment.l0;
                    viewDataBinding.getClass();
                    ((FragmentDevicePairedSetUpBinding) viewDataBinding).A.z.setVisibility(8);
                    ViewDataBinding viewDataBinding2 = devicePairedSetUpFragment.l0;
                    viewDataBinding2.getClass();
                    ((FragmentDevicePairedSetUpBinding) viewDataBinding2).B.J.setVisibility(0);
                    MutableLiveData mutableLiveData = devicePairedSetUpFragment.o0().r;
                    Boolean bool = Boolean.FALSE;
                    mutableLiveData.i(bool);
                    devicePairedSetUpFragment.o0().s.k(bool);
                    devicePairedSetUpFragment.o0().t.k(DevicePairedSetUpFragment.Companion.SCREENS.h);
                    devicePairedSetUpFragment.o0().p.i(null);
                    devicePairedSetUpFragment.o0().r(false);
                    BudsCore.Companion.a().a().l(bTDeviceDetails.h, Attributes.S0, 2);
                    String strX = devicePairedSetUpFragment.x(R.string.welcome_screen_tittle);
                    strX.getClass();
                    String strX2 = devicePairedSetUpFragment.x(R.string.welcome_screen_sub_tittle);
                    strX2.getClass();
                    SlidingDialogDetails slidingDialogDetails = new SlidingDialogDetails(strX, strX2, null, null, null, 60);
                    String strX3 = devicePairedSetUpFragment.x(R.string.welcome_screen_tittle2);
                    strX3.getClass();
                    String strX4 = devicePairedSetUpFragment.x(R.string.welcome_screen_sub_tittle2);
                    strX4.getClass();
                    SliderAdapter sliderAdapter2 = new SliderAdapter(devicePairedSetUpFragment.d0(), CollectionsKt.j(slidingDialogDetails, new SlidingDialogDetails(strX3, strX4, null, null, null, 60)), SliderAdapter.VIEW.g);
                    ViewDataBinding viewDataBinding3 = devicePairedSetUpFragment.l0;
                    viewDataBinding3.getClass();
                    ((FragmentDevicePairedSetUpBinding) viewDataBinding3).B.I.setAdapter(sliderAdapter2);
                    ViewDataBinding viewDataBinding4 = devicePairedSetUpFragment.l0;
                    viewDataBinding4.getClass();
                    DotsIndicator dotsIndicator2 = ((FragmentDevicePairedSetUpBinding) viewDataBinding4).B.B;
                    ViewDataBinding viewDataBinding5 = devicePairedSetUpFragment.l0;
                    viewDataBinding5.getClass();
                    ViewPager2 viewPager4 = ((FragmentDevicePairedSetUpBinding) viewDataBinding5).B.I;
                    viewPager4.getClass();
                    dotsIndicator2.b(viewPager4);
                    ViewDataBinding viewDataBinding6 = devicePairedSetUpFragment.l0;
                    viewDataBinding6.getClass();
                    ((FragmentDevicePairedSetUpBinding) viewDataBinding6).B.I.setUserInputEnabled(false);
                    ViewDataBinding viewDataBinding7 = devicePairedSetUpFragment.l0;
                    viewDataBinding7.getClass();
                    LayoutWelcomeScreenBinding layoutWelcomeScreenBinding = ((FragmentDevicePairedSetUpBinding) viewDataBinding7).B;
                    Set set2 = Utils.a;
                    if (Utils.u()) {
                        ConstraintLayout constraintLayout2 = layoutWelcomeScreenBinding.A;
                        ConstraintLayout constraintLayout3 = layoutWelcomeScreenBinding.z;
                        ViewGroup.LayoutParams layoutParams = constraintLayout2.getLayoutParams();
                        layoutParams.getClass();
                        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                        ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin += 100;
                        layoutWelcomeScreenBinding.A.setLayoutParams(layoutParams2);
                        ViewGroup.LayoutParams layoutParams3 = constraintLayout3.getLayoutParams();
                        layoutParams3.getClass();
                        ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
                        ((ViewGroup.MarginLayoutParams) layoutParams4).bottomMargin += 100;
                        constraintLayout3.setLayoutParams(layoutParams4);
                    }
                    boolean zJ2 = Utils.j();
                    ViewDataBinding viewDataBinding8 = devicePairedSetUpFragment.l0;
                    if (zJ2) {
                        viewDataBinding8.getClass();
                        final LayoutWelcomeScreenBinding layoutWelcomeScreenBinding2 = ((FragmentDevicePairedSetUpBinding) viewDataBinding8).B;
                        DotsIndicator dotsIndicator3 = layoutWelcomeScreenBinding2.H;
                        ViewDataBinding viewDataBinding9 = devicePairedSetUpFragment.l0;
                        viewDataBinding9.getClass();
                        ViewPager2 viewPager5 = ((FragmentDevicePairedSetUpBinding) viewDataBinding9).B.I;
                        viewPager5.getClass();
                        dotsIndicator3.b(viewPager5);
                        layoutWelcomeScreenBinding2.z.setVisibility(4);
                        layoutWelcomeScreenBinding2.A.setVisibility(0);
                        layoutWelcomeScreenBinding2.E.setOnClickListener(new View.OnClickListener() { // from class: g5
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view2) {
                                String str3 = DevicePairedSetUpFragment.t0;
                                DevicePairedSetUpFragment devicePairedSetUpFragment2 = devicePairedSetUpFragment;
                                ViewDataBinding viewDataBinding10 = devicePairedSetUpFragment2.l0;
                                viewDataBinding10.getClass();
                                int currentItem = ((FragmentDevicePairedSetUpBinding) viewDataBinding10).B.I.getCurrentItem();
                                ViewDataBinding viewDataBinding11 = devicePairedSetUpFragment2.l0;
                                viewDataBinding11.getClass();
                                ViewPager2 viewPager6 = ((FragmentDevicePairedSetUpBinding) viewDataBinding11).B.I;
                                viewPager6.getClass();
                                if (currentItem == viewPager6.getChildCount()) {
                                    devicePairedSetUpFragment2.v0(bTDeviceDetails);
                                    return;
                                }
                                LayoutWelcomeScreenBinding layoutWelcomeScreenBinding3 = layoutWelcomeScreenBinding2;
                                ImageButton imageButton6 = layoutWelcomeScreenBinding3.F;
                                ImageButton imageButton7 = layoutWelcomeScreenBinding3.E;
                                imageButton6.setVisibility(0);
                                imageButton7.setRotation(0.0f);
                                imageButton7.setImageResource(R.drawable.ic_done);
                                layoutWelcomeScreenBinding3.G.setImageResource(R.drawable.bg_welcome1);
                                ViewPager2 viewPager7 = layoutWelcomeScreenBinding3.I;
                                viewPager7.setCurrentItem(viewPager7.getCurrentItem() + 1);
                            }
                        });
                        layoutWelcomeScreenBinding2.F.setOnClickListener(new e2(i, layoutWelcomeScreenBinding2));
                    } else {
                        viewDataBinding8.getClass();
                        ((FragmentDevicePairedSetUpBinding) viewDataBinding8).B.z.setVisibility(0);
                        ViewDataBinding viewDataBinding10 = devicePairedSetUpFragment.l0;
                        viewDataBinding10.getClass();
                        ((FragmentDevicePairedSetUpBinding) viewDataBinding10).B.D.setOnClickListener(new p2(devicePairedSetUpFragment, i3, bTDeviceDetails));
                        ViewDataBinding viewDataBinding11 = devicePairedSetUpFragment.l0;
                        viewDataBinding11.getClass();
                        ((FragmentDevicePairedSetUpBinding) viewDataBinding11).B.C.setOnClickListener(new e2(6, devicePairedSetUpFragment));
                    }
                    if (!Utils.u()) {
                        EdgeToEdge.a(devicePairedSetUpFragment.b0(), SystemBarStyle.Companion.a(), SystemBarStyle.Companion.c());
                    }
                }
                return Unit.a;
            case DescriptorProtos.FileDescriptorProto.EDITION_FIELD_NUMBER /* 14 */:
                EqualizerFragment equalizerFragment = (EqualizerFragment) this.g;
                String str3 = (String) this.h;
                Boolean bool2 = (Boolean) obj;
                if (bool2.booleanValue()) {
                    EqualizerViewModel equalizerViewModel = equalizerFragment.r0;
                    if (equalizerViewModel == null) {
                        Intrinsics.f("viewModel");
                        throw null;
                    }
                    equalizerViewModel.p.k(bool2);
                    MotoBudsModel.Companion companion = MotoBudsModel.i;
                    boolean z2 = bool2.booleanValue() && Intrinsics.a(str3, "XT2643-2");
                    EqualizerViewModel equalizerViewModel2 = equalizerFragment.r0;
                    if (equalizerViewModel2 == null) {
                        Intrinsics.f("viewModel");
                        throw null;
                    }
                    equalizerViewModel2.q.k(Boolean.valueOf(z2));
                    equalizerFragment.s0 = 2;
                }
                return Unit.a;
            case DescriptorProtos.FieldOptions.UNVERIFIED_LAZY_FIELD_NUMBER /* 15 */:
                Context context = (Context) this.g;
                String str4 = (String) this.h;
                AppFunctionUriGrant appFunctionUriGrant = (AppFunctionUriGrant) obj;
                appFunctionUriGrant.getClass();
                context.grantUriPermission(str4, appFunctionUriGrant.a, appFunctionUriGrant.b);
                return Unit.a;
            case 16:
                FirmwareDevice firmwareDevice = (FirmwareDevice) this.g;
                Ref.ObjectRef objectRef = (Ref.ObjectRef) this.h;
                FirmwareStateCallback firmwareStateCallback = (FirmwareStateCallback) obj;
                firmwareStateCallback.getClass();
                firmwareStateCallback.e(firmwareDevice, (FirmwareUpgradeData) objectRef.f, true);
                return Unit.a;
            case 17:
                GeminiMetricsDao_Impl geminiMetricsDao_Impl = (GeminiMetricsDao_Impl) this.g;
                GeminiMetricsEntity geminiMetricsEntity = (GeminiMetricsEntity) this.h;
                SQLiteConnection sQLiteConnection6 = (SQLiteConnection) obj;
                sQLiteConnection6.getClass();
                return Long.valueOf(geminiMetricsDao_Impl.b.d(sQLiteConnection6, geminiMetricsEntity));
            case DescriptorProtos.FileOptions.PY_GENERIC_SERVICES_FIELD_NUMBER /* 18 */:
                ((HandlerContext) this.g).h.removeCallbacks((q) this.h);
                return Unit.a;
            case DescriptorProtos.FieldOptions.TARGETS_FIELD_NUMBER /* 19 */:
                Function1 function1 = (Function1) this.g;
                Function1 function2 = (Function1) this.h;
                obj.getClass();
                if (function1 != null) {
                    function1.i(obj);
                }
                function2.i(obj);
                return Unit.a;
            case 20:
                HttpClient httpClient = (HttpClient) this.g;
                HttpResponse httpResponse2 = (HttpResponse) this.h;
                if (((Throwable) obj) != null) {
                    httpClient.n.a(ClientEventsKt.e, httpResponse2);
                }
                return Unit.a;
            case DescriptorProtos.FieldOptions.FEATURES_FIELD_NUMBER /* 21 */:
                IotDeviceDao_Impl iotDeviceDao_Impl = (IotDeviceDao_Impl) this.g;
                IotDevice iotDevice = (IotDevice) this.h;
                SQLiteConnection sQLiteConnection7 = (SQLiteConnection) obj;
                EntityUpsertAdapter entityUpsertAdapter = iotDeviceDao_Impl.b;
                entityUpsertAdapter.getClass();
                sQLiteConnection7.getClass();
                try {
                    jD = entityUpsertAdapter.a.d(sQLiteConnection7, iotDevice);
                    break;
                } catch (SQLException e) {
                    EntityUpsertAdapter.a(e);
                    entityUpsertAdapter.b.c(sQLiteConnection7, iotDevice);
                    jD = -1;
                }
                return Long.valueOf(jD);
            case DescriptorProtos.FieldOptions.FEATURE_SUPPORT_FIELD_NUMBER /* 22 */:
                KSerializer kSerializer = (KSerializer) this.g;
                KSerializer kSerializer2 = (KSerializer) this.h;
                ClassSerialDescriptorBuilder classSerialDescriptorBuilder = (ClassSerialDescriptorBuilder) obj;
                classSerialDescriptorBuilder.getClass();
                classSerialDescriptorBuilder.a("key", kSerializer.getB(), false);
                classSerialDescriptorBuilder.a("value", kSerializer2.getB(), false);
                return Unit.a;
            case DescriptorProtos.FileOptions.DEPRECATED_FIELD_NUMBER /* 23 */:
                MetricsDao_Impl metricsDao_Impl = (MetricsDao_Impl) this.g;
                List list2 = (List) this.h;
                SQLiteConnection sQLiteConnection8 = (SQLiteConnection) obj;
                sQLiteConnection8.getClass();
                metricsDao_Impl.d.d(sQLiteConnection8, list2);
                return Unit.a;
            case 24:
                MetricsDao_Impl metricsDao_Impl2 = (MetricsDao_Impl) this.g;
                MetricsEntity metricsEntity = (MetricsEntity) this.h;
                SQLiteConnection sQLiteConnection9 = (SQLiteConnection) obj;
                sQLiteConnection9.getClass();
                return Long.valueOf(metricsDao_Impl2.b.d(sQLiteConnection9, metricsEntity));
            case 25:
                NavDestination navDestination = (NavDestination) this.g;
                NavControllerImpl navControllerImpl = ((NavController) this.h).b;
                NavOptionsBuilder navOptionsBuilder = (NavOptionsBuilder) obj;
                navOptionsBuilder.getClass();
                NavOptions.Builder builder = navOptionsBuilder.a;
                builder.f = 0;
                builder.g = 0;
                builder.h = -1;
                builder.i = -1;
                if (navDestination instanceof NavGraph) {
                    int i8 = NavDestination.k;
                    for (NavDestination navDestination2 : SequencesKt.f(navDestination, new aa(i2))) {
                        NavDestination navDestinationF = navControllerImpl.f();
                        if (Intrinsics.a(navDestination2, navDestinationF != null ? navDestinationF.h : null)) {
                        }
                    }
                    int i9 = NavGraph.m;
                    navOptionsBuilder.d = ((NavDestination) SequencesKt.j(SequencesKt.f(navControllerImpl.g(), new aa(9)))).g.e;
                    navOptionsBuilder.e = true;
                }
                return Unit.a;
            case 26:
                Navigator navigator = (Navigator) this.g;
                NavOptions navOptions = (NavOptions) this.h;
                NavBackStackEntry navBackStackEntry = (NavBackStackEntry) obj;
                navBackStackEntry.getClass();
                NavBackStackEntryImpl navBackStackEntryImpl = navBackStackEntry.m;
                NavDestination navDestination3 = navBackStackEntry.g;
                if (navDestination3 == null) {
                    navDestination3 = null;
                }
                if (navDestination3 == null || (navDestinationC = navigator.c(navDestination3, navBackStackEntryImpl.a(), navOptions)) == null) {
                    return null;
                }
                return navDestinationC.equals(navDestination3) ? navBackStackEntry : navigator.b().a(navDestinationC, navDestinationC.b(navBackStackEntryImpl.a()));
            case DescriptorProtos.FileOptions.JAVA_STRING_CHECK_UTF8_FIELD_NUMBER /* 27 */:
                byte[] bArr = (byte[]) this.g;
                String str5 = (String) this.h;
                SqlPreparedStatement sqlPreparedStatement = (SqlPreparedStatement) obj;
                sqlPreparedStatement.getClass();
                sqlPreparedStatement.d(0, bArr);
                sqlPreparedStatement.n(1, str5);
                return Unit.a;
            case 28:
                RequestInfoDao_Impl requestInfoDao_Impl = (RequestInfoDao_Impl) this.g;
                RequestInfoEntity requestInfoEntity = (RequestInfoEntity) this.h;
                SQLiteConnection sQLiteConnection10 = (SQLiteConnection) obj;
                sQLiteConnection10.getClass();
                return Long.valueOf(requestInfoDao_Impl.b.d(sQLiteConnection10, requestInfoEntity));
            default:
                final SoundsFragment soundsFragment = (SoundsFragment) this.g;
                ArrayList arrayList4 = (ArrayList) this.h;
                View view2 = (View) obj;
                String str6 = SoundsFragment.y0;
                view2.getClass();
                int i10 = CustomDialogViewBinding.J;
                final CustomDialogViewBinding customDialogViewBinding2 = (CustomDialogViewBinding) DataBindingUtil.a.b(null, view2, R.layout.custom_dialog_view);
                final SliderAdapter sliderAdapter3 = new SliderAdapter(soundsFragment.d0(), arrayList4, SliderAdapter.VIEW.f);
                ViewPager2 viewPager6 = customDialogViewBinding2.I;
                ConstraintLayout constraintLayout4 = customDialogViewBinding2.z;
                viewPager6.setAdapter(sliderAdapter3);
                DotsIndicator dotsIndicator4 = customDialogViewBinding2.B;
                ViewPager2 viewPager7 = customDialogViewBinding2.I;
                viewPager7.getClass();
                dotsIndicator4.b(viewPager7);
                viewPager7.setUserInputEnabled(false);
                customDialogViewBinding2.C.setOnClickListener(new nc(soundsFragment, i));
                Set set3 = Utils.a;
                final boolean zJ3 = Utils.j();
                ConstraintLayout constraintLayout5 = customDialogViewBinding2.A;
                if (zJ3) {
                    constraintLayout5.setVisibility(0);
                    constraintLayout4.setVisibility(8);
                    dotsIndicator4 = customDialogViewBinding2.H;
                    dotsIndicator4.getClass();
                    imageButton = customDialogViewBinding2.F;
                    imageButton.getClass();
                    imageButton2 = customDialogViewBinding2.G;
                    imageButton2.getClass();
                } else {
                    constraintLayout5.setVisibility(8);
                    constraintLayout4.setVisibility(0);
                    imageButton = customDialogViewBinding2.E;
                    imageButton.getClass();
                    imageButton2 = customDialogViewBinding2.D;
                    imageButton2.getClass();
                }
                final ImageButton imageButton6 = imageButton;
                final ImageButton imageButton7 = imageButton2;
                dotsIndicator4.b(viewPager7);
                final int i11 = 1;
                imageButton6.setOnClickListener(new View.OnClickListener() { // from class: f2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view3) {
                        switch (i11) {
                            case 0:
                                CustomDialogViewBinding customDialogViewBinding3 = customDialogViewBinding2;
                                ArrayList arrayList5 = (ArrayList) sliderAdapter3;
                                AudioSharerFragment audioSharerFragment2 = (AudioSharerFragment) soundsFragment;
                                ImageButton imageButton8 = imageButton7;
                                boolean z3 = zJ3;
                                ImageButton imageButton9 = imageButton6;
                                int i12 = AudioSharerFragment.x0;
                                if (customDialogViewBinding3.I.getCurrentItem() < arrayList5.size() - 1) {
                                    imageButton8.setVisibility(0);
                                    if (z3) {
                                        imageButton9.setRotation(0.0f);
                                    }
                                    imageButton9.setImageResource(R.drawable.ic_done_indicator_black);
                                    int currentItem = customDialogViewBinding3.I.getCurrentItem() + 1;
                                    customDialogViewBinding3.I.setCurrentItem(currentItem);
                                    audioSharerFragment2.v0().o = currentItem;
                                    return;
                                }
                                MotoBudsPreferencesManager motoBudsPreferencesManager = audioSharerFragment2.t0;
                                if (motoBudsPreferencesManager == null) {
                                    Intrinsics.f("motoBudsPreferencesManager");
                                    throw null;
                                }
                                motoBudsPreferencesManager.f().edit().putBoolean("audio_share_tutorial_shown", true).apply();
                                AudioShareViewModel audioShareViewModelV0 = audioSharerFragment2.v0();
                                audioShareViewModelV0.n = false;
                                audioShareViewModelV0.o = 0;
                                audioShareViewModelV0.l.k(Boolean.FALSE);
                                AdaptiveAlertDialog adaptiveAlertDialog = audioSharerFragment2.u0;
                                if (adaptiveAlertDialog != null) {
                                    adaptiveAlertDialog.b();
                                }
                                audioSharerFragment2.u0 = null;
                                return;
                            default:
                                CustomDialogViewBinding customDialogViewBinding4 = customDialogViewBinding2;
                                SliderAdapter sliderAdapter4 = (SliderAdapter) sliderAdapter3;
                                SoundsFragment soundsFragment2 = (SoundsFragment) soundsFragment;
                                ImageButton imageButton10 = imageButton7;
                                boolean z4 = zJ3;
                                ImageButton imageButton11 = imageButton6;
                                String str7 = SoundsFragment.y0;
                                ViewPager2 viewPager8 = customDialogViewBinding4.I;
                                if (viewPager8.getCurrentItem() != sliderAdapter4.d.size() - 1) {
                                    imageButton10.setVisibility(0);
                                    if (z4) {
                                        imageButton11.setRotation(0.0f);
                                    }
                                    imageButton11.setImageResource(R.drawable.ic_done_indicator);
                                    viewPager8.setCurrentItem(viewPager8.getCurrentItem() + 1);
                                    return;
                                }
                                ViewDataBinding viewDataBinding12 = soundsFragment2.l0;
                                viewDataBinding12.getClass();
                                ((FragmentSoundBinding) viewDataBinding12).z(Boolean.FALSE);
                                soundsFragment2.w0(false, true, false);
                                MotoBudsPreferencesManager motoBudsPreferencesManager2 = soundsFragment2.u0;
                                if (motoBudsPreferencesManager2 == null) {
                                    Intrinsics.f("mMotoBudsPreferencesManager");
                                    throw null;
                                }
                                motoBudsPreferencesManager2.y("alert_dialog_mutex_hi_res");
                                AdaptiveAlertDialog adaptiveAlertDialog2 = soundsFragment2.k0;
                                if (adaptiveAlertDialog2 != null) {
                                    adaptiveAlertDialog2.b();
                                }
                                soundsFragment2.k0 = null;
                                return;
                        }
                    }
                });
                imageButton7.setOnClickListener(new View.OnClickListener() { // from class: qc
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view3) {
                        String str7 = SoundsFragment.y0;
                        imageButton7.setVisibility(8);
                        ImageButton imageButton8 = imageButton6;
                        imageButton8.setImageResource(R.drawable.ic_right_indicator);
                        if (zJ3) {
                            imageButton8.setRotation(180.0f);
                        }
                        ViewPager2 viewPager8 = customDialogViewBinding2.I;
                        viewPager8.setCurrentItem(viewPager8.getCurrentItem() - 1);
                    }
                });
                return Unit.a;
        }
    }
}
