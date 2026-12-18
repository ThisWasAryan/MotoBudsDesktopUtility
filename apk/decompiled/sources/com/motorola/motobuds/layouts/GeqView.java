package com.motorola.motobuds.layouts;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.compose.foundation.layout.WindowInsetsSides;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.h6ah4i.android.widget.verticalseekbar.VerticalSeekBar;
import com.h6ah4i.android.widget.verticalseekbar.VerticalSeekBarWrapper;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.Logger;
import com.motorola.motobuds.databinding.GeqViewBinding;
import com.motorola.motobuds.layouts.CurveView;
import com.motorola.motobuds.layouts.GeqView;
import com.motorola.motobuds.viewmodel.EqualizerViewModel;
import defpackage.a7;
import defpackage.c7;
import defpackage.e3;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.EmptyList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
@StabilityInferred
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001:\u0004/012B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\u0015¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\u00020\n2\u0006\u0010\u0018\u001a\u00020\b¢\u0006\u0004\b\u0019\u0010\fJ\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u0015\u0010\"\u001a\b\u0018\u00010!R\u00020\u0000H\u0002¢\u0006\u0004\b\"\u0010#J\u0011\u0010%\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b%\u0010&R*\u0010+\u001a\u00020'2\u0006\u0010(\u001a\u00020'8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u00063"}, d2 = {"Lcom/motorola/motobuds/layouts/GeqView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "color", "", "setCurveColor", "(I)V", "", "", "getValues", "()[Ljava/lang/Float;", "Lcom/motorola/motobuds/layouts/GeqView$ValuesChangedListener;", "listener", "setValuesChangedListener", "(Lcom/motorola/motobuds/layouts/GeqView$ValuesChangedListener;)V", "Lcom/motorola/motobuds/layouts/GeqView$InteractionListener;", "setInteractionListener", "(Lcom/motorola/motobuds/layouts/GeqView$InteractionListener;)V", "newPresetId", "setPreset", "Landroid/widget/TextView;", "getLabelResetView", "()Landroid/widget/TextView;", "Lcom/motorola/motobuds/viewmodel/EqualizerViewModel;", "viewModel", "setViewModel", "(Lcom/motorola/motobuds/viewmodel/EqualizerViewModel;)V", "Lcom/motorola/motobuds/layouts/GeqView$GeqAdapter;", "getGeqAdapter", "()Lcom/motorola/motobuds/layouts/GeqView$GeqAdapter;", "", "getGeqCurve", "()Ljava/lang/Object;", "", "value", "H", "Z", "isViolin", "()Z", "setViolin", "(Z)V", "GeqAdapter", "ValuesChangedListener", "InteractionListener", "Companion", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
@SourceDebugExtension
public final class GeqView extends ConstraintLayout {
    public static final /* synthetic */ int N = 0;
    public int A;
    public final GeqViewBinding B;
    public int C;
    public int D;
    public int E;
    public EqualizerViewModel F;
    public Integer G;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public boolean isViolin;
    public final int[] I;
    public final int[] J;
    public final int[] K;
    public final int[] L;
    public final int[] M;
    public Float[] x;
    public ValuesChangedListener y;
    public InteractionListener z;

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\b\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\u0007R\u0014\u0010\t\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\u0007R\u0014\u0010\n\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0007R\u0014\u0010\f\u001a\u00020\u00058\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u0007¨\u0006\r"}, d2 = {"Lcom/motorola/motobuds/layouts/GeqView$Companion;", "", "", "UPDATE_DELAY", "J", "", "DEFAULT_GAIN_TO_RATIO_OFFSET", "F", "DEFAULT_GAIN_TO_RATIO_DIVISOR", "VIOLIN_CURVE_MAP_NUMERATOR", "VIOLIN_CURVE_MAP_DIVISOR", "CURVE_Y_SCALE_FACTOR", "CURVE_Y_HEADROOM_FACTOR", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public static final class Companion {
        public static final int a(float f, boolean z) {
            int i = GeqView.N;
            return z ? RangesKt.c(MathKt.b((f - (-10.0f)) / 1.0f), 0, 20) : (int) (((double) (f - (-3.0f))) * 16.666666666666668d);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u0010\u0012\f\u0012\n0\u0002R\u00060\u0000R\u00020\u00030\u0001:\u0001\u0004¨\u0006\u0005"}, d2 = {"Lcom/motorola/motobuds/layouts/GeqView$GeqAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/motorola/motobuds/layouts/GeqView$GeqAdapter$MyViewHolder;", "Lcom/motorola/motobuds/layouts/GeqView;", "MyViewHolder", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    @SourceDebugExtension
    public final class GeqAdapter extends RecyclerView.Adapter<MyViewHolder> {
        public Float[] c;
        public final Function0 d;
        public final RecyclerView e;
        public final int f;
        public final int g;
        public final int h;
        public ValuesChangedListener i;
        public InteractionListener j;
        public final Handler k;
        public int l;
        public boolean m;
        public Integer n;
        public final GeqView$GeqAdapter$sendUpdates$1 o;
        public final /* synthetic */ GeqView p;

        /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
        @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/motorola/motobuds/layouts/GeqView$GeqAdapter$MyViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
        public final class MyViewHolder extends RecyclerView.ViewHolder {
            public final VerticalSeekBarWrapper t;

            public MyViewHolder(LinearLayout linearLayout) {
                super(linearLayout);
                View viewFindViewById = linearLayout.findViewById(R.id.seekBarWrapper);
                viewFindViewById.getClass();
                this.t = (VerticalSeekBarWrapper) viewFindViewById;
            }
        }

        /* JADX WARN: Type inference failed for: r1v3, types: [com.motorola.motobuds.layouts.GeqView$GeqAdapter$sendUpdates$1] */
        public GeqAdapter(GeqView geqView, Float[] fArr, Function0 function0, RecyclerView recyclerView, int i, int i2, int i3) {
            fArr.getClass();
            recyclerView.getClass();
            this.p = geqView;
            this.c = fArr;
            this.d = function0;
            this.e = recyclerView;
            this.f = i;
            this.g = i2;
            this.h = i3;
            this.k = new Handler();
            this.m = true;
            this.o = new Runnable() { // from class: com.motorola.motobuds.layouts.GeqView$GeqAdapter$sendUpdates$1
                @Override // java.lang.Runnable
                public final void run() {
                    GeqView.GeqAdapter geqAdapter = this.f;
                    GeqView.GeqAdapter.w(geqAdapter);
                    geqAdapter.k.postDelayed(this, 300L);
                }
            };
        }

        public static final void w(GeqAdapter geqAdapter) {
            ValuesChangedListener valuesChangedListener;
            GeqView geqView = geqAdapter.p;
            int i = GeqView.N;
            if (geqView.A != 63 || (valuesChangedListener = geqAdapter.i) == null) {
                return;
            }
            valuesChangedListener.a();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final int e() {
            return this.c.length;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final void n(RecyclerView.ViewHolder viewHolder, final int i) {
            MyViewHolder myViewHolder = (MyViewHolder) viewHolder;
            View view = myViewHolder.a;
            VerticalSeekBarWrapper verticalSeekBarWrapper = myViewHolder.t;
            int width = this.e.getWidth();
            GeqView geqView = this.p;
            Resources resources = geqView.getResources();
            GeqViewBinding geqViewBinding = geqView.B;
            float f = resources.getDisplayMetrics().density;
            int i2 = (int) (this.h * f);
            int length = width > 0 ? width / this.c.length : 0;
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams != null && length > 0) {
                layoutParams.width = length;
                view.setLayoutParams(layoutParams);
            }
            int i3 = length > 0 ? length / 2 : (int) (this.g * f);
            ViewGroup.LayoutParams layoutParams2 = geqViewBinding.z.getLayoutParams();
            layoutParams2.getClass();
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
            marginLayoutParams.setMarginStart(i3);
            marginLayoutParams.setMarginEnd(i3);
            marginLayoutParams.height = i2;
            geqViewBinding.z.setLayoutParams(marginLayoutParams);
            VerticalSeekBar verticalSeekBar = (VerticalSeekBar) verticalSeekBarWrapper.findViewById(R.id.seekBar);
            Context context = verticalSeekBarWrapper.getContext();
            context.getClass();
            int i4 = (int) (this.f * context.getResources().getDisplayMetrics().density);
            verticalSeekBarWrapper.setPadding(i4, verticalSeekBarWrapper.getPaddingTop(), i4, verticalSeekBarWrapper.getPaddingBottom());
            verticalSeekBarWrapper.requestLayout();
            verticalSeekBarWrapper.invalidate();
            verticalSeekBar.setMax(geqView.isViolin ? 20 : 100);
            int i5 = GeqView.N;
            verticalSeekBar.setProgress(Companion.a(this.c[i].floatValue(), geqView.isViolin));
            this.d.invoke();
            boolean z = this.m;
            verticalSeekBar.setEnabled(z);
            verticalSeekBar.setClickable(z);
            verticalSeekBar.setFocusable(z);
            if (z) {
                verticalSeekBar.setOnTouchListener(null);
            } else {
                verticalSeekBar.setOnTouchListener(new c7(0));
            }
            Integer num = this.n;
            if (num != null) {
                int iIntValue = num.intValue();
                verticalSeekBar.setProgressTintList(ColorStateList.valueOf(iIntValue));
                verticalSeekBar.setThumbTintList(ColorStateList.valueOf(iIntValue));
            }
            verticalSeekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.motorola.motobuds.layouts.GeqView$GeqAdapter$onBindViewHolder$1$2
                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public final void onProgressChanged(SeekBar seekBar, int i6, boolean z2) {
                    if (z2) {
                        int i7 = i;
                        GeqView.GeqAdapter geqAdapter = this.a;
                        geqAdapter.y(i6, i7);
                        geqAdapter.d.invoke();
                    }
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public final void onStartTrackingTouch(SeekBar seekBar) {
                    GeqView.GeqAdapter geqAdapter = this.a;
                    geqAdapter.l++;
                    GeqView.GeqAdapter.w(geqAdapter);
                    geqAdapter.k.postDelayed(geqAdapter.o, 300L);
                }

                @Override // android.widget.SeekBar.OnSeekBarChangeListener
                public final void onStopTrackingTouch(SeekBar seekBar) {
                    GeqView.InteractionListener interactionListener;
                    GeqView.GeqAdapter geqAdapter = this.a;
                    geqAdapter.l--;
                    geqAdapter.k.removeCallbacks(geqAdapter.o);
                    GeqView.GeqAdapter.w(geqAdapter);
                    if (geqAdapter.l != 0 || (interactionListener = geqAdapter.j) == null) {
                        return;
                    }
                    interactionListener.a();
                }
            });
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        public final RecyclerView.ViewHolder o(ViewGroup viewGroup, int i) {
            viewGroup.getClass();
            View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.geq_seekbar, viewGroup, false);
            viewInflate.getClass();
            return new MyViewHolder((LinearLayout) viewInflate);
        }

        public final void x(boolean z) {
            int length = this.c.length;
            for (int i = 0; i < length; i++) {
                i(i);
            }
            this.m = z;
        }

        public final void y(int i, int i2) {
            if (i2 >= 0) {
                Float[] fArr = this.c;
                if (i2 < fArr.length) {
                    int i3 = GeqView.N;
                    fArr[i2] = Float.valueOf((float) (this.p.isViolin ? (i * 1.0f) - 10.0f : (((double) i) / 16.666666666666668d) - 3.0d));
                }
            }
        }
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Lcom/motorola/motobuds/layouts/GeqView$InteractionListener;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public interface InteractionListener {
        void a();
    }

    /* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bf\u0018\u00002\u00020\u0001¨\u0006\u0002À\u0006\u0003"}, d2 = {"Lcom/motorola/motobuds/layouts/GeqView$ValuesChangedListener;", "", "MotoBuds_rowRelease"}, k = 1, mv = {2, 3, 0}, xi = WindowInsetsSides.e)
    public interface ValuesChangedListener {
        void a();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GeqView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        this.A = 63;
        this.C = 6;
        this.D = 16;
        this.E = 230;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        int i = GeqViewBinding.H;
        DataBinderMapperImpl dataBinderMapperImpl = DataBindingUtil.a;
        GeqViewBinding geqViewBinding = (GeqViewBinding) ViewDataBinding.m(layoutInflaterFrom, R.layout.geq_view, this, true, null);
        geqViewBinding.getClass();
        this.B = geqViewBinding;
        this.I = new int[]{40, 40, 40, 42, 45, 50, 60, 70, 77, 80};
        this.J = new int[]{70, 70, 70, 67, 57, 45, 40, 40, 40, 40};
        this.K = new int[]{88, 83, 79, 70, 50, 40, 34, 30, 31, 33};
        this.L = new int[]{35, 35, 35, 39, 49, 70, 74, 65, 61, 60};
        this.M = new int[]{50, 50, 50, 50, 50, 50, 50, 50, 50, 50};
    }

    private final GeqAdapter getGeqAdapter() {
        RecyclerView.Adapter adapter = this.B.G.getAdapter();
        if (adapter instanceof GeqAdapter) {
            return (GeqAdapter) adapter;
        }
        return null;
    }

    private final Object getGeqCurve() {
        Float[] fArrP;
        GeqAdapter geqAdapter;
        View view;
        int i = this.A;
        int[] iArr = this.J;
        Unit unit = Unit.a;
        if (i == 1) {
            EqualizerViewModel equalizerViewModel = this.F;
            if (equalizerViewModel == null || !Intrinsics.a(equalizerViewModel.q.d(), Boolean.TRUE)) {
                i(this.I);
            } else {
                i(iArr);
            }
            GeqAdapter geqAdapter2 = getGeqAdapter();
            if (geqAdapter2 != null) {
                geqAdapter2.x(false);
                return unit;
            }
        } else if (i == 2) {
            EqualizerViewModel equalizerViewModel2 = this.F;
            if (equalizerViewModel2 == null || !Intrinsics.a(equalizerViewModel2.q.d(), Boolean.TRUE)) {
                i(iArr);
            } else {
                i(this.K);
            }
            GeqAdapter geqAdapter3 = getGeqAdapter();
            if (geqAdapter3 != null) {
                geqAdapter3.x(false);
                return unit;
            }
        } else if (i == 3) {
            i(this.L);
            GeqAdapter geqAdapter4 = getGeqAdapter();
            if (geqAdapter4 != null) {
                geqAdapter4.x(false);
                return unit;
            }
        } else if (i == 4) {
            i(this.M);
            GeqAdapter geqAdapter5 = getGeqAdapter();
            if (geqAdapter5 != null) {
                geqAdapter5.x(false);
                return unit;
            }
        } else {
            if (i != 63) {
                return 0;
            }
            EqualizerViewModel equalizerViewModel3 = this.F;
            if (equalizerViewModel3 != null && (fArrP = equalizerViewModel3.p()) != null && (geqAdapter = getGeqAdapter()) != null) {
                boolean z = Logger.a;
                Log.d(Logger.Companion.a(), "Custom Equaliser pref, values=".concat(ArraysKt.I(62, fArrP)));
                int iMin = Math.min(fArrP.length, geqAdapter.c.length);
                for (int i2 = 0; i2 < iMin; i2++) {
                    int iA = Companion.a(fArrP[i2].floatValue(), this.isViolin);
                    if (i2 >= 0 && i2 < geqAdapter.c.length) {
                        geqAdapter.y(iA, i2);
                        RecyclerView.ViewHolder viewHolderF = geqAdapter.e.F(i2);
                        VerticalSeekBar verticalSeekBar = (viewHolderF == null || (view = viewHolderF.a) == null) ? null : (VerticalSeekBar) view.findViewById(R.id.seekBar);
                        if (verticalSeekBar != null) {
                            verticalSeekBar.setProgress(iA);
                        }
                        geqAdapter.d.invoke();
                        geqAdapter.i(i2);
                    }
                }
            }
            GeqAdapter geqAdapter6 = getGeqAdapter();
            if (geqAdapter6 != null) {
                geqAdapter6.x(true);
                return unit;
            }
        }
        return null;
    }

    @NotNull
    public final TextView getLabelResetView() {
        TextView textView = this.B.E;
        textView.getClass();
        return textView;
    }

    @NotNull
    public final Float[] getValues() {
        int i = this.isViolin ? 5 : 10;
        if (this.x == null) {
            Float[] fArr = new Float[i];
            for (int i2 = 0; i2 < i; i2++) {
                fArr[i2] = Float.valueOf(0.0f);
            }
            this.x = fArr;
        }
        Float[] fArr2 = this.x;
        if (fArr2 != null) {
            return fArr2;
        }
        Intrinsics.f("slidesValues");
        throw null;
    }

    public final void i(int[] iArr) {
        GeqAdapter geqAdapter = getGeqAdapter();
        if (geqAdapter == null) {
            return;
        }
        Function0 function0 = geqAdapter.d;
        Float[] fArr = geqAdapter.c;
        int i = 0;
        if (fArr.length == 5) {
            while (i < 5) {
                int i2 = (i * 2) + 1;
                int iB = MathKt.b(((i2 < 0 || i2 >= iArr.length) ? 50 : iArr[i2]) * 0.2f);
                if (i >= 0 && i < geqAdapter.c.length) {
                    geqAdapter.y(iB, i);
                    function0.invoke();
                    geqAdapter.i(i);
                }
                i++;
            }
            return;
        }
        int iMin = Math.min(iArr.length, fArr.length);
        while (i < iMin) {
            int i3 = iArr[i];
            if (i >= 0 && i < geqAdapter.c.length) {
                geqAdapter.y(i3, i);
                function0.invoke();
                geqAdapter.i(i);
            }
            i++;
        }
    }

    @Override // android.view.View
    public final boolean isPressed() {
        boolean zIsPressed = super.isPressed();
        RecyclerView.Adapter adapter = this.B.G.getAdapter();
        if (adapter instanceof GeqAdapter) {
            return (((GeqAdapter) adapter).l > 0) | zIsPressed;
        }
        return zIsPressed;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        final int i5;
        final int i6;
        super.onSizeChanged(i, i2, i3, i4);
        final int i7 = 210;
        if ((840 > i2 || i2 >= 901) && ((930 > i2 || i2 >= 1001) && ((1030 > i2 || i2 >= 1111) && (1130 > i2 || i2 >= 1301)))) {
            i7 = 230;
        }
        if (i2 > 1050) {
            i5 = 14;
        } else {
            i5 = (910 > i2 || i2 >= 1051) ? 18 : 16;
        }
        if (i2 > 1050) {
            i6 = 1;
        } else {
            i6 = (910 > i2 || i2 >= 1051) ? 6 : 3;
        }
        this.C = i6;
        this.D = i5;
        this.E = i7;
        postDelayed(new Runnable() { // from class: z6
            @Override // java.lang.Runnable
            public final void run() {
                final GeqView geqView = this.f;
                GeqViewBinding geqViewBinding = geqView.B;
                if (geqView.x != null) {
                    RecyclerView recyclerView = geqViewBinding.G;
                    CurveView curveView = geqViewBinding.z;
                    if (recyclerView.getAdapter() != null) {
                        float f = geqView.getResources().getDisplayMetrics().density;
                        final int i8 = i7;
                        ViewGroup.LayoutParams layoutParams = curveView.getLayoutParams();
                        layoutParams.getClass();
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        marginLayoutParams.height = (int) (i8 * f);
                        curveView.setLayoutParams(marginLayoutParams);
                        final RecyclerView recyclerView2 = geqViewBinding.G;
                        recyclerView2.getClass();
                        final RecyclerView.LayoutManager layoutManager = recyclerView2.getLayoutManager();
                        final int i9 = i6;
                        final int i10 = i5;
                        recyclerView2.post(new Runnable() { // from class: b7
                            @Override // java.lang.Runnable
                            public final void run() {
                                GeqView geqView2 = geqView;
                                Float[] fArr = geqView2.x;
                                if (fArr == null) {
                                    Intrinsics.f("slidesValues");
                                    throw null;
                                }
                                a7 a7Var = new a7(geqView2, 1);
                                RecyclerView recyclerView3 = recyclerView2;
                                GeqView.GeqAdapter geqAdapter = new GeqView.GeqAdapter(geqView2, fArr, a7Var, recyclerView3, i9, i10, i8);
                                Integer num = geqView2.G;
                                if (num != null) {
                                    geqAdapter.n = Integer.valueOf(num.intValue());
                                    geqAdapter.h();
                                }
                                recyclerView3.setLayoutFrozen(false);
                                recyclerView3.f0(geqAdapter, true);
                                recyclerView3.Y(true);
                                recyclerView3.requestLayout();
                                if (layoutManager == null) {
                                    geqView2.getContext();
                                    recyclerView3.setLayoutManager(new LinearLayoutManager(0));
                                }
                                recyclerView3.setHasFixedSize(true);
                                geqView2.t();
                                geqView2.q();
                            }
                        });
                    }
                }
            }
        }, 150L);
    }

    public final void p() {
        RecyclerView recyclerView = this.B.G;
        recyclerView.getClass();
        ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = -1;
            recyclerView.setLayoutParams(layoutParams);
        }
        if (recyclerView.getAdapter() != null) {
            boolean z = Logger.a;
            Log.d(Logger.Companion.a(), "initRecyclerView: update adapter");
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            adapter.getClass();
            GeqAdapter geqAdapter = (GeqAdapter) adapter;
            Float[] fArr = this.x;
            if (fArr == null) {
                Intrinsics.f("slidesValues");
                throw null;
            }
            geqAdapter.c = fArr;
            geqAdapter.h();
            return;
        }
        boolean z2 = Logger.a;
        String strA = Logger.Companion.a();
        Float[] fArr2 = this.x;
        if (fArr2 == null) {
            Intrinsics.f("slidesValues");
            throw null;
        }
        Log.d(strA, "initRecyclerView: init adapter. slidesValues size: " + fArr2.length);
        Float[] fArr3 = this.x;
        if (fArr3 == null) {
            Intrinsics.f("slidesValues");
            throw null;
        }
        GeqAdapter geqAdapter2 = new GeqAdapter(this, fArr3, new a7(this, 0), recyclerView, this.C, this.D, this.E);
        Integer num = this.G;
        if (num != null) {
            geqAdapter2.n = Integer.valueOf(num.intValue());
            geqAdapter2.h();
        }
        recyclerView.setAdapter(geqAdapter2);
        recyclerView.getContext();
        recyclerView.setLayoutManager(new LinearLayoutManager(0));
        recyclerView.setHasFixedSize(true);
        t();
        q();
    }

    public final void q() {
        GeqAdapter geqAdapter = getGeqAdapter();
        if (geqAdapter != null) {
            ValuesChangedListener valuesChangedListener = this.y;
            if (valuesChangedListener != null) {
                geqAdapter.i = valuesChangedListener;
            }
            InteractionListener interactionListener = this.z;
            if (interactionListener != null) {
                geqAdapter.j = interactionListener;
            }
        }
    }

    public final void r(Float[] fArr, boolean z) {
        GeqAdapter geqAdapter;
        if (fArr == null || fArr.length == 0) {
            boolean z2 = Logger.a;
            Log.d(Logger.Companion.a(), "setValues, null values");
            return;
        }
        boolean z3 = Logger.a;
        Log.d(Logger.Companion.a(), "setValues, values=" + ArraysKt.I(62, fArr) + ", notify=" + z);
        int i = this.isViolin ? 5 : 10;
        Float[] fArr2 = this.x;
        int i2 = 0;
        if (fArr2 == null || fArr2.length != i) {
            Float[] fArr3 = new Float[i];
            while (i2 < i) {
                Float f = (Float) ArraysKt.B(i2, fArr);
                fArr3[i2] = Float.valueOf(f != null ? f.floatValue() : 0.0f);
                i2++;
            }
            this.x = fArr3;
            p();
        } else {
            int iMin = Math.min(fArr.length, fArr2.length);
            while (i2 < iMin) {
                Float[] fArr4 = this.x;
                if (fArr4 == null) {
                    Intrinsics.f("slidesValues");
                    throw null;
                }
                fArr4[i2] = fArr[i2];
                if (z && (geqAdapter = getGeqAdapter()) != null) {
                    geqAdapter.i(i2);
                }
                i2++;
            }
        }
        if (z) {
            this.B.G.invalidate();
        }
    }

    public final void s() {
        List<Pair<Float, Float>> list;
        float f;
        float f2;
        GeqViewBinding geqViewBinding = this.B;
        RecyclerView recyclerView = geqViewBinding.G;
        CurveView curveView = geqViewBinding.z;
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        GeqAdapter geqAdapter = adapter instanceof GeqAdapter ? (GeqAdapter) adapter : null;
        if (geqAdapter == null) {
            return;
        }
        int width = curveView.getWidth();
        int height = curveView.getHeight();
        Float[] fArr = geqAdapter.c;
        if (fArr.length <= 1) {
            list = EmptyList.f;
        } else {
            float length = width / (fArr.length - 1);
            GeqView geqView = geqAdapter.p;
            ArrayList arrayList = new ArrayList(fArr.length);
            int length2 = fArr.length;
            int i = 0;
            int i2 = 0;
            while (i < length2) {
                int i3 = i2 + 1;
                float fFloatValue = fArr[i].floatValue();
                if (geqView.isViolin) {
                    f = fFloatValue + 33.333332f;
                    f2 = 45.833336f;
                } else {
                    f = fFloatValue + 10.0f;
                    f2 = 13.75f;
                }
                float f3 = f / f2;
                float f4 = height;
                float f5 = (1.0f - f3) * f4 * 1.835f;
                float f6 = f4 / 2.0f;
                arrayList.add(new Pair(Float.valueOf(i2 * length), Float.valueOf(e3.a(f5, f6, 0.92f, f6))));
                i++;
                i2 = i3;
            }
            list = arrayList;
        }
        curveView.setProgressPoints(list);
    }

    public final void setCurveColor(int color) {
        this.G = Integer.valueOf(color);
        GeqViewBinding geqViewBinding = this.B;
        geqViewBinding.z.setCurveColor(color);
        GeqAdapter geqAdapter = getGeqAdapter();
        if (geqAdapter != null) {
            geqAdapter.n = Integer.valueOf(color);
            geqAdapter.h();
        }
        geqViewBinding.E.setTextColor(color);
        geqViewBinding.B.setTextColor(color);
        geqViewBinding.F.setTextColor(color);
    }

    public final void setInteractionListener(@NotNull InteractionListener listener) {
        listener.getClass();
        boolean z = Logger.a;
        Log.d(Logger.Companion.a(), "setInteractionListener");
        this.z = listener;
        GeqAdapter geqAdapter = getGeqAdapter();
        if (geqAdapter != null) {
            geqAdapter.j = listener;
        }
    }

    public final void setPreset(int newPresetId) {
        if (newPresetId >= 0) {
            this.A = newPresetId;
            t();
        }
    }

    public final void setValuesChangedListener(@NotNull ValuesChangedListener listener) {
        listener.getClass();
        boolean z = Logger.a;
        Log.d(Logger.Companion.a(), "setValuesChangedListener");
        this.y = listener;
        GeqAdapter geqAdapter = getGeqAdapter();
        if (geqAdapter != null) {
            geqAdapter.i = listener;
        }
    }

    public final void setViewModel(@NotNull EqualizerViewModel viewModel) {
        viewModel.getClass();
        this.F = viewModel;
    }

    public final void setViolin(boolean z) {
        this.isViolin = z;
        t();
    }

    public final void t() {
        Float f;
        boolean z = this.A == 63;
        boolean z2 = Logger.a;
        e3.A("updateUi, isCurrentPresetManual=", Logger.Companion.a(), z);
        GeqViewBinding geqViewBinding = this.B;
        geqViewBinding.D.setText(R.string.decibel_plus);
        geqViewBinding.C.setText(R.string.decibel_minus);
        int i = this.isViolin ? 5 : 10;
        Float[] fArr = this.x;
        if (fArr == null || fArr.length != i) {
            EqualizerViewModel equalizerViewModel = this.F;
            Float[] fArrP = equalizerViewModel != null ? equalizerViewModel.p() : null;
            Float[] fArr2 = new Float[i];
            for (int i2 = 0; i2 < i; i2++) {
                fArr2[i2] = Float.valueOf((fArrP == null || (f = (Float) ArraysKt.B(i2, fArrP)) == null) ? 0.0f : f.floatValue());
            }
            this.x = fArr2;
            p();
        }
        getGeqCurve();
    }
}
