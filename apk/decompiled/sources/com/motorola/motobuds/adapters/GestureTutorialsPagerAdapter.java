package com.motorola.motobuds.adapters;

import android.content.Context;
import android.database.DataSetObserver;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.motorola.motobuds.R;
import com.motorola.motobuds.data.model.GestureType;
import com.motorola.motobuds.features.BudsFeature;
import com.motorola.motobuds.features.BudsFeatureManager;
import com.motorola.motobuds.features.FeaturesConfigManager;
import com.motorola.motobuds.features.GestureConfig;
import java.util.HashMap;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/adapters/GestureTutorialsPagerAdapter;", "Landroidx/viewpager/widget/PagerAdapter;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
public final class GestureTutorialsPagerAdapter extends PagerAdapter {
    public final Context c;
    public final String d;
    public final BudsFeatureManager e;
    public final HashMap f = new HashMap();

    public GestureTutorialsPagerAdapter(Context context, String str, BudsFeatureManager budsFeatureManager) {
        this.c = context;
        this.d = str;
        this.e = budsFeatureManager;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final void a(ViewPager viewPager, Object obj) {
        viewPager.getClass();
        obj.getClass();
        viewPager.removeView((View) obj);
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int c() {
        GestureType.LongPress longPress = GestureType.LongPress.b;
        BudsFeatureManager budsFeatureManager = this.e;
        String str = this.d;
        return (budsFeatureManager.h(str, longPress) && budsFeatureManager.f(str, BudsFeature.ACTIVE_NOISE_CANCELLATION, null)) ? 2 : 1;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final int d(Object obj) {
        obj.getClass();
        return -2;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final Object e(ViewPager viewPager, int i) {
        boolean z;
        Integer variant;
        Integer variant2;
        Context context = this.c;
        Object systemService = context.getSystemService("layout_inflater");
        systemService.getClass();
        LayoutInflater layoutInflater = (LayoutInflater) systemService;
        View viewInflate = i == 0 ? layoutInflater.inflate(R.layout.layout_gesture_tutorial_action, (ViewGroup) null) : layoutInflater.inflate(R.layout.layout_gesture_tutorial_action2, (ViewGroup) null);
        Object obj = this.f.get(Integer.valueOf(i));
        boolean z2 = true;
        if (i == 0) {
            ImageView imageView = (ImageView) viewInflate.findViewById(R.id.iv_play_pause);
            TextView textView = (TextView) viewInflate.findViewById(R.id.tvTitle);
            GestureType.SingleTap singleTap = GestureType.SingleTap.b;
            BudsFeatureManager budsFeatureManager = this.e;
            String str = this.d;
            boolean zH = budsFeatureManager.h(str, singleTap);
            FeaturesConfigManager featuresConfigManager = budsFeatureManager.b;
            GestureConfig gestureConfigC = featuresConfigManager.c(str);
            boolean z3 = (gestureConfigC == null || (variant2 = gestureConfigC.getVariant()) == null || variant2.intValue() != 0) ? false : true;
            GestureConfig gestureConfigC2 = featuresConfigManager.c(str);
            boolean z4 = (gestureConfigC2 == null || (variant = gestureConfigC2.getVariant()) == null || variant.intValue() != 1) ? false : true;
            boolean z5 = obj instanceof SingleTapState;
            boolean z6 = z5 || (obj == null && zH);
            boolean z7 = obj instanceof DoubleTapState;
            if (!z7 && (obj != null || zH)) {
                z2 = false;
            }
            if (z6) {
                if (z3) {
                    textView.setText(context.getString(R.string.single_tap_on_the_earbud));
                } else if (z4) {
                    textView.setText(context.getString(R.string.single_press_on_the_earbud));
                }
            } else if (z2) {
                if (z3) {
                    textView.setText(context.getString(R.string.double_tap_on_the_earbud));
                } else if (z4) {
                    textView.setText(context.getString(R.string.double_press_on_the_earbud));
                }
            }
            if (z5) {
                z = ((SingleTapState) obj).a;
            } else {
                z = z7 ? ((DoubleTapState) obj).a : false;
            }
            if (z) {
                imageView.setImageResource(R.drawable.ic_pause);
            } else {
                imageView.setImageResource(R.drawable.ic_play);
            }
        } else if (i == 1 && (obj instanceof LongPressState)) {
            ImageView imageView2 = (ImageView) viewInflate.findViewById(R.id.iv_anc_on);
            ImageView imageView3 = (ImageView) viewInflate.findViewById(R.id.iv_anc_off);
            LongPressState longPressState = (LongPressState) obj;
            imageView2.setImageResource(longPressState.a ? R.drawable.ic_anc_on_selected : R.drawable.ic_anc_on);
            imageView3.setImageResource(longPressState.b ? R.drawable.ic_anc_off_selected : R.drawable.ic_anc_off);
        }
        viewPager.addView(viewInflate, 0);
        viewInflate.getClass();
        return viewInflate;
    }

    @Override // androidx.viewpager.widget.PagerAdapter
    public final boolean f(View view, Object obj) {
        view.getClass();
        obj.getClass();
        return view == obj;
    }

    public final void k(int i, Object obj) {
        this.f.put(Integer.valueOf(i), obj);
        synchronized (this) {
            try {
                DataSetObserver dataSetObserver = this.b;
                if (dataSetObserver != null) {
                    dataSetObserver.onChanged();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        this.a.notifyChanged();
    }
}
