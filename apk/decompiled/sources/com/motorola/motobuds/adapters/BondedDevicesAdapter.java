package com.motorola.motobuds.adapters;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothManager;
import android.content.Context;
import android.content.res.ColorStateList;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.content.ContextCompat;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.card.MaterialCardView;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.BudsAccentColorManager;
import com.motorola.motobuds.common.DisplayUtil;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.common.MotoBudsPreferencesManager;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.data.BTDeviceDetails;
import com.motorola.motobuds.data.BTDeviceState;
import com.motorola.motobuds.databinding.LayoutDeviceDetailsItemBinding;
import com.motorola.motobuds.layouts.MarqueeTextView;
import com.motorola.motobuds.layouts.MotoBudsImageView;
import defpackage.c;
import defpackage.e2;
import defpackage.i5;
import defpackage.o;
import defpackage.p2;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptySet;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lcom/motorola/motobuds/adapters/BondedDevicesAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/motorola/motobuds/adapters/BondedDevicesAdapter$ViewHolder;", "Companion", "ViewHolder", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class BondedDevicesAdapter extends RecyclerView.Adapter<ViewHolder> {
    public static final String o;
    public final Fragment c;
    public final MotoBudsPreferencesManager d;
    public LayoutDeviceDetailsItemBinding e;
    public i5 f;
    public c g;
    public o h;
    public final ArrayList i;
    public String j;
    public boolean k;
    public final ArrayList l;
    public final ArrayList m;
    public final Lazy n;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/motorola/motobuds/adapters/BondedDevicesAdapter$Companion;", "", "", "TAG", "Ljava/lang/String;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/adapters/BondedDevicesAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public final class ViewHolder extends RecyclerView.ViewHolder {
        public static final /* synthetic */ int v = 0;
        public final LayoutDeviceDetailsItemBinding t;
        public final /* synthetic */ BondedDevicesAdapter u;

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[BTDeviceState.values().length];
                try {
                    BTDeviceState bTDeviceState = BTDeviceState.f;
                    iArr[0] = 1;
                } catch (NoSuchFieldError unused) {
                }
                a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(BondedDevicesAdapter bondedDevicesAdapter, LayoutDeviceDetailsItemBinding layoutDeviceDetailsItemBinding) {
            super(layoutDeviceDetailsItemBinding.j);
            layoutDeviceDetailsItemBinding.getClass();
            this.u = bondedDevicesAdapter;
            this.t = layoutDeviceDetailsItemBinding;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void q(BTDeviceDetails bTDeviceDetails) throws IOException {
            LayoutDeviceDetailsItemBinding layoutDeviceDetailsItemBinding = this.t;
            View view = layoutDeviceDetailsItemBinding.j;
            AppCompatImageView appCompatImageView = layoutDeviceDetailsItemBinding.C;
            MotoBudsImageView motoBudsImageView = layoutDeviceDetailsItemBinding.B;
            MarqueeTextView marqueeTextView = layoutDeviceDetailsItemBinding.D;
            MaterialCardView materialCardView = layoutDeviceDetailsItemBinding.z;
            Context context = view.getContext();
            MaterialCardView materialCardView2 = layoutDeviceDetailsItemBinding.A;
            materialCardView2.getClass();
            Object[] objArr = 0;
            materialCardView2.setVisibility(bTDeviceDetails != null ? 0 : 8);
            materialCardView.getClass();
            materialCardView.setVisibility(bTDeviceDetails == null ? 0 : 8);
            ColorStateList colorStateListValueOf = ColorStateList.valueOf(ContextCompat.c(context, R.color.dynamic_surface_container));
            colorStateListValueOf.getClass();
            BondedDevicesAdapter bondedDevicesAdapter = this.u;
            boolean z = bondedDevicesAdapter.k;
            int i = 1;
            if (bTDeviceDetails != null) {
                String str = bTDeviceDetails.h;
                layoutDeviceDetailsItemBinding.z(bTDeviceDetails);
                motoBudsImageView.d(bTDeviceDetails.i, bTDeviceDetails.j);
                motoBudsImageView.setBackgroundResource(R.drawable.bg_card_rounded);
                layoutDeviceDetailsItemBinding.j.setOnClickListener(new p2(bondedDevicesAdapter, objArr == true ? 1 : 0, bTDeviceDetails));
                if (bondedDevicesAdapter.d.j(str) || bTDeviceDetails.k != BTDeviceState.f) {
                    marqueeTextView.setText(WhenMappings.a[bTDeviceDetails.k.ordinal()] == 1 ? context.getString(R.string.connected) : context.getString(R.string.connection_text_disconnected));
                    appCompatImageView.setVisibility(8);
                } else {
                    marqueeTextView.setText(context.getString(R.string.set_up_subtitle_device_list_item_text));
                    appCompatImageView.setVisibility(0);
                }
                context.getClass();
                marqueeTextView.setSelected(DisplayUtil.c(context));
                boolean zEquals = str.equals(bondedDevicesAdapter.j);
                if (z) {
                    materialCardView2.setCardBackgroundColor(ColorStateList.valueOf(ContextCompat.c(context, R.color.dynamic_light_50_percent_card_bg)));
                    materialCardView2.setCardForegroundColor(ColorStateList.valueOf(ContextCompat.c(context, android.R.color.transparent)));
                } else {
                    materialCardView2.setCardBackgroundColor(colorStateListValueOf);
                    materialCardView2.setStrokeColor(ContextCompat.c(context, R.color.dynamic_border));
                }
                if (zEquals) {
                    Set set = Utils.a;
                    boolean z2 = (context.getResources().getConfiguration().uiMode & 48) == 32;
                    ConcurrentHashMap concurrentHashMap = BudsAccentColorManager.a;
                    materialCardView2.setStrokeColor(BudsAccentColorManager.a(bTDeviceDetails.i, bTDeviceDetails.j, z2));
                } else {
                    materialCardView2.setStrokeColor(ContextCompat.c(context, R.color.dynamic_border));
                }
            } else {
                if (z) {
                    materialCardView.setCardBackgroundColor(ColorStateList.valueOf(ContextCompat.c(context, R.color.dynamic_light_50_percent_card_bg)));
                } else {
                    materialCardView.setCardBackgroundColor(colorStateListValueOf);
                }
                materialCardView.setStrokeColor(ContextCompat.c(context, R.color.dynamic_border));
                materialCardView.setOnClickListener(new e2(i, bondedDevicesAdapter));
            }
            Set set2 = Utils.a;
            context.getClass();
            materialCardView2.setStrokeWidth(Utils.b(context, 1.0f));
            materialCardView.setStrokeWidth(Utils.b(context, 1.0f));
            layoutDeviceDetailsItemBinding.g();
        }
    }

    static {
        boolean z = Logger.a;
        o = Logger.Companion.a();
    }

    public BondedDevicesAdapter(Fragment fragment, MotoBudsPreferencesManager motoBudsPreferencesManager) {
        fragment.getClass();
        this.c = fragment;
        this.d = motoBudsPreferencesManager;
        this.i = new ArrayList();
        this.l = new ArrayList();
        this.m = new ArrayList();
        this.n = LazyKt.b(new o(8, this));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int e() {
        return this.i.size() + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void n(RecyclerView.ViewHolder viewHolder, int i) throws IOException {
        ViewHolder viewHolder2 = (ViewHolder) viewHolder;
        ArrayList arrayList = this.i;
        if (i < arrayList.size()) {
            viewHolder2.q((BTDeviceDetails) arrayList.get(i));
        } else {
            viewHolder2.q(null);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder o(ViewGroup viewGroup, int i) {
        viewGroup.getClass();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        int i2 = LayoutDeviceDetailsItemBinding.F;
        DataBinderMapperImpl dataBinderMapperImpl = DataBindingUtil.a;
        LayoutDeviceDetailsItemBinding layoutDeviceDetailsItemBinding = (LayoutDeviceDetailsItemBinding) ViewDataBinding.m(layoutInflaterFrom, R.layout.layout_device_details_item, viewGroup, false, null);
        layoutDeviceDetailsItemBinding.getClass();
        this.e = layoutDeviceDetailsItemBinding;
        LayoutDeviceDetailsItemBinding layoutDeviceDetailsItemBinding2 = this.e;
        if (layoutDeviceDetailsItemBinding2 != null) {
            return new ViewHolder(this, layoutDeviceDetailsItemBinding2);
        }
        Intrinsics.f("binding");
        throw null;
    }

    public final void w(HashSet hashSet, HashSet hashSet2) throws IOException {
        Set<BluetoothDevice> bondedDevices;
        BluetoothAdapter adapter;
        hashSet.getClass();
        hashSet2.getClass();
        ArrayList arrayList = new ArrayList(CollectionsKt.b0(hashSet, new BondedDevicesAdapter$setData$$inlined$sortedBy$1()));
        ArrayList arrayList2 = new ArrayList(CollectionsKt.b0(hashSet2, new BondedDevicesAdapter$setData$$inlined$sortedBy$2()));
        BluetoothManager bluetoothManager = (BluetoothManager) this.n.getValue();
        if (bluetoothManager == null || (adapter = bluetoothManager.getAdapter()) == null || (bondedDevices = adapter.getBondedDevices()) == null) {
            bondedDevices = EmptySet.f;
        }
        ArrayList arrayList3 = new ArrayList();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            BTDeviceDetails bTDeviceDetails = (BTDeviceDetails) obj;
            Set<BluetoothDevice> set = bondedDevices;
            if (!(set instanceof Collection) || !set.isEmpty()) {
                Iterator<T> it = set.iterator();
                do {
                    if (it.hasNext()) {
                    }
                } while (!Intrinsics.a(((BluetoothDevice) it.next()).getAddress(), bTDeviceDetails.h));
            }
            arrayList3.add(bTDeviceDetails);
        }
        arrayList.removeAll(arrayList3);
        int size2 = arrayList2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            BTDeviceDetails bTDeviceDetails2 = (BTDeviceDetails) obj2;
            Set<BluetoothDevice> set2 = bondedDevices;
            if (!(set2 instanceof Collection) || !set2.isEmpty()) {
                Iterator<T> it2 = set2.iterator();
                do {
                    if (it2.hasNext()) {
                    }
                } while (!Intrinsics.a(((BluetoothDevice) it2.next()).getAddress(), bTDeviceDetails2.h));
            }
            arrayList3.add(bTDeviceDetails2);
        }
        arrayList2.removeAll(arrayList3);
        ArrayList arrayList4 = this.i;
        boolean zIsEmpty = arrayList4.isEmpty();
        ArrayList arrayList5 = this.m;
        ArrayList arrayList6 = this.l;
        if (zIsEmpty) {
            arrayList6.clear();
            arrayList5.clear();
            arrayList6.addAll(arrayList);
            arrayList5.addAll(arrayList2);
            arrayList4.addAll(arrayList6);
            arrayList4.addAll(arrayList5);
            h();
            c cVar = this.g;
            if (cVar != null) {
                cVar.i(-1);
                return;
            }
            return;
        }
        try {
            ArrayList arrayList7 = new ArrayList();
            arrayList7.addAll(arrayList);
            arrayList7.addAll(arrayList2);
            for (BTDeviceDetails bTDeviceDetails3 : CollectionsKt.V(CollectionsKt.M(arrayList4, CollectionsKt.o0(arrayList7)))) {
                Set<BluetoothDevice> set3 = bondedDevices;
                if (!(set3 instanceof Collection) || !set3.isEmpty()) {
                    Iterator<T> it3 = set3.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            if (Intrinsics.a(((BluetoothDevice) it3.next()).getAddress(), bTDeviceDetails3.h)) {
                            }
                        }
                    }
                }
                int iIndexOf = arrayList4.indexOf(bTDeviceDetails3);
                if (iIndexOf != -1) {
                    arrayList4.remove(iIndexOf);
                    l(iIndexOf);
                }
            }
            ArrayList arrayList8 = new ArrayList();
            int size3 = arrayList4.size();
            int i3 = 0;
            while (i3 < size3) {
                Object obj3 = arrayList4.get(i3);
                i3++;
                if (((BTDeviceDetails) obj3).k == BTDeviceState.f) {
                    arrayList8.add(obj3);
                }
            }
            ArrayList arrayList9 = new ArrayList();
            int size4 = arrayList4.size();
            int i4 = 0;
            while (i4 < size4) {
                Object obj4 = arrayList4.get(i4);
                i4++;
                if (((BTDeviceDetails) obj4).k == BTDeviceState.g) {
                    arrayList9.add(obj4);
                }
            }
            List<BTDeviceDetails> listB0 = CollectionsKt.b0(CollectionsKt.M(arrayList, CollectionsKt.o0(arrayList8)), new BondedDevicesAdapter$setData$$inlined$sortedBy$3());
            int size5 = arrayList8.size();
            int iMax = -1;
            for (BTDeviceDetails bTDeviceDetails4 : listB0) {
                iMax = Math.max(iMax, size5);
                if (Intrinsics.a(bTDeviceDetails4.h, ((BTDeviceDetails) arrayList4.get(size5)).h)) {
                    arrayList4.remove(size5);
                    l(size5);
                    Log.d(o, "start index connected is " + size5);
                }
                String str = bTDeviceDetails4.h;
                int size6 = arrayList4.size();
                int i5 = 0;
                int i6 = 0;
                while (true) {
                    if (i5 >= size6) {
                        i6 = -1;
                        break;
                    }
                    Object obj5 = arrayList4.get(i5);
                    int i7 = i5 + 1;
                    if (Intrinsics.a(((BTDeviceDetails) obj5).h, str)) {
                        break;
                    }
                    i6++;
                    i5 = i7;
                }
                if (i6 != -1) {
                    arrayList4.remove(i6);
                    l(i6);
                }
                arrayList4.add(size5, bTDeviceDetails4);
                k(size5);
                size5++;
            }
            List<BTDeviceDetails> listB1 = CollectionsKt.b0(CollectionsKt.M(arrayList2, CollectionsKt.o0(arrayList9)), new BondedDevicesAdapter$setData$$inlined$sortedBy$4());
            int size7 = arrayList4.size();
            for (BTDeviceDetails bTDeviceDetails5 : listB1) {
                iMax = Math.max(iMax, size7 + 2);
                if (Intrinsics.a(bTDeviceDetails5.h, ((BTDeviceDetails) arrayList4.get(size7)).h)) {
                    arrayList4.remove(size7);
                    l(size7);
                }
                arrayList4.add(size7, bTDeviceDetails5);
                k(size7);
                size7++;
            }
            c cVar2 = this.g;
            if (cVar2 != null) {
                cVar2.i(Integer.valueOf(iMax));
            }
        } catch (Exception e) {
            e.printStackTrace();
            arrayList4.clear();
            arrayList6.clear();
            arrayList5.clear();
            arrayList6.addAll(arrayList);
            arrayList5.addAll(arrayList2);
            arrayList4.addAll(arrayList6);
            arrayList4.addAll(arrayList5);
            h();
            c cVar3 = this.g;
            if (cVar3 != null) {
                cVar3.i(-1);
            }
        }
    }

    public final void x(String str) {
        String str2 = this.j;
        if (Intrinsics.a(str2, str)) {
            return;
        }
        this.j = str;
        ArrayList arrayList = this.i;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                i2 = -1;
                break;
            }
            Object obj = arrayList.get(i3);
            i3++;
            if (Intrinsics.a(((BTDeviceDetails) obj).h, str2)) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 != -1) {
            i(i2);
        }
        int size2 = arrayList.size();
        int i4 = 0;
        while (true) {
            if (i4 >= size2) {
                i = -1;
                break;
            }
            Object obj2 = arrayList.get(i4);
            i4++;
            if (Intrinsics.a(((BTDeviceDetails) obj2).h, str)) {
                break;
            } else {
                i++;
            }
        }
        if (i != -1) {
            i(i);
        }
    }
}
