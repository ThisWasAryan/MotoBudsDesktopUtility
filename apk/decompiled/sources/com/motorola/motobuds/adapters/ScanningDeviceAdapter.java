package com.motorola.motobuds.adapters;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.cardview.widget.CardView;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.motorola.motobuds.R;
import com.motorola.motobuds.data.BTDeviceDetails;
import com.motorola.motobuds.databinding.LayoutScanDeviceDetailsItemBinding;
import com.motorola.motobuds.interfaces.DevicePairingListener;
import defpackage.p2;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001\u0003¨\u0006\u0004"}, d2 = {"Lcom/motorola/motobuds/adapters/ScanningDeviceAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/motorola/motobuds/adapters/ScanningDeviceAdapter$DeviceViewHolder;", "DeviceViewHolder", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class ScanningDeviceAdapter extends RecyclerView.Adapter<DeviceViewHolder> {
    public ArrayList c;
    public final DevicePairingListener d;
    public boolean e = true;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/adapters/ScanningDeviceAdapter$DeviceViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public final class DeviceViewHolder extends RecyclerView.ViewHolder {
        public static final /* synthetic */ int v = 0;
        public final LayoutScanDeviceDetailsItemBinding t;

        public DeviceViewHolder(LayoutScanDeviceDetailsItemBinding layoutScanDeviceDetailsItemBinding) {
            super(layoutScanDeviceDetailsItemBinding.j);
            this.t = layoutScanDeviceDetailsItemBinding;
        }
    }

    public ScanningDeviceAdapter(ArrayList arrayList, DevicePairingListener devicePairingListener) {
        this.c = arrayList;
        this.d = devicePairingListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int e() {
        return this.c.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void n(RecyclerView.ViewHolder viewHolder, int i) throws IOException {
        DeviceViewHolder deviceViewHolder = (DeviceViewHolder) viewHolder;
        BTDeviceDetails bTDeviceDetails = (BTDeviceDetails) this.c.get(i);
        ScanningDeviceAdapter scanningDeviceAdapter = ScanningDeviceAdapter.this;
        LayoutScanDeviceDetailsItemBinding layoutScanDeviceDetailsItemBinding = deviceViewHolder.t;
        CardView cardView = layoutScanDeviceDetailsItemBinding.A;
        cardView.getClass();
        cardView.setVisibility(bTDeviceDetails != null ? 0 : 8);
        if (bTDeviceDetails != null && !bTDeviceDetails.equals(layoutScanDeviceDetailsItemBinding.C)) {
            layoutScanDeviceDetailsItemBinding.z(bTDeviceDetails);
            layoutScanDeviceDetailsItemBinding.B.d(bTDeviceDetails.i, bTDeviceDetails.j);
            layoutScanDeviceDetailsItemBinding.j.setOnClickListener(new p2(scanningDeviceAdapter, 4, bTDeviceDetails));
        }
        layoutScanDeviceDetailsItemBinding.z.setVisibility(scanningDeviceAdapter.e ? 0 : 8);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder o(ViewGroup viewGroup, int i) {
        viewGroup.getClass();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
        int i2 = LayoutScanDeviceDetailsItemBinding.D;
        DataBinderMapperImpl dataBinderMapperImpl = DataBindingUtil.a;
        LayoutScanDeviceDetailsItemBinding layoutScanDeviceDetailsItemBinding = (LayoutScanDeviceDetailsItemBinding) ViewDataBinding.m(layoutInflaterFrom, R.layout.layout_scan_device_details_item, viewGroup, false, null);
        layoutScanDeviceDetailsItemBinding.getClass();
        return new DeviceViewHolder(layoutScanDeviceDetailsItemBinding);
    }
}
