package com.motorola.motobuds.databinding;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ObservableField;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.adapters.TextViewBindingAdapter;
import androidx.lifecycle.MutableLiveData;
import com.motorola.motobuds.R;
import com.motorola.motobuds.common.Utils;
import com.motorola.motobuds.layouts.AutoScaleTextView;
import com.motorola.motobuds.layouts.MotoBudsImageView;
import com.motorola.motobuds.viewmodel.BudsDetailedInfoViewModel;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-5ed79a32fc7baa14ff2f1d69acfef5f332bb5cec416c70943678b2bc6b1e0763 */
/* JADX INFO: loaded from: classes2.dex */
public class CaseOpenLayoutBindingImpl extends CaseOpenLayoutBinding {
    public static final SparseIntArray d0;
    public final LinearLayout W;
    public final LinearLayout X;
    public final AppCompatImageView Y;
    public final LinearLayout Z;
    public final AppCompatImageView a0;
    public long b0;
    public long c0;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        d0 = sparseIntArray;
        sparseIntArray.put(R.id.open_case_layout, 23);
        sparseIntArray.put(R.id.soundBose, 24);
        sparseIntArray.put(R.id.battery_layout, 25);
        sparseIntArray.put(R.id.guideline_buds_left, 26);
        sparseIntArray.put(R.id.guideline_buds_right, 27);
        sparseIntArray.put(R.id.disabled_view, 28);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public CaseOpenLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view) {
        Object[] objArrP = ViewDataBinding.p(dataBindingComponent, view, 29, null, d0);
        AppCompatImageView appCompatImageView = (AppCompatImageView) objArrP[16];
        AutoScaleTextView autoScaleTextView = (AutoScaleTextView) objArrP[2];
        AutoScaleTextView autoScaleTextView2 = (AutoScaleTextView) objArrP[15];
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) objArrP[14];
        LinearLayout linearLayout = (LinearLayout) objArrP[11];
        AppCompatImageView appCompatImageView3 = (AppCompatImageView) objArrP[13];
        MotoBudsImageView motoBudsImageView = (MotoBudsImageView) objArrP[4];
        AppCompatImageView appCompatImageView4 = (AppCompatImageView) objArrP[3];
        AppCompatImageView appCompatImageView5 = (AppCompatImageView) objArrP[9];
        LinearLayout linearLayout2 = (LinearLayout) objArrP[5];
        AppCompatImageView appCompatImageView6 = (AppCompatImageView) objArrP[7];
        AutoScaleTextView autoScaleTextView3 = (AutoScaleTextView) objArrP[10];
        LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) objArrP[1];
        super(dataBindingComponent, view, appCompatImageView, autoScaleTextView, autoScaleTextView2, appCompatImageView2, linearLayout, appCompatImageView3, motoBudsImageView, appCompatImageView4, appCompatImageView5, linearLayout2, appCompatImageView6, autoScaleTextView3, linearLayoutCompat, (AppCompatImageView) objArrP[19], (LinearLayout) objArrP[17], (AppCompatImageView) objArrP[21], (AutoScaleTextView) objArrP[22], (AppCompatImageView) objArrP[24]);
        this.b0 = -1L;
        this.c0 = -1L;
        this.z.setTag(null);
        this.A.setTag(null);
        this.B.setTag(null);
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        this.H.setTag(null);
        this.I.setTag(null);
        this.J.setTag(null);
        this.K.setTag(null);
        ((ConstraintLayout) objArrP[0]).setTag(null);
        LinearLayout linearLayout3 = (LinearLayout) objArrP[12];
        this.W = linearLayout3;
        linearLayout3.setTag(null);
        LinearLayout linearLayout4 = (LinearLayout) objArrP[18];
        this.X = linearLayout4;
        linearLayout4.setTag(null);
        AppCompatImageView appCompatImageView7 = (AppCompatImageView) objArrP[20];
        this.Y = appCompatImageView7;
        appCompatImageView7.setTag(null);
        LinearLayout linearLayout5 = (LinearLayout) objArrP[6];
        this.Z = linearLayout5;
        linearLayout5.setTag(null);
        AppCompatImageView appCompatImageView8 = (AppCompatImageView) objArrP[8];
        this.a0 = appCompatImageView8;
        appCompatImageView8.setTag(null);
        this.L.setTag(null);
        this.M.setTag(null);
        this.N.setTag(null);
        this.O.setTag(null);
        this.P.setTag(null);
        view.setTag(R.id.dataBinding, this);
        n();
    }

    @Override // com.motorola.motobuds.databinding.CaseOpenLayoutBinding
    public final void A(Boolean bool) throws Throwable {
        this.R = bool;
        synchronized (this) {
            this.b0 |= 2048;
        }
        c(18);
        t();
    }

    @Override // com.motorola.motobuds.databinding.CaseOpenLayoutBinding
    public final void B(Boolean bool) throws Throwable {
        this.S = bool;
        synchronized (this) {
            this.b0 |= 32768;
        }
        c(19);
        t();
    }

    @Override // com.motorola.motobuds.databinding.CaseOpenLayoutBinding
    public final void C(Boolean bool) throws Throwable {
        this.T = bool;
        synchronized (this) {
            this.b0 |= 4096;
        }
        c(21);
        t();
    }

    @Override // com.motorola.motobuds.databinding.CaseOpenLayoutBinding
    public final void D(Boolean bool) throws Throwable {
        this.U = bool;
        synchronized (this) {
            this.b0 |= 1024;
        }
        c(23);
        t();
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01a9  */
    /* JADX WARN: Code duplicated, block: B:102:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:103:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:106:0x01da  */
    /* JADX WARN: Code duplicated, block: B:108:0x01e0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:109:0x01e2  */
    /* JADX WARN: Code duplicated, block: B:110:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:113:0x01ec  */
    /* JADX WARN: Code duplicated, block: B:114:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:117:0x01fb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:118:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:120:0x0205  */
    /* JADX WARN: Code duplicated, block: B:121:0x020b  */
    /* JADX WARN: Code duplicated, block: B:124:0x0212 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:125:0x0214  */
    /* JADX WARN: Code duplicated, block: B:126:0x0217  */
    /* JADX WARN: Code duplicated, block: B:129:0x021e  */
    /* JADX WARN: Code duplicated, block: B:130:0x0225  */
    /* JADX WARN: Code duplicated, block: B:133:0x022d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:134:0x022f  */
    /* JADX WARN: Code duplicated, block: B:136:0x0234  */
    /* JADX WARN: Code duplicated, block: B:139:0x023d  */
    /* JADX WARN: Code duplicated, block: B:140:0x0244  */
    /* JADX WARN: Code duplicated, block: B:144:0x0250 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:145:0x0252  */
    /* JADX WARN: Code duplicated, block: B:147:0x0257  */
    /* JADX WARN: Code duplicated, block: B:150:0x0260  */
    /* JADX WARN: Code duplicated, block: B:151:0x0267  */
    /* JADX WARN: Code duplicated, block: B:154:0x026f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:155:0x0271  */
    /* JADX WARN: Code duplicated, block: B:157:0x0279  */
    /* JADX WARN: Code duplicated, block: B:158:0x027f  */
    /* JADX WARN: Code duplicated, block: B:159:0x0282  */
    /* JADX WARN: Code duplicated, block: B:162:0x028b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:163:0x028d  */
    /* JADX WARN: Code duplicated, block: B:165:0x0293  */
    /* JADX WARN: Code duplicated, block: B:168:0x029b  */
    /* JADX WARN: Code duplicated, block: B:169:0x02a2  */
    /* JADX WARN: Code duplicated, block: B:173:0x02ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:174:0x02af  */
    /* JADX WARN: Code duplicated, block: B:176:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:179:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:180:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:183:0x02cc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:184:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:186:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:187:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:188:0x02df  */
    /* JADX WARN: Code duplicated, block: B:191:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:193:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:195:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:198:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:199:0x0301  */
    /* JADX WARN: Code duplicated, block: B:203:0x030d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:204:0x030f  */
    /* JADX WARN: Code duplicated, block: B:205:0x0312  */
    /* JADX WARN: Code duplicated, block: B:208:0x031a  */
    /* JADX WARN: Code duplicated, block: B:209:0x031f  */
    /* JADX WARN: Code duplicated, block: B:212:0x0327 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:213:0x0329  */
    /* JADX WARN: Code duplicated, block: B:215:0x032e  */
    /* JADX WARN: Code duplicated, block: B:218:0x0336  */
    /* JADX WARN: Code duplicated, block: B:220:0x0343  */
    /* JADX WARN: Code duplicated, block: B:222:0x034b  */
    /* JADX WARN: Code duplicated, block: B:225:0x0380  */
    /* JADX WARN: Code duplicated, block: B:227:0x038a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:228:0x038c  */
    /* JADX WARN: Code duplicated, block: B:229:0x038f  */
    /* JADX WARN: Code duplicated, block: B:232:0x0397 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:233:0x0399  */
    /* JADX WARN: Code duplicated, block: B:234:0x039c  */
    /* JADX WARN: Code duplicated, block: B:237:0x03a4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:238:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:239:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:242:0x03ae  */
    /* JADX WARN: Code duplicated, block: B:243:0x03b1 A[PHI: r97
  0x03b1: PHI (r97v2 long) = (r97v1 long), (r97v34 long) binds: [B:224:0x037e, B:240:0x03ab] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:246:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:248:0x03ca A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:249:0x03cc  */
    /* JADX WARN: Code duplicated, block: B:250:0x03cf  */
    /* JADX WARN: Code duplicated, block: B:253:0x03d7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:254:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:255:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:258:0x03e4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:259:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:261:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:264:0x03f7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:265:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:266:0x03fc  */
    /* JADX WARN: Code duplicated, block: B:272:0x040a  */
    /* JADX WARN: Code duplicated, block: B:275:0x0412  */
    /* JADX WARN: Code duplicated, block: B:277:0x0416  */
    /* JADX WARN: Code duplicated, block: B:279:0x0424  */
    /* JADX WARN: Code duplicated, block: B:281:0x0431  */
    /* JADX WARN: Code duplicated, block: B:282:0x0438  */
    /* JADX WARN: Code duplicated, block: B:285:0x044b  */
    /* JADX WARN: Code duplicated, block: B:287:0x0455 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:288:0x0457  */
    /* JADX WARN: Code duplicated, block: B:289:0x045a  */
    /* JADX WARN: Code duplicated, block: B:292:0x0462 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:293:0x0464  */
    /* JADX WARN: Code duplicated, block: B:294:0x0467  */
    /* JADX WARN: Code duplicated, block: B:297:0x046f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:298:0x0471  */
    /* JADX WARN: Code duplicated, block: B:300:0x0476  */
    /* JADX WARN: Code duplicated, block: B:303:0x047f  */
    /* JADX WARN: Code duplicated, block: B:305:0x0485  */
    /* JADX WARN: Code duplicated, block: B:307:0x0493  */
    /* JADX WARN: Code duplicated, block: B:308:0x049d  */
    /* JADX WARN: Code duplicated, block: B:314:0x04ae  */
    /* JADX WARN: Code duplicated, block: B:317:0x04b8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:318:0x04ba  */
    /* JADX WARN: Code duplicated, block: B:319:0x04bd  */
    /* JADX WARN: Code duplicated, block: B:321:0x04c4  */
    /* JADX WARN: Code duplicated, block: B:324:0x04d8  */
    /* JADX WARN: Code duplicated, block: B:326:0x04e2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:327:0x04e4  */
    /* JADX WARN: Code duplicated, block: B:328:0x04e7  */
    /* JADX WARN: Code duplicated, block: B:331:0x04ef A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:332:0x04f1  */
    /* JADX WARN: Code duplicated, block: B:333:0x04f4  */
    /* JADX WARN: Code duplicated, block: B:336:0x04fc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:337:0x04fe  */
    /* JADX WARN: Code duplicated, block: B:339:0x0503  */
    /* JADX WARN: Code duplicated, block: B:342:0x050c  */
    /* JADX WARN: Code duplicated, block: B:344:0x0512  */
    /* JADX WARN: Code duplicated, block: B:345:0x0520  */
    /* JADX WARN: Code duplicated, block: B:346:0x052e  */
    /* JADX WARN: Code duplicated, block: B:349:0x053a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:350:0x053c  */
    /* JADX WARN: Code duplicated, block: B:351:0x053f  */
    /* JADX WARN: Code duplicated, block: B:354:0x0547 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:355:0x0549  */
    /* JADX WARN: Code duplicated, block: B:356:0x054b  */
    /* JADX WARN: Code duplicated, block: B:358:0x0552  */
    /* JADX WARN: Code duplicated, block: B:360:0x0558  */
    /* JADX WARN: Code duplicated, block: B:363:0x0565 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:364:0x0567  */
    /* JADX WARN: Code duplicated, block: B:365:0x056a  */
    /* JADX WARN: Code duplicated, block: B:367:0x056e  */
    /* JADX WARN: Code duplicated, block: B:368:0x0577  */
    /* JADX WARN: Code duplicated, block: B:370:0x058b  */
    /* JADX WARN: Code duplicated, block: B:373:0x0598 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:374:0x059a  */
    /* JADX WARN: Code duplicated, block: B:375:0x059d  */
    /* JADX WARN: Code duplicated, block: B:377:0x05a1  */
    /* JADX WARN: Code duplicated, block: B:378:0x05aa  */
    /* JADX WARN: Code duplicated, block: B:380:0x05be  */
    /* JADX WARN: Code duplicated, block: B:383:0x05cb A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:384:0x05cd  */
    /* JADX WARN: Code duplicated, block: B:385:0x05d0  */
    /* JADX WARN: Code duplicated, block: B:387:0x05d4  */
    /* JADX WARN: Code duplicated, block: B:388:0x05db  */
    /* JADX WARN: Code duplicated, block: B:391:0x05f3  */
    /* JADX WARN: Code duplicated, block: B:394:0x05ff A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:396:0x0602  */
    /* JADX WARN: Code duplicated, block: B:398:0x0607  */
    /* JADX WARN: Code duplicated, block: B:401:0x060f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:403:0x0612  */
    /* JADX WARN: Code duplicated, block: B:405:0x0617  */
    /* JADX WARN: Code duplicated, block: B:408:0x061f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:409:0x0621  */
    /* JADX WARN: Code duplicated, block: B:410:0x0624  */
    /* JADX WARN: Code duplicated, block: B:412:0x062b  */
    /* JADX WARN: Code duplicated, block: B:415:0x0634  */
    /* JADX WARN: Code duplicated, block: B:417:0x065f  */
    /* JADX WARN: Code duplicated, block: B:418:0x0665  */
    /* JADX WARN: Code duplicated, block: B:421:0x0670  */
    /* JADX WARN: Code duplicated, block: B:424:0x067c  */
    /* JADX WARN: Code duplicated, block: B:426:0x0683  */
    /* JADX WARN: Code duplicated, block: B:429:0x068e  */
    /* JADX WARN: Code duplicated, block: B:431:0x0695  */
    /* JADX WARN: Code duplicated, block: B:434:0x06a5  */
    /* JADX WARN: Code duplicated, block: B:437:0x06b0  */
    /* JADX WARN: Code duplicated, block: B:440:0x06bb  */
    /* JADX WARN: Code duplicated, block: B:442:0x06c2  */
    /* JADX WARN: Code duplicated, block: B:445:0x06d2  */
    /* JADX WARN: Code duplicated, block: B:448:0x06e6  */
    /* JADX WARN: Code duplicated, block: B:450:0x06ef  */
    /* JADX WARN: Code duplicated, block: B:452:0x06f8  */
    /* JADX WARN: Code duplicated, block: B:455:0x070c  */
    /* JADX WARN: Code duplicated, block: B:458:0x0720  */
    /* JADX WARN: Code duplicated, block: B:460:0x0729  */
    /* JADX WARN: Code duplicated, block: B:467:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x015f  */
    /* JADX WARN: Code duplicated, block: B:78:0x0169 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:79:0x016b  */
    /* JADX WARN: Code duplicated, block: B:80:0x016e  */
    /* JADX WARN: Code duplicated, block: B:83:0x0176 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:84:0x0178  */
    /* JADX WARN: Code duplicated, block: B:85:0x017b  */
    /* JADX WARN: Code duplicated, block: B:88:0x0183 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x0185  */
    /* JADX WARN: Code duplicated, block: B:90:0x0188  */
    /* JADX WARN: Code duplicated, block: B:92:0x018c  */
    /* JADX WARN: Code duplicated, block: B:93:0x018f  */
    /* JADX WARN: Code duplicated, block: B:96:0x0197 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x0199  */
    /* JADX WARN: Code duplicated, block: B:99:0x01a1  */
    @Override // androidx.databinding.ViewDataBinding
    public final void e() throws IOException {
        long j;
        int i;
        int i2;
        long j2;
        boolean zV;
        int i3;
        int i4;
        int i5;
        int i6;
        Drawable drawableA;
        Boolean bool;
        long j3;
        String str;
        Integer num;
        Integer num2;
        String str2;
        String str3;
        Integer num3;
        boolean z;
        boolean z2;
        boolean z3;
        int i7;
        int i8;
        Drawable drawableA2;
        int i9;
        int i10;
        Drawable drawable;
        int i11;
        int i12;
        Drawable drawable2;
        int i13;
        int i14;
        long j4;
        Drawable drawableA3;
        int i15;
        long j5;
        Drawable drawableA4;
        int i16;
        long j6;
        int i17;
        Drawable drawable3;
        long j7;
        int i18;
        long j8;
        int i19;
        long j9;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        boolean zV2;
        Drawable drawableA5;
        LinearLayout linearLayout;
        long j10;
        boolean zV3;
        Drawable drawableA6;
        LinearLayout linearLayout2;
        Context context;
        int i26;
        long j11;
        boolean zV4;
        LinearLayout linearLayout3;
        Context context2;
        int i27;
        long j12;
        boolean zV5;
        long j13;
        boolean zV6;
        Integer num4;
        long j14;
        boolean zV7;
        long j15;
        boolean zV8;
        String str4;
        ObservableField observableField;
        ObservableField observableField2;
        MutableLiveData mutableLiveData;
        MutableLiveData mutableLiveData2;
        long j16;
        Boolean bool2;
        long j17;
        MutableLiveData mutableLiveData3;
        MutableLiveData mutableLiveData4;
        long j18;
        Boolean bool3;
        long j19;
        MutableLiveData mutableLiveData5;
        MutableLiveData mutableLiveData6;
        MutableLiveData mutableLiveData7;
        Boolean bool4;
        long j20;
        boolean zV9;
        long j21;
        synchronized (this) {
            j = this.b0;
            this.b0 = 0L;
            this.c0 = 0L;
        }
        Boolean bool5 = this.U;
        Boolean bool6 = this.R;
        Boolean bool7 = this.T;
        BudsDetailedInfoViewModel budsDetailedInfoViewModel = this.V;
        Boolean bool8 = this.S;
        if ((j & 132096) != 0) {
            boolean zV10 = ViewDataBinding.v(bool5);
            if ((j & 33686528) != 0) {
                j = zV10 ? j | 8589934592L : j | 4294967296L;
            }
            if ((j & 536870912) != 0) {
                j = zV10 ? j | 137438953472L : j | 68719476736L;
            }
            if ((j & 34359738368L) != 0) {
                j = zV10 ? j | 562949953421312L : j | 281474976710656L;
            }
            i2 = zV10 ? 0 : 8;
            if ((j & 132096) != 0) {
                j |= !zV10 ? 549755813888L : 274877906944L;
            }
            i = !zV10 ? 0 : 8;
        } else {
            i = 0;
            i2 = 0;
        }
        float f = 0.0f;
        if ((j & 171008) != 0) {
            zV = ViewDataBinding.v(bool6);
            if ((j & 134144) != 0) {
                j = zV ? j | 536870912 : j | 268435456;
            }
            if ((j & 133120) != 0) {
                j |= zV ? 585467953705648128L : 292733976852824064L;
            }
            if ((j & 137216) != 0) {
                j = zV ? j | 8796093022208L : j | 4398046511104L;
            }
            if ((j & 165888) != 0) {
                j = zV ? j | 144115188075855872L : j | 72057594037927936L;
            }
            if ((j & 133120) != 0) {
                int i28 = zV ? 0 : 8;
                float f2 = zV ? 1.0f : 0.42f;
                i4 = zV ? 8 : 0;
                i3 = i28;
                f = f2;
                j2 = 132096;
            } else {
                j2 = 132096;
                i3 = 0;
            }
            if ((j & 135168) != 0) {
                zV9 = ViewDataBinding.v(bool7);
                if ((j & 2305843009213693952L) != 0) {
                    if (zV9) {
                        j |= 524288;
                    } else {
                        j |= 262144;
                    }
                }
                if ((j & 8796093022208L) != 0) {
                    if (zV9) {
                        j |= 2097152;
                    } else {
                        j |= 1048576;
                    }
                }
                if ((j & 8523776) != 0) {
                    if (zV9) {
                        j |= 35184372088832L;
                    } else {
                        j |= 17592186044416L;
                    }
                }
                if (zV9) {
                    i6 = 0;
                } else {
                    i6 = 8;
                }
                if ((j & 135168) != 0) {
                    if (zV9) {
                        j21 = 70368744177664L;
                    } else {
                        j21 = 140737488355328L;
                    }
                    j |= j21;
                }
                if (zV9) {
                    i5 = 8;
                } else {
                    i5 = 0;
                }
            } else {
                i5 = 0;
                i6 = 0;
            }
            drawableA = null;
            if ((j & 185855) != 0) {
                j13 = j & 180225;
                if (j13 != 0) {
                    if (budsDetailedInfoViewModel != null) {
                        mutableLiveData7 = budsDetailedInfoViewModel.C;
                    } else {
                        mutableLiveData7 = null;
                    }
                    x(0, mutableLiveData7);
                    if (mutableLiveData7 != null) {
                        bool4 = (Boolean) mutableLiveData7.d();
                    } else {
                        bool4 = null;
                    }
                    zV6 = ViewDataBinding.v(bool4);
                    if (j13 != 0) {
                        if (zV6) {
                            j20 = 2251799947902976L;
                        } else {
                            j20 = 1125899973951488L;
                        }
                        j |= j20;
                    }
                } else {
                    zV6 = false;
                }
                if ((j & 147458) == 0) {
                    num3 = null;
                } else {
                    if (budsDetailedInfoViewModel != null) {
                        mutableLiveData6 = budsDetailedInfoViewModel.F;
                    } else {
                        mutableLiveData6 = null;
                    }
                    x(1, mutableLiveData6);
                    if (mutableLiveData6 != null) {
                        num3 = (Integer) mutableLiveData6.d();
                    } else {
                        num3 = null;
                    }
                }
                if ((j & 147460) != 0) {
                    if (budsDetailedInfoViewModel != null) {
                        mutableLiveData5 = budsDetailedInfoViewModel.G;
                    } else {
                        mutableLiveData5 = null;
                    }
                    bool = bool5;
                    x(2, mutableLiveData5);
                    if (mutableLiveData5 != null) {
                        num4 = (Integer) mutableLiveData5.d();
                    }
                    j14 = j & 148488;
                    Integer num5 = num4;
                    if (j14 != 0) {
                        if (budsDetailedInfoViewModel != null) {
                            mutableLiveData4 = budsDetailedInfoViewModel.E;
                        } else {
                            mutableLiveData4 = null;
                        }
                        j18 = j;
                        x(3, mutableLiveData4);
                        if (mutableLiveData4 != null) {
                            bool3 = (Boolean) mutableLiveData4.d();
                        } else {
                            bool3 = null;
                        }
                        zV7 = ViewDataBinding.v(bool3);
                        if (j14 != 0) {
                            if (zV7) {
                                j19 = 34393292800L;
                            } else {
                                j19 = 17196646400L;
                            }
                            j = j18 | j19;
                        } else {
                            j = j18;
                        }
                    } else {
                        zV7 = false;
                    }
                    if ((j & 147472) != 0) {
                        if (budsDetailedInfoViewModel != null) {
                            mutableLiveData3 = budsDetailedInfoViewModel.u;
                        } else {
                            mutableLiveData3 = null;
                        }
                        z2 = zV7;
                        x(4, mutableLiveData3);
                        if (mutableLiveData3 != null) {
                            str = (String) mutableLiveData3.d();
                        }
                        j15 = j & 151584;
                        if (j15 != 0) {
                            if (budsDetailedInfoViewModel != null) {
                                mutableLiveData2 = budsDetailedInfoViewModel.D;
                            } else {
                                mutableLiveData2 = null;
                            }
                            j16 = j;
                            x(5, mutableLiveData2);
                            if (mutableLiveData2 != null) {
                                bool2 = (Boolean) mutableLiveData2.d();
                            } else {
                                bool2 = null;
                            }
                            zV8 = ViewDataBinding.v(bool2);
                            if (j15 != 0) {
                                if (zV8) {
                                    j17 = 2305843009222082560L;
                                } else {
                                    j17 = 1152921504611041280L;
                                }
                                j = j16 | j17;
                            } else {
                                j = j16;
                            }
                        } else {
                            zV8 = false;
                        }
                        if ((j & 147520) != 0) {
                            z3 = zV8;
                            if (budsDetailedInfoViewModel != null) {
                                mutableLiveData = budsDetailedInfoViewModel.H;
                            } else {
                                mutableLiveData = null;
                            }
                            j3 = j;
                            x(6, mutableLiveData);
                            if (mutableLiveData != null) {
                                num2 = (Integer) mutableLiveData.d();
                            }
                            if ((j3 & 147584) == 0) {
                                str4 = null;
                            } else {
                                if (budsDetailedInfoViewModel != null) {
                                    observableField2 = budsDetailedInfoViewModel.n1;
                                } else {
                                    observableField2 = null;
                                }
                                y(7, observableField2);
                                if (observableField2 != null) {
                                    str4 = (String) observableField2.g;
                                } else {
                                    str4 = null;
                                }
                            }
                            if ((j3 & 147712) == 0) {
                                if (budsDetailedInfoViewModel != null) {
                                    observableField = budsDetailedInfoViewModel.p1;
                                } else {
                                    observableField = null;
                                }
                                y(8, observableField);
                                if (observableField != null) {
                                    str3 = (String) observableField.g;
                                }
                                z = zV6;
                                str2 = str4;
                                num = num5;
                            }
                            str3 = null;
                            z = zV6;
                            str2 = str4;
                            num = num5;
                        } else {
                            z3 = zV8;
                            j3 = j;
                        }
                        num2 = null;
                        if ((j3 & 147584) == 0) {
                            str4 = null;
                        } else {
                            if (budsDetailedInfoViewModel != null) {
                                observableField2 = budsDetailedInfoViewModel.n1;
                            } else {
                                observableField2 = null;
                            }
                            y(7, observableField2);
                            if (observableField2 != null) {
                                str4 = (String) observableField2.g;
                            } else {
                                str4 = null;
                            }
                        }
                        if ((j3 & 147712) == 0) {
                            if (budsDetailedInfoViewModel != null) {
                                observableField = budsDetailedInfoViewModel.p1;
                            } else {
                                observableField = null;
                            }
                            y(8, observableField);
                            if (observableField != null) {
                                str3 = (String) observableField.g;
                            }
                            z = zV6;
                            str2 = str4;
                            num = num5;
                        }
                        str3 = null;
                        z = zV6;
                        str2 = str4;
                        num = num5;
                    } else {
                        z2 = zV7;
                    }
                    str = null;
                    j15 = j & 151584;
                    if (j15 != 0) {
                        if (budsDetailedInfoViewModel != null) {
                            mutableLiveData2 = budsDetailedInfoViewModel.D;
                        } else {
                            mutableLiveData2 = null;
                        }
                        j16 = j;
                        x(5, mutableLiveData2);
                        if (mutableLiveData2 != null) {
                            bool2 = (Boolean) mutableLiveData2.d();
                        } else {
                            bool2 = null;
                        }
                        zV8 = ViewDataBinding.v(bool2);
                        if (j15 != 0) {
                            if (zV8) {
                                j17 = 2305843009222082560L;
                            } else {
                                j17 = 1152921504611041280L;
                            }
                            j = j16 | j17;
                        } else {
                            j = j16;
                        }
                    } else {
                        zV8 = false;
                    }
                    if ((j & 147520) != 0) {
                        z3 = zV8;
                        if (budsDetailedInfoViewModel != null) {
                            mutableLiveData = budsDetailedInfoViewModel.H;
                        } else {
                            mutableLiveData = null;
                        }
                        j3 = j;
                        x(6, mutableLiveData);
                        if (mutableLiveData != null) {
                            num2 = (Integer) mutableLiveData.d();
                        }
                        if ((j3 & 147584) == 0) {
                            str4 = null;
                        } else {
                            if (budsDetailedInfoViewModel != null) {
                                observableField2 = budsDetailedInfoViewModel.n1;
                            } else {
                                observableField2 = null;
                            }
                            y(7, observableField2);
                            if (observableField2 != null) {
                                str4 = (String) observableField2.g;
                            } else {
                                str4 = null;
                            }
                        }
                        if ((j3 & 147712) == 0) {
                            if (budsDetailedInfoViewModel != null) {
                                observableField = budsDetailedInfoViewModel.p1;
                            } else {
                                observableField = null;
                            }
                            y(8, observableField);
                            if (observableField != null) {
                                str3 = (String) observableField.g;
                            }
                            z = zV6;
                            str2 = str4;
                            num = num5;
                        }
                        str3 = null;
                        z = zV6;
                        str2 = str4;
                        num = num5;
                    } else {
                        z3 = zV8;
                        j3 = j;
                    }
                    num2 = null;
                    if ((j3 & 147584) == 0) {
                        str4 = null;
                    } else {
                        if (budsDetailedInfoViewModel != null) {
                            observableField2 = budsDetailedInfoViewModel.n1;
                        } else {
                            observableField2 = null;
                        }
                        y(7, observableField2);
                        if (observableField2 != null) {
                            str4 = (String) observableField2.g;
                        } else {
                            str4 = null;
                        }
                    }
                    if ((j3 & 147712) == 0) {
                        if (budsDetailedInfoViewModel != null) {
                            observableField = budsDetailedInfoViewModel.p1;
                        } else {
                            observableField = null;
                        }
                        y(8, observableField);
                        if (observableField != null) {
                            str3 = (String) observableField.g;
                        }
                        z = zV6;
                        str2 = str4;
                        num = num5;
                    }
                    str3 = null;
                    z = zV6;
                    str2 = str4;
                    num = num5;
                } else {
                    bool = bool5;
                }
                num4 = null;
                j14 = j & 148488;
                Integer num6 = num4;
                if (j14 != 0) {
                    if (budsDetailedInfoViewModel != null) {
                        mutableLiveData4 = budsDetailedInfoViewModel.E;
                    } else {
                        mutableLiveData4 = null;
                    }
                    j18 = j;
                    x(3, mutableLiveData4);
                    if (mutableLiveData4 != null) {
                        bool3 = (Boolean) mutableLiveData4.d();
                    } else {
                        bool3 = null;
                    }
                    zV7 = ViewDataBinding.v(bool3);
                    if (j14 != 0) {
                        if (zV7) {
                            j19 = 34393292800L;
                        } else {
                            j19 = 17196646400L;
                        }
                        j = j18 | j19;
                    } else {
                        j = j18;
                    }
                } else {
                    zV7 = false;
                }
                if ((j & 147472) != 0) {
                    if (budsDetailedInfoViewModel != null) {
                        mutableLiveData3 = budsDetailedInfoViewModel.u;
                    } else {
                        mutableLiveData3 = null;
                    }
                    z2 = zV7;
                    x(4, mutableLiveData3);
                    if (mutableLiveData3 != null) {
                        str = (String) mutableLiveData3.d();
                    }
                    j15 = j & 151584;
                    if (j15 != 0) {
                        if (budsDetailedInfoViewModel != null) {
                            mutableLiveData2 = budsDetailedInfoViewModel.D;
                        } else {
                            mutableLiveData2 = null;
                        }
                        j16 = j;
                        x(5, mutableLiveData2);
                        if (mutableLiveData2 != null) {
                            bool2 = (Boolean) mutableLiveData2.d();
                        } else {
                            bool2 = null;
                        }
                        zV8 = ViewDataBinding.v(bool2);
                        if (j15 != 0) {
                            if (zV8) {
                                j17 = 2305843009222082560L;
                            } else {
                                j17 = 1152921504611041280L;
                            }
                            j = j16 | j17;
                        } else {
                            j = j16;
                        }
                    } else {
                        zV8 = false;
                    }
                    if ((j & 147520) != 0) {
                        z3 = zV8;
                        if (budsDetailedInfoViewModel != null) {
                            mutableLiveData = budsDetailedInfoViewModel.H;
                        } else {
                            mutableLiveData = null;
                        }
                        j3 = j;
                        x(6, mutableLiveData);
                        if (mutableLiveData != null) {
                            num2 = (Integer) mutableLiveData.d();
                        }
                        if ((j3 & 147584) == 0) {
                            str4 = null;
                        } else {
                            if (budsDetailedInfoViewModel != null) {
                                observableField2 = budsDetailedInfoViewModel.n1;
                            } else {
                                observableField2 = null;
                            }
                            y(7, observableField2);
                            if (observableField2 != null) {
                                str4 = (String) observableField2.g;
                            } else {
                                str4 = null;
                            }
                        }
                        if ((j3 & 147712) == 0) {
                            if (budsDetailedInfoViewModel != null) {
                                observableField = budsDetailedInfoViewModel.p1;
                            } else {
                                observableField = null;
                            }
                            y(8, observableField);
                            if (observableField != null) {
                                str3 = (String) observableField.g;
                            }
                            z = zV6;
                            str2 = str4;
                            num = num6;
                        }
                        str3 = null;
                        z = zV6;
                        str2 = str4;
                        num = num6;
                    } else {
                        z3 = zV8;
                        j3 = j;
                    }
                    num2 = null;
                    if ((j3 & 147584) == 0) {
                        str4 = null;
                    } else {
                        if (budsDetailedInfoViewModel != null) {
                            observableField2 = budsDetailedInfoViewModel.n1;
                        } else {
                            observableField2 = null;
                        }
                        y(7, observableField2);
                        if (observableField2 != null) {
                            str4 = (String) observableField2.g;
                        } else {
                            str4 = null;
                        }
                    }
                    if ((j3 & 147712) == 0) {
                        if (budsDetailedInfoViewModel != null) {
                            observableField = budsDetailedInfoViewModel.p1;
                        } else {
                            observableField = null;
                        }
                        y(8, observableField);
                        if (observableField != null) {
                            str3 = (String) observableField.g;
                        }
                        z = zV6;
                        str2 = str4;
                        num = num6;
                    }
                    str3 = null;
                    z = zV6;
                    str2 = str4;
                    num = num6;
                } else {
                    z2 = zV7;
                }
                str = null;
                j15 = j & 151584;
                if (j15 != 0) {
                    if (budsDetailedInfoViewModel != null) {
                        mutableLiveData2 = budsDetailedInfoViewModel.D;
                    } else {
                        mutableLiveData2 = null;
                    }
                    j16 = j;
                    x(5, mutableLiveData2);
                    if (mutableLiveData2 != null) {
                        bool2 = (Boolean) mutableLiveData2.d();
                    } else {
                        bool2 = null;
                    }
                    zV8 = ViewDataBinding.v(bool2);
                    if (j15 != 0) {
                        if (zV8) {
                            j17 = 2305843009222082560L;
                        } else {
                            j17 = 1152921504611041280L;
                        }
                        j = j16 | j17;
                    } else {
                        j = j16;
                    }
                } else {
                    zV8 = false;
                }
                if ((j & 147520) != 0) {
                    z3 = zV8;
                    if (budsDetailedInfoViewModel != null) {
                        mutableLiveData = budsDetailedInfoViewModel.H;
                    } else {
                        mutableLiveData = null;
                    }
                    j3 = j;
                    x(6, mutableLiveData);
                    if (mutableLiveData != null) {
                        num2 = (Integer) mutableLiveData.d();
                    }
                    if ((j3 & 147584) == 0) {
                        str4 = null;
                    } else {
                        if (budsDetailedInfoViewModel != null) {
                            observableField2 = budsDetailedInfoViewModel.n1;
                        } else {
                            observableField2 = null;
                        }
                        y(7, observableField2);
                        if (observableField2 != null) {
                            str4 = (String) observableField2.g;
                        } else {
                            str4 = null;
                        }
                    }
                    if ((j3 & 147712) == 0) {
                        if (budsDetailedInfoViewModel != null) {
                            observableField = budsDetailedInfoViewModel.p1;
                        } else {
                            observableField = null;
                        }
                        y(8, observableField);
                        if (observableField != null) {
                            str3 = (String) observableField.g;
                        }
                        z = zV6;
                        str2 = str4;
                        num = num6;
                    }
                    str3 = null;
                    z = zV6;
                    str2 = str4;
                    num = num6;
                } else {
                    z3 = zV8;
                    j3 = j;
                }
                num2 = null;
                if ((j3 & 147584) == 0) {
                    str4 = null;
                } else {
                    if (budsDetailedInfoViewModel != null) {
                        observableField2 = budsDetailedInfoViewModel.n1;
                    } else {
                        observableField2 = null;
                    }
                    y(7, observableField2);
                    if (observableField2 != null) {
                        str4 = (String) observableField2.g;
                    } else {
                        str4 = null;
                    }
                }
                if ((j3 & 147712) == 0) {
                    if (budsDetailedInfoViewModel != null) {
                        observableField = budsDetailedInfoViewModel.p1;
                    } else {
                        observableField = null;
                    }
                    y(8, observableField);
                    if (observableField != null) {
                        str3 = (String) observableField.g;
                    }
                    z = zV6;
                    str2 = str4;
                    num = num6;
                }
                str3 = null;
                z = zV6;
                str2 = str4;
                num = num6;
            } else {
                bool = bool5;
                j3 = j;
                str = null;
                num = null;
                num2 = null;
                str2 = null;
                str3 = null;
                num3 = null;
                z = false;
                z2 = false;
                z3 = false;
            }
            if ((j3 & 163840) != 0) {
                zV5 = ViewDataBinding.v(bool8);
                if ((j3 & 2251799813685248L) != 0) {
                    if (zV5) {
                        j3 |= 2199023255552L;
                    } else {
                        j3 |= 1099511627776L;
                    }
                }
                if ((j3 & 144115188076019712L) != 0) {
                    if (zV5) {
                        j3 |= 36028797018963968L;
                    } else {
                        j3 |= 18014398509481984L;
                    }
                }
                if ((j3 & 134217728) != 0) {
                    if (zV5) {
                        j3 |= Long.MIN_VALUE;
                    } else {
                        j3 |= 4611686018427387904L;
                    }
                }
                if (zV5) {
                    i7 = 0;
                } else {
                    i7 = 4;
                }
            } else {
                i7 = 0;
            }
            if ((j3 & 34930163712L) != 0) {
                zV4 = ViewDataBinding.v(bool);
                if ((j3 & 33686528) != 0) {
                    if (zV4) {
                        j3 |= 8589934592L;
                    } else {
                        j3 |= 4294967296L;
                    }
                }
                if ((j3 & 536870912) != 0) {
                    if (zV4) {
                        j3 |= 137438953472L;
                    } else {
                        j3 |= 68719476736L;
                    }
                }
                if ((j3 & 34359738368L) != 0) {
                    if (zV4) {
                        j12 = j3 | 562949953421312L;
                    } else {
                        j12 = j3 | 281474976710656L;
                    }
                    j3 = j12;
                }
                if ((j3 & 33554432) != 0) {
                    if (zV4) {
                        i2 = 0;
                    } else {
                        i2 = 8;
                    }
                }
                if ((j3 & 536870912) != 0 || zV4) {
                    i9 = 0;
                } else {
                    i9 = 4;
                }
                if ((j3 & 34359738368L) != 0) {
                    linearLayout3 = this.X;
                    if (zV4) {
                        context2 = linearLayout3.getContext();
                        i27 = R.drawable.bg_icon_rectangle_container;
                    } else {
                        context2 = linearLayout3.getContext();
                        i27 = R.drawable.bg_icon_circle_container;
                    }
                    drawableA2 = AppCompatResources.a(context2, i27);
                    i8 = i2;
                } else {
                    bool8 = bool8;
                    i8 = i2;
                    drawableA2 = null;
                }
            } else {
                bool8 = bool8;
                i8 = i2;
                drawableA2 = null;
                i9 = 0;
            }
            if ((j3 & 2305851805315104768L) != 0) {
                zV3 = ViewDataBinding.v(bool7);
                if ((j3 & 2305843009213693952L) != 0) {
                    if (zV3) {
                        j3 |= 524288;
                    } else {
                        j3 |= 262144;
                    }
                }
                if ((j3 & 8796093022208L) != 0) {
                    if (zV3) {
                        j3 |= 2097152;
                    } else {
                        j3 |= 1048576;
                    }
                }
                if ((j3 & 8523776) != 0) {
                    if (zV3) {
                        j11 = j3 | 35184372088832L;
                    } else {
                        j11 = j3 | 17592186044416L;
                    }
                    j3 = j11;
                }
                if ((j3 & 2305843009213693952L) != 0) {
                    linearLayout2 = this.Z;
                    if (zV3) {
                        context = linearLayout2.getContext();
                        i26 = R.drawable.bg_icon_rectangle_container;
                    } else {
                        context = linearLayout2.getContext();
                        i26 = R.drawable.bg_icon_circle_container;
                    }
                    drawableA6 = AppCompatResources.a(context, i26);
                } else {
                    z = z;
                    drawableA6 = null;
                }
                if ((j3 & 8796093022208L) != 0 || zV3) {
                    i11 = 0;
                } else {
                    i11 = 4;
                }
                if ((j3 & 8388608) != 0) {
                    if (zV3) {
                        i6 = 0;
                    } else {
                        i6 = 8;
                    }
                }
                drawable = drawableA6;
                i10 = i6;
            } else {
                drawableA2 = drawableA2;
                z = z;
                i10 = i6;
                drawable = null;
                i11 = 0;
            }
            if ((j3 & 146366988023758848L) != 0) {
                zV2 = ViewDataBinding.v(bool8);
                if ((j3 & 2251799813685248L) != 0) {
                    if (zV2) {
                        j3 |= 2199023255552L;
                    } else {
                        j3 |= 1099511627776L;
                    }
                }
                if ((j3 & 144115188076019712L) != 0) {
                    if (zV2) {
                        j3 |= 36028797018963968L;
                    } else {
                        j3 |= 18014398509481984L;
                    }
                }
                if ((j3 & 134217728) != 0) {
                    if (zV2) {
                        j10 = j3 | Long.MIN_VALUE;
                    } else {
                        j10 = j3 | 4611686018427387904L;
                    }
                    j3 = j10;
                }
                if ((j3 & 2251799813685248L) != 0) {
                    i12 = i11;
                    linearLayout = this.W;
                    if (zV2) {
                        drawableA5 = AppCompatResources.a(linearLayout.getContext(), R.drawable.bg_icon_rectangle_container);
                    } else {
                        drawableA5 = AppCompatResources.a(linearLayout.getContext(), R.drawable.bg_icon_circle_container);
                    }
                } else {
                    i12 = i11;
                    drawableA5 = null;
                }
                if ((j3 & 144115188075855872L) != 0) {
                    if (zV2) {
                        i7 = 0;
                    } else {
                        i7 = 4;
                    }
                }
                if ((j3 & 134217728) != 0) {
                    if (zV2) {
                        i14 = 0;
                    } else {
                        i14 = 8;
                    }
                    drawable2 = drawableA5;
                    i13 = i7;
                } else {
                    drawable2 = drawableA5;
                }
                j4 = j3 & 151584;
                if (j4 != 0) {
                    if (z3) {
                        i25 = i10;
                    } else {
                        i25 = 8;
                    }
                    if (z3) {
                        drawableA3 = drawable;
                    } else {
                        drawableA3 = AppCompatResources.a(this.Z.getContext(), R.drawable.bg_icon_circle_container);
                    }
                    i15 = i25;
                } else {
                    i8 = i8;
                    i14 = i14;
                    drawableA3 = null;
                    i15 = 0;
                }
                j5 = j3 & 148488;
                if (j5 != 0) {
                    if (z2) {
                        i24 = i8;
                    } else {
                        i24 = 8;
                    }
                    if (z2) {
                        drawableA4 = drawableA2;
                    } else {
                        drawableA4 = AppCompatResources.a(this.X.getContext(), R.drawable.bg_icon_circle_container);
                    }
                    i16 = i24;
                } else {
                    num = num;
                    i = i;
                    drawableA4 = null;
                    i16 = 0;
                }
                j6 = j3 & 180225;
                if (j6 != 0) {
                    if (z) {
                        i23 = i14;
                    } else {
                        i23 = 8;
                    }
                    if (z) {
                        drawableA = drawable2;
                    } else {
                        drawableA = AppCompatResources.a(this.W.getContext(), R.drawable.bg_icon_circle_container);
                    }
                    i17 = i23;
                } else {
                    i16 = i16;
                    drawableA4 = drawableA4;
                    i17 = 0;
                }
                drawable3 = drawableA;
                j7 = j3 & 134144;
                if (j7 != 0) {
                    if (!zV) {
                        i9 = 4;
                    }
                    i18 = i9;
                } else {
                    i18 = 0;
                }
                j8 = j3 & 137216;
                if (j8 != 0) {
                    if (!zV) {
                        i12 = 4;
                    }
                    i19 = i12;
                } else {
                    i19 = 0;
                }
                j9 = j3 & 165888;
                if (j9 != 0) {
                    if (zV) {
                        i22 = i13;
                    } else {
                        i22 = 4;
                    }
                    i20 = i22;
                } else {
                    i20 = 0;
                }
                if ((j3 & 133120) != 0) {
                    i21 = i10;
                    this.z.setVisibility(i4);
                    this.D.setVisibility(i3);
                    this.G.setEnabled(zV);
                    this.G.setClickable(zV);
                    this.I.setVisibility(i3);
                    this.L.setVisibility(i3);
                    this.N.setVisibility(i3);
                    if (ViewDataBinding.t >= 11) {
                        this.G.setAlpha(f);
                    }
                } else {
                    i21 = i10;
                }
                if ((j3 & 131072) != 0) {
                    this.A.setSelected(true);
                }
                if ((j3 & 147472) != 0) {
                    TextViewBindingAdapter.a(this.A, str);
                }
                if (j9 != 0) {
                    this.B.setVisibility(i20);
                }
                if ((j3 & 147458) != 0) {
                    Utils.E(this.B, num3);
                }
                if (j6 != 0) {
                    this.C.setVisibility(i17);
                    this.W.setBackground(drawable3);
                }
                if ((j3 & 163840) != 0) {
                    this.E.setVisibility(i13);
                }
                if ((j3 & 147712) != 0) {
                    this.F.setColorId(str3);
                }
                if ((j3 & 147584) != 0) {
                    this.F.setModelId(str2);
                }
                if (j4 != 0) {
                    this.H.setVisibility(i15);
                    this.Z.setBackground(drawableA3);
                }
                if ((j3 & 135168) != 0) {
                    this.J.setVisibility(i21);
                    this.a0.setVisibility(i5);
                }
                if ((j3 & 147460) != 0) {
                    Utils.E(this.K, num);
                }
                if (j8 != 0) {
                    this.K.setVisibility(i19);
                }
                if (j5 != 0) {
                    this.X.setBackground(drawableA4);
                    this.M.setVisibility(i16);
                }
                if ((j3 & j2) != 0) {
                    this.Y.setVisibility(i);
                    this.O.setVisibility(i8);
                }
                if ((j3 & 147520) != 0) {
                    Utils.E(this.P, num2);
                }
                if (j7 != 0) {
                    this.P.setVisibility(i18);
                }
            }
            num2 = num2;
            i12 = i11;
            drawable2 = null;
            i13 = i7;
            i14 = 0;
            j4 = j3 & 151584;
            if (j4 != 0) {
                if (z3) {
                    i25 = i10;
                } else {
                    i25 = 8;
                }
                if (z3) {
                    drawableA3 = drawable;
                } else {
                    drawableA3 = AppCompatResources.a(this.Z.getContext(), R.drawable.bg_icon_circle_container);
                }
                i15 = i25;
            } else {
                i8 = i8;
                i14 = i14;
                drawableA3 = null;
                i15 = 0;
            }
            j5 = j3 & 148488;
            if (j5 != 0) {
                if (z2) {
                    i24 = i8;
                } else {
                    i24 = 8;
                }
                if (z2) {
                    drawableA4 = drawableA2;
                } else {
                    drawableA4 = AppCompatResources.a(this.X.getContext(), R.drawable.bg_icon_circle_container);
                }
                i16 = i24;
            } else {
                num = num;
                i = i;
                drawableA4 = null;
                i16 = 0;
            }
            j6 = j3 & 180225;
            if (j6 != 0) {
                if (z) {
                    i23 = i14;
                } else {
                    i23 = 8;
                }
                if (z) {
                    drawableA = drawable2;
                } else {
                    drawableA = AppCompatResources.a(this.W.getContext(), R.drawable.bg_icon_circle_container);
                }
                i17 = i23;
            } else {
                i16 = i16;
                drawableA4 = drawableA4;
                i17 = 0;
            }
            drawable3 = drawableA;
            j7 = j3 & 134144;
            if (j7 != 0) {
                if (!zV) {
                    i9 = 4;
                }
                i18 = i9;
            } else {
                i18 = 0;
            }
            j8 = j3 & 137216;
            if (j8 != 0) {
                if (!zV) {
                    i12 = 4;
                }
                i19 = i12;
            } else {
                i19 = 0;
            }
            j9 = j3 & 165888;
            if (j9 != 0) {
                if (zV) {
                    i22 = i13;
                } else {
                    i22 = 4;
                }
                i20 = i22;
            } else {
                i20 = 0;
            }
            if ((j3 & 133120) != 0) {
                i21 = i10;
                this.z.setVisibility(i4);
                this.D.setVisibility(i3);
                this.G.setEnabled(zV);
                this.G.setClickable(zV);
                this.I.setVisibility(i3);
                this.L.setVisibility(i3);
                this.N.setVisibility(i3);
                if (ViewDataBinding.t >= 11) {
                    this.G.setAlpha(f);
                }
            } else {
                i21 = i10;
            }
            if ((j3 & 131072) != 0) {
                this.A.setSelected(true);
            }
            if ((j3 & 147472) != 0) {
                TextViewBindingAdapter.a(this.A, str);
            }
            if (j9 != 0) {
                this.B.setVisibility(i20);
            }
            if ((j3 & 147458) != 0) {
                Utils.E(this.B, num3);
            }
            if (j6 != 0) {
                this.C.setVisibility(i17);
                this.W.setBackground(drawable3);
            }
            if ((j3 & 163840) != 0) {
                this.E.setVisibility(i13);
            }
            if ((j3 & 147712) != 0) {
                this.F.setColorId(str3);
            }
            if ((j3 & 147584) != 0) {
                this.F.setModelId(str2);
            }
            if (j4 != 0) {
                this.H.setVisibility(i15);
                this.Z.setBackground(drawableA3);
            }
            if ((j3 & 135168) != 0) {
                this.J.setVisibility(i21);
                this.a0.setVisibility(i5);
            }
            if ((j3 & 147460) != 0) {
                Utils.E(this.K, num);
            }
            if (j8 != 0) {
                this.K.setVisibility(i19);
            }
            if (j5 != 0) {
                this.X.setBackground(drawableA4);
                this.M.setVisibility(i16);
            }
            if ((j3 & j2) != 0) {
                this.Y.setVisibility(i);
                this.O.setVisibility(i8);
            }
            if ((j3 & 147520) != 0) {
                Utils.E(this.P, num2);
            }
            if (j7 != 0) {
                this.P.setVisibility(i18);
            }
        }
        j2 = 132096;
        zV = false;
        i3 = 0;
        i4 = i3;
        if ((j & 135168) != 0) {
            zV9 = ViewDataBinding.v(bool7);
            if ((j & 2305843009213693952L) != 0) {
                if (zV9) {
                    j |= 524288;
                } else {
                    j |= 262144;
                }
            }
            if ((j & 8796093022208L) != 0) {
                if (zV9) {
                    j |= 2097152;
                } else {
                    j |= 1048576;
                }
            }
            if ((j & 8523776) != 0) {
                if (zV9) {
                    j |= 35184372088832L;
                } else {
                    j |= 17592186044416L;
                }
            }
            if (zV9) {
                i6 = 0;
            } else {
                i6 = 8;
            }
            if ((j & 135168) != 0) {
                if (zV9) {
                    j21 = 140737488355328L;
                } else {
                    j21 = 70368744177664L;
                }
                j |= j21;
            }
            if (zV9) {
                i5 = 0;
            } else {
                i5 = 8;
            }
        } else {
            i5 = 0;
            i6 = 0;
        }
        drawableA = null;
        if ((j & 185855) != 0) {
            j13 = j & 180225;
            if (j13 != 0) {
                if (budsDetailedInfoViewModel != null) {
                    mutableLiveData7 = budsDetailedInfoViewModel.C;
                } else {
                    mutableLiveData7 = null;
                }
                x(0, mutableLiveData7);
                if (mutableLiveData7 != null) {
                    bool4 = (Boolean) mutableLiveData7.d();
                } else {
                    bool4 = null;
                }
                zV6 = ViewDataBinding.v(bool4);
                if (j13 != 0) {
                    if (zV6) {
                        j20 = 2251799947902976L;
                    } else {
                        j20 = 1125899973951488L;
                    }
                    j |= j20;
                }
            } else {
                zV6 = false;
            }
            if ((j & 147458) == 0) {
                num3 = null;
            } else {
                if (budsDetailedInfoViewModel != null) {
                    mutableLiveData6 = budsDetailedInfoViewModel.F;
                } else {
                    mutableLiveData6 = null;
                }
                x(1, mutableLiveData6);
                if (mutableLiveData6 != null) {
                    num3 = (Integer) mutableLiveData6.d();
                } else {
                    num3 = null;
                }
            }
            if ((j & 147460) != 0) {
                if (budsDetailedInfoViewModel != null) {
                    mutableLiveData5 = budsDetailedInfoViewModel.G;
                } else {
                    mutableLiveData5 = null;
                }
                bool = bool5;
                x(2, mutableLiveData5);
                if (mutableLiveData5 != null) {
                    num4 = (Integer) mutableLiveData5.d();
                }
                j14 = j & 148488;
                Integer num7 = num4;
                if (j14 != 0) {
                    if (budsDetailedInfoViewModel != null) {
                        mutableLiveData4 = budsDetailedInfoViewModel.E;
                    } else {
                        mutableLiveData4 = null;
                    }
                    j18 = j;
                    x(3, mutableLiveData4);
                    if (mutableLiveData4 != null) {
                        bool3 = (Boolean) mutableLiveData4.d();
                    } else {
                        bool3 = null;
                    }
                    zV7 = ViewDataBinding.v(bool3);
                    if (j14 != 0) {
                        if (zV7) {
                            j19 = 34393292800L;
                        } else {
                            j19 = 17196646400L;
                        }
                        j = j18 | j19;
                    } else {
                        j = j18;
                    }
                } else {
                    zV7 = false;
                }
                if ((j & 147472) != 0) {
                    if (budsDetailedInfoViewModel != null) {
                        mutableLiveData3 = budsDetailedInfoViewModel.u;
                    } else {
                        mutableLiveData3 = null;
                    }
                    z2 = zV7;
                    x(4, mutableLiveData3);
                    if (mutableLiveData3 != null) {
                        str = (String) mutableLiveData3.d();
                    }
                    j15 = j & 151584;
                    if (j15 != 0) {
                        if (budsDetailedInfoViewModel != null) {
                            mutableLiveData2 = budsDetailedInfoViewModel.D;
                        } else {
                            mutableLiveData2 = null;
                        }
                        j16 = j;
                        x(5, mutableLiveData2);
                        if (mutableLiveData2 != null) {
                            bool2 = (Boolean) mutableLiveData2.d();
                        } else {
                            bool2 = null;
                        }
                        zV8 = ViewDataBinding.v(bool2);
                        if (j15 != 0) {
                            if (zV8) {
                                j17 = 2305843009222082560L;
                            } else {
                                j17 = 1152921504611041280L;
                            }
                            j = j16 | j17;
                        } else {
                            j = j16;
                        }
                    } else {
                        zV8 = false;
                    }
                    if ((j & 147520) != 0) {
                        z3 = zV8;
                        if (budsDetailedInfoViewModel != null) {
                            mutableLiveData = budsDetailedInfoViewModel.H;
                        } else {
                            mutableLiveData = null;
                        }
                        j3 = j;
                        x(6, mutableLiveData);
                        if (mutableLiveData != null) {
                            num2 = (Integer) mutableLiveData.d();
                        }
                        if ((j3 & 147584) == 0) {
                            str4 = null;
                        } else {
                            if (budsDetailedInfoViewModel != null) {
                                observableField2 = budsDetailedInfoViewModel.n1;
                            } else {
                                observableField2 = null;
                            }
                            y(7, observableField2);
                            if (observableField2 != null) {
                                str4 = (String) observableField2.g;
                            } else {
                                str4 = null;
                            }
                        }
                        if ((j3 & 147712) == 0) {
                            if (budsDetailedInfoViewModel != null) {
                                observableField = budsDetailedInfoViewModel.p1;
                            } else {
                                observableField = null;
                            }
                            y(8, observableField);
                            if (observableField != null) {
                                str3 = (String) observableField.g;
                            }
                            z = zV6;
                            str2 = str4;
                            num = num7;
                        }
                        str3 = null;
                        z = zV6;
                        str2 = str4;
                        num = num7;
                    } else {
                        z3 = zV8;
                        j3 = j;
                    }
                    num2 = null;
                    if ((j3 & 147584) == 0) {
                        str4 = null;
                    } else {
                        if (budsDetailedInfoViewModel != null) {
                            observableField2 = budsDetailedInfoViewModel.n1;
                        } else {
                            observableField2 = null;
                        }
                        y(7, observableField2);
                        if (observableField2 != null) {
                            str4 = (String) observableField2.g;
                        } else {
                            str4 = null;
                        }
                    }
                    if ((j3 & 147712) == 0) {
                        if (budsDetailedInfoViewModel != null) {
                            observableField = budsDetailedInfoViewModel.p1;
                        } else {
                            observableField = null;
                        }
                        y(8, observableField);
                        if (observableField != null) {
                            str3 = (String) observableField.g;
                        }
                        z = zV6;
                        str2 = str4;
                        num = num7;
                    }
                    str3 = null;
                    z = zV6;
                    str2 = str4;
                    num = num7;
                } else {
                    z2 = zV7;
                }
                str = null;
                j15 = j & 151584;
                if (j15 != 0) {
                    if (budsDetailedInfoViewModel != null) {
                        mutableLiveData2 = budsDetailedInfoViewModel.D;
                    } else {
                        mutableLiveData2 = null;
                    }
                    j16 = j;
                    x(5, mutableLiveData2);
                    if (mutableLiveData2 != null) {
                        bool2 = (Boolean) mutableLiveData2.d();
                    } else {
                        bool2 = null;
                    }
                    zV8 = ViewDataBinding.v(bool2);
                    if (j15 != 0) {
                        if (zV8) {
                            j17 = 2305843009222082560L;
                        } else {
                            j17 = 1152921504611041280L;
                        }
                        j = j16 | j17;
                    } else {
                        j = j16;
                    }
                } else {
                    zV8 = false;
                }
                if ((j & 147520) != 0) {
                    z3 = zV8;
                    if (budsDetailedInfoViewModel != null) {
                        mutableLiveData = budsDetailedInfoViewModel.H;
                    } else {
                        mutableLiveData = null;
                    }
                    j3 = j;
                    x(6, mutableLiveData);
                    if (mutableLiveData != null) {
                        num2 = (Integer) mutableLiveData.d();
                    }
                    if ((j3 & 147584) == 0) {
                        str4 = null;
                    } else {
                        if (budsDetailedInfoViewModel != null) {
                            observableField2 = budsDetailedInfoViewModel.n1;
                        } else {
                            observableField2 = null;
                        }
                        y(7, observableField2);
                        if (observableField2 != null) {
                            str4 = (String) observableField2.g;
                        } else {
                            str4 = null;
                        }
                    }
                    if ((j3 & 147712) == 0) {
                        if (budsDetailedInfoViewModel != null) {
                            observableField = budsDetailedInfoViewModel.p1;
                        } else {
                            observableField = null;
                        }
                        y(8, observableField);
                        if (observableField != null) {
                            str3 = (String) observableField.g;
                        }
                        z = zV6;
                        str2 = str4;
                        num = num7;
                    }
                    str3 = null;
                    z = zV6;
                    str2 = str4;
                    num = num7;
                } else {
                    z3 = zV8;
                    j3 = j;
                }
                num2 = null;
                if ((j3 & 147584) == 0) {
                    str4 = null;
                } else {
                    if (budsDetailedInfoViewModel != null) {
                        observableField2 = budsDetailedInfoViewModel.n1;
                    } else {
                        observableField2 = null;
                    }
                    y(7, observableField2);
                    if (observableField2 != null) {
                        str4 = (String) observableField2.g;
                    } else {
                        str4 = null;
                    }
                }
                if ((j3 & 147712) == 0) {
                    if (budsDetailedInfoViewModel != null) {
                        observableField = budsDetailedInfoViewModel.p1;
                    } else {
                        observableField = null;
                    }
                    y(8, observableField);
                    if (observableField != null) {
                        str3 = (String) observableField.g;
                    }
                    z = zV6;
                    str2 = str4;
                    num = num7;
                }
                str3 = null;
                z = zV6;
                str2 = str4;
                num = num7;
            } else {
                bool = bool5;
            }
            num4 = null;
            j14 = j & 148488;
            Integer num8 = num4;
            if (j14 != 0) {
                if (budsDetailedInfoViewModel != null) {
                    mutableLiveData4 = budsDetailedInfoViewModel.E;
                } else {
                    mutableLiveData4 = null;
                }
                j18 = j;
                x(3, mutableLiveData4);
                if (mutableLiveData4 != null) {
                    bool3 = (Boolean) mutableLiveData4.d();
                } else {
                    bool3 = null;
                }
                zV7 = ViewDataBinding.v(bool3);
                if (j14 != 0) {
                    if (zV7) {
                        j19 = 34393292800L;
                    } else {
                        j19 = 17196646400L;
                    }
                    j = j18 | j19;
                } else {
                    j = j18;
                }
            } else {
                zV7 = false;
            }
            if ((j & 147472) != 0) {
                if (budsDetailedInfoViewModel != null) {
                    mutableLiveData3 = budsDetailedInfoViewModel.u;
                } else {
                    mutableLiveData3 = null;
                }
                z2 = zV7;
                x(4, mutableLiveData3);
                if (mutableLiveData3 != null) {
                    str = (String) mutableLiveData3.d();
                }
                j15 = j & 151584;
                if (j15 != 0) {
                    if (budsDetailedInfoViewModel != null) {
                        mutableLiveData2 = budsDetailedInfoViewModel.D;
                    } else {
                        mutableLiveData2 = null;
                    }
                    j16 = j;
                    x(5, mutableLiveData2);
                    if (mutableLiveData2 != null) {
                        bool2 = (Boolean) mutableLiveData2.d();
                    } else {
                        bool2 = null;
                    }
                    zV8 = ViewDataBinding.v(bool2);
                    if (j15 != 0) {
                        if (zV8) {
                            j17 = 2305843009222082560L;
                        } else {
                            j17 = 1152921504611041280L;
                        }
                        j = j16 | j17;
                    } else {
                        j = j16;
                    }
                } else {
                    zV8 = false;
                }
                if ((j & 147520) != 0) {
                    z3 = zV8;
                    if (budsDetailedInfoViewModel != null) {
                        mutableLiveData = budsDetailedInfoViewModel.H;
                    } else {
                        mutableLiveData = null;
                    }
                    j3 = j;
                    x(6, mutableLiveData);
                    if (mutableLiveData != null) {
                        num2 = (Integer) mutableLiveData.d();
                    }
                    if ((j3 & 147584) == 0) {
                        str4 = null;
                    } else {
                        if (budsDetailedInfoViewModel != null) {
                            observableField2 = budsDetailedInfoViewModel.n1;
                        } else {
                            observableField2 = null;
                        }
                        y(7, observableField2);
                        if (observableField2 != null) {
                            str4 = (String) observableField2.g;
                        } else {
                            str4 = null;
                        }
                    }
                    if ((j3 & 147712) == 0) {
                        if (budsDetailedInfoViewModel != null) {
                            observableField = budsDetailedInfoViewModel.p1;
                        } else {
                            observableField = null;
                        }
                        y(8, observableField);
                        if (observableField != null) {
                            str3 = (String) observableField.g;
                        }
                        z = zV6;
                        str2 = str4;
                        num = num8;
                    }
                    str3 = null;
                    z = zV6;
                    str2 = str4;
                    num = num8;
                } else {
                    z3 = zV8;
                    j3 = j;
                }
                num2 = null;
                if ((j3 & 147584) == 0) {
                    str4 = null;
                } else {
                    if (budsDetailedInfoViewModel != null) {
                        observableField2 = budsDetailedInfoViewModel.n1;
                    } else {
                        observableField2 = null;
                    }
                    y(7, observableField2);
                    if (observableField2 != null) {
                        str4 = (String) observableField2.g;
                    } else {
                        str4 = null;
                    }
                }
                if ((j3 & 147712) == 0) {
                    if (budsDetailedInfoViewModel != null) {
                        observableField = budsDetailedInfoViewModel.p1;
                    } else {
                        observableField = null;
                    }
                    y(8, observableField);
                    if (observableField != null) {
                        str3 = (String) observableField.g;
                    }
                    z = zV6;
                    str2 = str4;
                    num = num8;
                }
                str3 = null;
                z = zV6;
                str2 = str4;
                num = num8;
            } else {
                z2 = zV7;
            }
            str = null;
            j15 = j & 151584;
            if (j15 != 0) {
                if (budsDetailedInfoViewModel != null) {
                    mutableLiveData2 = budsDetailedInfoViewModel.D;
                } else {
                    mutableLiveData2 = null;
                }
                j16 = j;
                x(5, mutableLiveData2);
                if (mutableLiveData2 != null) {
                    bool2 = (Boolean) mutableLiveData2.d();
                } else {
                    bool2 = null;
                }
                zV8 = ViewDataBinding.v(bool2);
                if (j15 != 0) {
                    if (zV8) {
                        j17 = 2305843009222082560L;
                    } else {
                        j17 = 1152921504611041280L;
                    }
                    j = j16 | j17;
                } else {
                    j = j16;
                }
            } else {
                zV8 = false;
            }
            if ((j & 147520) != 0) {
                z3 = zV8;
                if (budsDetailedInfoViewModel != null) {
                    mutableLiveData = budsDetailedInfoViewModel.H;
                } else {
                    mutableLiveData = null;
                }
                j3 = j;
                x(6, mutableLiveData);
                if (mutableLiveData != null) {
                    num2 = (Integer) mutableLiveData.d();
                }
                if ((j3 & 147584) == 0) {
                    str4 = null;
                } else {
                    if (budsDetailedInfoViewModel != null) {
                        observableField2 = budsDetailedInfoViewModel.n1;
                    } else {
                        observableField2 = null;
                    }
                    y(7, observableField2);
                    if (observableField2 != null) {
                        str4 = (String) observableField2.g;
                    } else {
                        str4 = null;
                    }
                }
                if ((j3 & 147712) == 0) {
                    if (budsDetailedInfoViewModel != null) {
                        observableField = budsDetailedInfoViewModel.p1;
                    } else {
                        observableField = null;
                    }
                    y(8, observableField);
                    if (observableField != null) {
                        str3 = (String) observableField.g;
                    }
                    z = zV6;
                    str2 = str4;
                    num = num8;
                }
                str3 = null;
                z = zV6;
                str2 = str4;
                num = num8;
            } else {
                z3 = zV8;
                j3 = j;
            }
            num2 = null;
            if ((j3 & 147584) == 0) {
                str4 = null;
            } else {
                if (budsDetailedInfoViewModel != null) {
                    observableField2 = budsDetailedInfoViewModel.n1;
                } else {
                    observableField2 = null;
                }
                y(7, observableField2);
                if (observableField2 != null) {
                    str4 = (String) observableField2.g;
                } else {
                    str4 = null;
                }
            }
            if ((j3 & 147712) == 0) {
                if (budsDetailedInfoViewModel != null) {
                    observableField = budsDetailedInfoViewModel.p1;
                } else {
                    observableField = null;
                }
                y(8, observableField);
                if (observableField != null) {
                    str3 = (String) observableField.g;
                }
                z = zV6;
                str2 = str4;
                num = num8;
            }
            str3 = null;
            z = zV6;
            str2 = str4;
            num = num8;
        } else {
            bool = bool5;
            j3 = j;
            str = null;
            num = null;
            num2 = null;
            str2 = null;
            str3 = null;
            num3 = null;
            z = false;
            z2 = false;
            z3 = false;
        }
        if ((j3 & 163840) != 0) {
            zV5 = ViewDataBinding.v(bool8);
            if ((j3 & 2251799813685248L) != 0) {
                if (zV5) {
                    j3 |= 2199023255552L;
                } else {
                    j3 |= 1099511627776L;
                }
            }
            if ((j3 & 144115188076019712L) != 0) {
                if (zV5) {
                    j3 |= 36028797018963968L;
                } else {
                    j3 |= 18014398509481984L;
                }
            }
            if ((j3 & 134217728) != 0) {
                if (zV5) {
                    j3 |= Long.MIN_VALUE;
                } else {
                    j3 |= 4611686018427387904L;
                }
            }
            if (zV5) {
                i7 = 0;
            } else {
                i7 = 4;
            }
        } else {
            i7 = 0;
        }
        if ((j3 & 34930163712L) != 0) {
            zV4 = ViewDataBinding.v(bool);
            if ((j3 & 33686528) != 0) {
                if (zV4) {
                    j3 |= 8589934592L;
                } else {
                    j3 |= 4294967296L;
                }
            }
            if ((j3 & 536870912) != 0) {
                if (zV4) {
                    j3 |= 137438953472L;
                } else {
                    j3 |= 68719476736L;
                }
            }
            if ((j3 & 34359738368L) != 0) {
                if (zV4) {
                    j12 = j3 | 562949953421312L;
                } else {
                    j12 = j3 | 281474976710656L;
                }
                j3 = j12;
            }
            if ((j3 & 33554432) != 0) {
                if (zV4) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
            }
            if ((j3 & 536870912) != 0) {
                i9 = 0;
            } else {
                i9 = 0;
            }
            if ((j3 & 34359738368L) != 0) {
                linearLayout3 = this.X;
                if (zV4) {
                    context2 = linearLayout3.getContext();
                    i27 = R.drawable.bg_icon_rectangle_container;
                } else {
                    context2 = linearLayout3.getContext();
                    i27 = R.drawable.bg_icon_circle_container;
                }
                drawableA2 = AppCompatResources.a(context2, i27);
                i8 = i2;
            } else {
                bool8 = bool8;
                i8 = i2;
                drawableA2 = null;
            }
        } else {
            bool8 = bool8;
            i8 = i2;
            drawableA2 = null;
            i9 = 0;
        }
        if ((j3 & 2305851805315104768L) != 0) {
            zV3 = ViewDataBinding.v(bool7);
            if ((j3 & 2305843009213693952L) != 0) {
                if (zV3) {
                    j3 |= 524288;
                } else {
                    j3 |= 262144;
                }
            }
            if ((j3 & 8796093022208L) != 0) {
                if (zV3) {
                    j3 |= 2097152;
                } else {
                    j3 |= 1048576;
                }
            }
            if ((j3 & 8523776) != 0) {
                if (zV3) {
                    j11 = j3 | 35184372088832L;
                } else {
                    j11 = j3 | 17592186044416L;
                }
                j3 = j11;
            }
            if ((j3 & 2305843009213693952L) != 0) {
                linearLayout2 = this.Z;
                if (zV3) {
                    context = linearLayout2.getContext();
                    i26 = R.drawable.bg_icon_rectangle_container;
                } else {
                    context = linearLayout2.getContext();
                    i26 = R.drawable.bg_icon_circle_container;
                }
                drawableA6 = AppCompatResources.a(context, i26);
            } else {
                z = z;
                drawableA6 = null;
            }
            if ((j3 & 8796093022208L) != 0) {
                i11 = 0;
            } else {
                i11 = 0;
            }
            if ((j3 & 8388608) != 0) {
                if (zV3) {
                    i6 = 0;
                } else {
                    i6 = 8;
                }
            }
            drawable = drawableA6;
            i10 = i6;
        } else {
            drawableA2 = drawableA2;
            z = z;
            i10 = i6;
            drawable = null;
            i11 = 0;
        }
        if ((j3 & 146366988023758848L) != 0) {
            zV2 = ViewDataBinding.v(bool8);
            if ((j3 & 2251799813685248L) != 0) {
                if (zV2) {
                    j3 |= 2199023255552L;
                } else {
                    j3 |= 1099511627776L;
                }
            }
            if ((j3 & 144115188076019712L) != 0) {
                if (zV2) {
                    j3 |= 36028797018963968L;
                } else {
                    j3 |= 18014398509481984L;
                }
            }
            if ((j3 & 134217728) != 0) {
                if (zV2) {
                    j10 = j3 | Long.MIN_VALUE;
                } else {
                    j10 = j3 | 4611686018427387904L;
                }
                j3 = j10;
            }
            if ((j3 & 2251799813685248L) != 0) {
                i12 = i11;
                linearLayout = this.W;
                if (zV2) {
                    drawableA5 = AppCompatResources.a(linearLayout.getContext(), R.drawable.bg_icon_rectangle_container);
                } else {
                    drawableA5 = AppCompatResources.a(linearLayout.getContext(), R.drawable.bg_icon_circle_container);
                }
            } else {
                i12 = i11;
                drawableA5 = null;
            }
            if ((j3 & 144115188075855872L) != 0) {
                if (zV2) {
                    i7 = 0;
                } else {
                    i7 = 4;
                }
            }
            if ((j3 & 134217728) != 0) {
                if (zV2) {
                    i14 = 0;
                } else {
                    i14 = 8;
                }
                drawable2 = drawableA5;
                i13 = i7;
            } else {
                drawable2 = drawableA5;
            }
            j4 = j3 & 151584;
            if (j4 != 0) {
                if (z3) {
                    i25 = i10;
                } else {
                    i25 = 8;
                }
                if (z3) {
                    drawableA3 = drawable;
                } else {
                    drawableA3 = AppCompatResources.a(this.Z.getContext(), R.drawable.bg_icon_circle_container);
                }
                i15 = i25;
            } else {
                i8 = i8;
                i14 = i14;
                drawableA3 = null;
                i15 = 0;
            }
            j5 = j3 & 148488;
            if (j5 != 0) {
                if (z2) {
                    i24 = i8;
                } else {
                    i24 = 8;
                }
                if (z2) {
                    drawableA4 = drawableA2;
                } else {
                    drawableA4 = AppCompatResources.a(this.X.getContext(), R.drawable.bg_icon_circle_container);
                }
                i16 = i24;
            } else {
                num = num;
                i = i;
                drawableA4 = null;
                i16 = 0;
            }
            j6 = j3 & 180225;
            if (j6 != 0) {
                if (z) {
                    i23 = i14;
                } else {
                    i23 = 8;
                }
                if (z) {
                    drawableA = drawable2;
                } else {
                    drawableA = AppCompatResources.a(this.W.getContext(), R.drawable.bg_icon_circle_container);
                }
                i17 = i23;
            } else {
                i16 = i16;
                drawableA4 = drawableA4;
                i17 = 0;
            }
            drawable3 = drawableA;
            j7 = j3 & 134144;
            if (j7 != 0) {
                if (!zV) {
                    i9 = 4;
                }
                i18 = i9;
            } else {
                i18 = 0;
            }
            j8 = j3 & 137216;
            if (j8 != 0) {
                if (!zV) {
                    i12 = 4;
                }
                i19 = i12;
            } else {
                i19 = 0;
            }
            j9 = j3 & 165888;
            if (j9 != 0) {
                if (zV) {
                    i22 = i13;
                } else {
                    i22 = 4;
                }
                i20 = i22;
            } else {
                i20 = 0;
            }
            if ((j3 & 133120) != 0) {
                i21 = i10;
                this.z.setVisibility(i4);
                this.D.setVisibility(i3);
                this.G.setEnabled(zV);
                this.G.setClickable(zV);
                this.I.setVisibility(i3);
                this.L.setVisibility(i3);
                this.N.setVisibility(i3);
                if (ViewDataBinding.t >= 11) {
                    this.G.setAlpha(f);
                }
            } else {
                i21 = i10;
            }
            if ((j3 & 131072) != 0) {
                this.A.setSelected(true);
            }
            if ((j3 & 147472) != 0) {
                TextViewBindingAdapter.a(this.A, str);
            }
            if (j9 != 0) {
                this.B.setVisibility(i20);
            }
            if ((j3 & 147458) != 0) {
                Utils.E(this.B, num3);
            }
            if (j6 != 0) {
                this.C.setVisibility(i17);
                this.W.setBackground(drawable3);
            }
            if ((j3 & 163840) != 0) {
                this.E.setVisibility(i13);
            }
            if ((j3 & 147712) != 0) {
                this.F.setColorId(str3);
            }
            if ((j3 & 147584) != 0) {
                this.F.setModelId(str2);
            }
            if (j4 != 0) {
                this.H.setVisibility(i15);
                this.Z.setBackground(drawableA3);
            }
            if ((j3 & 135168) != 0) {
                this.J.setVisibility(i21);
                this.a0.setVisibility(i5);
            }
            if ((j3 & 147460) != 0) {
                Utils.E(this.K, num);
            }
            if (j8 != 0) {
                this.K.setVisibility(i19);
            }
            if (j5 != 0) {
                this.X.setBackground(drawableA4);
                this.M.setVisibility(i16);
            }
            if ((j3 & j2) != 0) {
                this.Y.setVisibility(i);
                this.O.setVisibility(i8);
            }
            if ((j3 & 147520) != 0) {
                Utils.E(this.P, num2);
            }
            if (j7 != 0) {
                this.P.setVisibility(i18);
            }
        }
        num2 = num2;
        i12 = i11;
        drawable2 = null;
        i13 = i7;
        i14 = 0;
        j4 = j3 & 151584;
        if (j4 != 0) {
            if (z3) {
                i25 = i10;
            } else {
                i25 = 8;
            }
            if (z3) {
                drawableA3 = drawable;
            } else {
                drawableA3 = AppCompatResources.a(this.Z.getContext(), R.drawable.bg_icon_circle_container);
            }
            i15 = i25;
        } else {
            i8 = i8;
            i14 = i14;
            drawableA3 = null;
            i15 = 0;
        }
        j5 = j3 & 148488;
        if (j5 != 0) {
            if (z2) {
                i24 = i8;
            } else {
                i24 = 8;
            }
            if (z2) {
                drawableA4 = drawableA2;
            } else {
                drawableA4 = AppCompatResources.a(this.X.getContext(), R.drawable.bg_icon_circle_container);
            }
            i16 = i24;
        } else {
            num = num;
            i = i;
            drawableA4 = null;
            i16 = 0;
        }
        j6 = j3 & 180225;
        if (j6 != 0) {
            if (z) {
                i23 = i14;
            } else {
                i23 = 8;
            }
            if (z) {
                drawableA = drawable2;
            } else {
                drawableA = AppCompatResources.a(this.W.getContext(), R.drawable.bg_icon_circle_container);
            }
            i17 = i23;
        } else {
            i16 = i16;
            drawableA4 = drawableA4;
            i17 = 0;
        }
        drawable3 = drawableA;
        j7 = j3 & 134144;
        if (j7 != 0) {
            if (!zV) {
                i9 = 4;
            }
            i18 = i9;
        } else {
            i18 = 0;
        }
        j8 = j3 & 137216;
        if (j8 != 0) {
            if (!zV) {
                i12 = 4;
            }
            i19 = i12;
        } else {
            i19 = 0;
        }
        j9 = j3 & 165888;
        if (j9 != 0) {
            if (zV) {
                i22 = i13;
            } else {
                i22 = 4;
            }
            i20 = i22;
        } else {
            i20 = 0;
        }
        if ((j3 & 133120) != 0) {
            i21 = i10;
            this.z.setVisibility(i4);
            this.D.setVisibility(i3);
            this.G.setEnabled(zV);
            this.G.setClickable(zV);
            this.I.setVisibility(i3);
            this.L.setVisibility(i3);
            this.N.setVisibility(i3);
            if (ViewDataBinding.t >= 11) {
                this.G.setAlpha(f);
            }
        } else {
            i21 = i10;
        }
        if ((j3 & 131072) != 0) {
            this.A.setSelected(true);
        }
        if ((j3 & 147472) != 0) {
            TextViewBindingAdapter.a(this.A, str);
        }
        if (j9 != 0) {
            this.B.setVisibility(i20);
        }
        if ((j3 & 147458) != 0) {
            Utils.E(this.B, num3);
        }
        if (j6 != 0) {
            this.C.setVisibility(i17);
            this.W.setBackground(drawable3);
        }
        if ((j3 & 163840) != 0) {
            this.E.setVisibility(i13);
        }
        if ((j3 & 147712) != 0) {
            this.F.setColorId(str3);
        }
        if ((j3 & 147584) != 0) {
            this.F.setModelId(str2);
        }
        if (j4 != 0) {
            this.H.setVisibility(i15);
            this.Z.setBackground(drawableA3);
        }
        if ((j3 & 135168) != 0) {
            this.J.setVisibility(i21);
            this.a0.setVisibility(i5);
        }
        if ((j3 & 147460) != 0) {
            Utils.E(this.K, num);
        }
        if (j8 != 0) {
            this.K.setVisibility(i19);
        }
        if (j5 != 0) {
            this.X.setBackground(drawableA4);
            this.M.setVisibility(i16);
        }
        if ((j3 & j2) != 0) {
            this.Y.setVisibility(i);
            this.O.setVisibility(i8);
        }
        if ((j3 & 147520) != 0) {
            Utils.E(this.P, num2);
        }
        if (j7 != 0) {
            this.P.setVisibility(i18);
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean l() {
        synchronized (this) {
            try {
                if (this.b0 == 0 && this.c0 == 0) {
                    return false;
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.databinding.ViewDataBinding
    public final void n() {
        synchronized (this) {
            this.b0 = 131072L;
            this.c0 = 0L;
        }
        t();
    }

    @Override // androidx.databinding.ViewDataBinding
    public final boolean q(int i, int i2, Object obj) {
        switch (i) {
            case 0:
                if (i2 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.b0 |= 1;
                    break;
                }
                return true;
            case 1:
                if (i2 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.b0 |= 2;
                    break;
                }
                return true;
            case 2:
                if (i2 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.b0 |= 4;
                    break;
                }
                return true;
            case 3:
                if (i2 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.b0 |= 8;
                    break;
                }
                return true;
            case 4:
                if (i2 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.b0 |= 16;
                    break;
                }
                return true;
            case 5:
                if (i2 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.b0 |= 32;
                    break;
                }
                return true;
            case 6:
                if (i2 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.b0 |= 64;
                    break;
                }
                return true;
            case 7:
                if (i2 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.b0 |= 128;
                    break;
                }
                return true;
            case 8:
                if (i2 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.b0 |= 256;
                    break;
                }
                return true;
            default:
                return false;
        }
    }

    @Override // com.motorola.motobuds.databinding.CaseOpenLayoutBinding
    public final void z(BudsDetailedInfoViewModel budsDetailedInfoViewModel) throws Throwable {
        this.V = budsDetailedInfoViewModel;
        synchronized (this) {
            this.b0 |= 16384;
        }
        c(5);
        t();
    }
}
