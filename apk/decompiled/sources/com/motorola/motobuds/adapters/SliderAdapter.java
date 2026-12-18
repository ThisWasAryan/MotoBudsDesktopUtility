package com.motorola.motobuds.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.AssetManagerUtil;
import com.motorola.motobuds.data.SlidingDialogDetails;
import com.motorola.motobuds.databinding.LayoutCustomDialogBinding;
import com.motorola.motobuds.databinding.LayoutPageSliderBinding;
import com.motorola.motobuds.layouts.MotoBudsImageView;
import defpackage.y5;
import java.io.IOException;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0002\u0003\u0004¨\u0006\u0005"}, d2 = {"Lcom/motorola/motobuds/adapters/SliderAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/motorola/motobuds/adapters/SliderAdapter$ViewHolder;", "VIEW", "ViewHolder", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class SliderAdapter extends RecyclerView.Adapter<ViewHolder> {
    public final Context c;
    public final ArrayList d;
    public final VIEW e;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/adapters/SliderAdapter$VIEW;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class VIEW {
        public static final VIEW f;
        public static final VIEW g;
        public static final /* synthetic */ VIEW[] h;
        public static final /* synthetic */ EnumEntries i;

        static {
            VIEW view = new VIEW("DIALOG_VIEW", 0);
            f = view;
            VIEW view2 = new VIEW("PAGE_VIEW", 1);
            g = view2;
            VIEW[] viewArr = {view, view2};
            h = viewArr;
            i = EnumEntriesKt.a(viewArr);
        }

        public static VIEW valueOf(String str) {
            return (VIEW) Enum.valueOf(VIEW.class, str);
        }

        public static VIEW[] values() {
            return (VIEW[]) h.clone();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/adapters/SliderAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public final class ViewHolder extends RecyclerView.ViewHolder {
        public final /* synthetic */ SliderAdapter t;

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
        public static final /* synthetic */ class WhenMappings {
            static {
                int[] iArr = new int[VIEW.values().length];
                try {
                    iArr[0] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    VIEW view = VIEW.f;
                    iArr[1] = 2;
                } catch (NoSuchFieldError unused2) {
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(SliderAdapter sliderAdapter, View view) {
            super(view);
            view.getClass();
            this.t = sliderAdapter;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(k = 3, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final /* synthetic */ class WhenMappings {
        static {
            int[] iArr = new int[VIEW.values().length];
            try {
                iArr[0] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                VIEW view = VIEW.f;
                iArr[1] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public SliderAdapter(Context context, ArrayList arrayList, VIEW view) {
        this.c = context;
        this.d = arrayList;
        this.e = view;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int e() {
        return this.d.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void n(RecyclerView.ViewHolder viewHolder, int i) throws IOException {
        ViewHolder viewHolder2 = (ViewHolder) viewHolder;
        View view = viewHolder2.a;
        SliderAdapter sliderAdapter = viewHolder2.t;
        ArrayList arrayList = sliderAdapter.d;
        VIEW view2 = this.e;
        view2.getClass();
        int iOrdinal = view2.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                y5.d();
                return;
            }
            view.getClass();
            SlidingDialogDetails slidingDialogDetails = (SlidingDialogDetails) arrayList.get(i);
            TextView textView = (TextView) view.findViewById(R.id.tvDesc);
            TextView textView2 = (TextView) view.findViewById(R.id.tvTitleText);
            ImageView imageView = (ImageView) view.findViewById(R.id.tvImageView);
            textView2.setText(slidingDialogDetails.a);
            textView.setText(slidingDialogDetails.b);
            Integer num = slidingDialogDetails.c;
            if (num != null) {
                imageView.setImageResource(num.intValue());
                return;
            }
            return;
        }
        view.getClass();
        SlidingDialogDetails slidingDialogDetails2 = (SlidingDialogDetails) arrayList.get(i);
        TextView textView3 = (TextView) view.findViewById(R.id.tvDesc);
        TextView textView4 = (TextView) view.findViewById(R.id.tvTitleText);
        MotoBudsImageView motoBudsImageView = (MotoBudsImageView) view.findViewById(R.id.tvImageView);
        String str = slidingDialogDetails2.a;
        Integer num2 = slidingDialogDetails2.c;
        AssetManagerUtil.IMAGE image = slidingDialogDetails2.f;
        textView4.setText(str);
        textView3.setText(slidingDialogDetails2.b);
        String str2 = slidingDialogDetails2.d;
        if (str2 == null || str2.length() == 0 || image == null) {
            if (num2 != null) {
                ViewGroup.LayoutParams layoutParams = motoBudsImageView.getLayoutParams();
                layoutParams.height = -2;
                motoBudsImageView.setLayoutParams(layoutParams);
                motoBudsImageView.setImageResource(num2.intValue());
                return;
            }
            return;
        }
        int dimensionPixelSize = sliderAdapter.c.getResources().getDimensionPixelSize(R.dimen.size_212dp);
        ViewGroup.LayoutParams layoutParams2 = motoBudsImageView.getLayoutParams();
        layoutParams2.height = dimensionPixelSize;
        motoBudsImageView.setLayoutParams(layoutParams2);
        motoBudsImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        motoBudsImageView.setImageSrc(image);
        String str3 = slidingDialogDetails2.e;
        if (str3 == null) {
            str3 = "0";
        }
        motoBudsImageView.d(str2, str3);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder o(ViewGroup viewGroup, int i) {
        ViewDataBinding viewDataBinding;
        viewGroup.getClass();
        int iOrdinal = this.e.ordinal();
        if (iOrdinal == 0) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
            int i2 = LayoutCustomDialogBinding.z;
            DataBinderMapperImpl dataBinderMapperImpl = DataBindingUtil.a;
            viewDataBinding = (LayoutCustomDialogBinding) ViewDataBinding.m(layoutInflaterFrom, R.layout.layout_custom_dialog, viewGroup, false, null);
            viewDataBinding.getClass();
        } else {
            if (iOrdinal != 1) {
                y5.d();
                return null;
            }
            LayoutInflater layoutInflaterFrom2 = LayoutInflater.from(viewGroup.getContext());
            int i3 = LayoutPageSliderBinding.z;
            DataBinderMapperImpl dataBinderMapperImpl2 = DataBindingUtil.a;
            viewDataBinding = (LayoutPageSliderBinding) ViewDataBinding.m(layoutInflaterFrom2, R.layout.layout_page_slider, viewGroup, false, null);
            viewDataBinding.getClass();
        }
        View view = viewDataBinding.j;
        view.getClass();
        return new ViewHolder(this, view);
    }
}
