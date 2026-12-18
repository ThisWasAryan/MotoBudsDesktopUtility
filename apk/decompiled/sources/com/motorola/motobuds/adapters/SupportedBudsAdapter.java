package com.motorola.motobuds.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.ListAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.AssetManagerUtil;
import com.motorola.motobuds.data.SupportedBud;
import com.motorola.motobuds.data.SupportedBudsListItem;
import com.motorola.motobuds.layouts.MotoBudsImageView;
import defpackage.p2;
import defpackage.y5;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0004\u0004\u0005\u0006\u0007¨\u0006\b"}, d2 = {"Lcom/motorola/motobuds/adapters/SupportedBudsAdapter;", "Landroidx/recyclerview/widget/ListAdapter;", "Lcom/motorola/motobuds/data/SupportedBudsListItem;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "Companion", "HeaderViewHolder", "BudViewHolder", "SupportedBudsDiffCallback", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class SupportedBudsAdapter extends ListAdapter<SupportedBudsListItem, RecyclerView.ViewHolder> {
    public final Function1 e;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @StabilityInferred
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/adapters/SupportedBudsAdapter$BudViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class BudViewHolder extends RecyclerView.ViewHolder {
        public final MotoBudsImageView t;
        public final TextView u;

        public BudViewHolder(View view) {
            super(view);
            View viewFindViewById = view.findViewById(R.id.img_bud);
            viewFindViewById.getClass();
            this.t = (MotoBudsImageView) viewFindViewById;
            View viewFindViewById2 = view.findViewById(R.id.tv_bud_name);
            viewFindViewById2.getClass();
            this.u = (TextView) viewFindViewById2;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0005\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, d2 = {"Lcom/motorola/motobuds/adapters/SupportedBudsAdapter$Companion;", "", "", "TYPE_HEADER", "I", "TYPE_BUD", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @StabilityInferred
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/adapters/SupportedBudsAdapter$HeaderViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class HeaderViewHolder extends RecyclerView.ViewHolder {
        public final TextView t;

        public HeaderViewHolder(View view) {
            super(view);
            View viewFindViewById = view.findViewById(R.id.tvHeaderTitle);
            viewFindViewById.getClass();
            this.t = (TextView) viewFindViewById;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, d2 = {"Lcom/motorola/motobuds/adapters/SupportedBudsAdapter$SupportedBudsDiffCallback;", "Landroidx/recyclerview/widget/DiffUtil$ItemCallback;", "Lcom/motorola/motobuds/data/SupportedBudsListItem;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class SupportedBudsDiffCallback extends DiffUtil.ItemCallback<SupportedBudsListItem> {
        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final boolean a(Object obj, Object obj2) {
            return ((SupportedBudsListItem) obj).equals((SupportedBudsListItem) obj2);
        }

        @Override // androidx.recyclerview.widget.DiffUtil.ItemCallback
        public final boolean b(Object obj, Object obj2) {
            SupportedBudsListItem supportedBudsListItem = (SupportedBudsListItem) obj;
            SupportedBudsListItem supportedBudsListItem2 = (SupportedBudsListItem) obj2;
            if ((supportedBudsListItem instanceof SupportedBudsListItem.Header) && (supportedBudsListItem2 instanceof SupportedBudsListItem.Header)) {
                return ((SupportedBudsListItem.Header) supportedBudsListItem).a == ((SupportedBudsListItem.Header) supportedBudsListItem2).a;
            }
            if (!(supportedBudsListItem instanceof SupportedBudsListItem.BudItem) || !(supportedBudsListItem2 instanceof SupportedBudsListItem.BudItem)) {
                return false;
            }
            SupportedBud supportedBud = ((SupportedBudsListItem.BudItem) supportedBudsListItem).a;
            String str = supportedBud.b;
            SupportedBud supportedBud2 = ((SupportedBudsListItem.BudItem) supportedBudsListItem2).a;
            return Intrinsics.a(str, supportedBud2.b) && supportedBud.c.equals(supportedBud2.c);
        }
    }

    public SupportedBudsAdapter(Function1 function1) {
        super(new SupportedBudsDiffCallback());
        this.e = function1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int g(int i) {
        SupportedBudsListItem supportedBudsListItem = (SupportedBudsListItem) this.c.f.get(i);
        if (supportedBudsListItem instanceof SupportedBudsListItem.Header) {
            return 0;
        }
        if (supportedBudsListItem instanceof SupportedBudsListItem.BudItem) {
            return 1;
        }
        y5.d();
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void n(RecyclerView.ViewHolder viewHolder, int i) throws IOException {
        SupportedBudsListItem supportedBudsListItem = (SupportedBudsListItem) this.c.f.get(i);
        if (viewHolder instanceof HeaderViewHolder) {
            SupportedBudsListItem.Header header = supportedBudsListItem instanceof SupportedBudsListItem.Header ? (SupportedBudsListItem.Header) supportedBudsListItem : null;
            if (header != null) {
                ((HeaderViewHolder) viewHolder).t.setText(header.a);
                return;
            }
            return;
        }
        if (viewHolder instanceof BudViewHolder) {
            SupportedBudsListItem.BudItem budItem = supportedBudsListItem instanceof SupportedBudsListItem.BudItem ? (SupportedBudsListItem.BudItem) supportedBudsListItem : null;
            if (budItem != null) {
                SupportedBud supportedBud = budItem.a;
                BudViewHolder budViewHolder = (BudViewHolder) viewHolder;
                MotoBudsImageView motoBudsImageView = budViewHolder.t;
                motoBudsImageView.setImageSrc(AssetManagerUtil.IMAGE.BUDS_COMBINED);
                motoBudsImageView.d(supportedBud.b, supportedBud.c);
                budViewHolder.u.setText(supportedBud.a);
                viewHolder.a.setOnClickListener(new p2(this, 5, supportedBud));
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder o(ViewGroup viewGroup, int i) {
        viewGroup.getClass();
        if (i == 0) {
            View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_supported_buds_header, viewGroup, false);
            viewInflate.getClass();
            return new HeaderViewHolder(viewInflate);
        }
        View viewInflate2 = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_supported_bud, viewGroup, false);
        viewInflate2.getClass();
        return new BudViewHolder(viewInflate2);
    }
}
