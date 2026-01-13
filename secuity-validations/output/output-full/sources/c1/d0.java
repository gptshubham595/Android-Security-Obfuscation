package c1;

import android.content.res.Resources;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.Trace;
import android.text.Layout;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import com.example.sample.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class d0 extends h2.b {
    public static final i.u N;
    public final i.w A;
    public final i.t B;
    public final i.t C;
    public final String D;
    public final String E;
    public final b1.m F;
    public final i.v G;
    public c2 H;
    public boolean I;
    public final i.t J;
    public final androidx.lifecycle.z K;
    public final ArrayList L;
    public final c0 M;

    /* renamed from: d, reason: collision with root package name */
    public final w f685d;

    /* renamed from: e, reason: collision with root package name */
    public int f686e = Integer.MIN_VALUE;

    /* renamed from: f, reason: collision with root package name */
    public final c0 f687f;

    /* renamed from: g, reason: collision with root package name */
    public final AccessibilityManager f688g;

    /* renamed from: h, reason: collision with root package name */
    public long f689h;

    /* renamed from: i, reason: collision with root package name */
    public final x f690i;

    /* renamed from: j, reason: collision with root package name */
    public final y f691j;

    /* renamed from: k, reason: collision with root package name */
    public List f692k;

    /* renamed from: l, reason: collision with root package name */
    public final Handler f693l;

    /* renamed from: m, reason: collision with root package name */
    public final b1.d1 f694m;

    /* renamed from: n, reason: collision with root package name */
    public int f695n;

    /* renamed from: o, reason: collision with root package name */
    public int f696o;

    /* renamed from: p, reason: collision with root package name */
    public final i.v f697p;

    /* renamed from: q, reason: collision with root package name */
    public final i.v f698q;

    /* renamed from: r, reason: collision with root package name */
    public final i.p0 f699r;

    /* renamed from: s, reason: collision with root package name */
    public final i.p0 f700s;

    /* renamed from: t, reason: collision with root package name */
    public int f701t;

    /* renamed from: u, reason: collision with root package name */
    public Integer f702u;

    /* renamed from: v, reason: collision with root package name */
    public final i.g f703v;

    /* renamed from: w, reason: collision with root package name */
    public final y3.c f704w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f705x;

    /* renamed from: y, reason: collision with root package name */
    public a0 f706y;

    /* renamed from: z, reason: collision with root package name */
    public i.v f707z;

    static {
        int[] iArr = {R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31};
        int i4 = i.k.f1542a;
        i.u uVar = new i.u(32);
        int i5 = uVar.f1588b;
        if (i5 < 0) {
            j.a.d("");
            throw null;
        }
        int i6 = i5 + 32;
        int[] iArr2 = uVar.f1587a;
        if (iArr2.length < i6) {
            int[] iArrCopyOf = Arrays.copyOf(iArr2, Math.max(i6, (iArr2.length * 3) / 2));
            p3.g.d(iArrCopyOf, "copyOf(...)");
            uVar.f1587a = iArrCopyOf;
        }
        int[] iArr3 = uVar.f1587a;
        int i7 = uVar.f1588b;
        if (i5 != i7) {
            e3.l.N(iArr3, iArr3, i6, i5, i7);
        }
        e3.l.Q(iArr, iArr3, i5, 0, 12);
        uVar.f1588b += 32;
        N = uVar;
    }

    /* JADX WARN: Type inference failed for: r3v3, types: [c1.x] */
    /* JADX WARN: Type inference failed for: r3v4, types: [c1.y] */
    public d0(w wVar) {
        this.f685d = wVar;
        int i4 = 0;
        this.f687f = new c0(this, i4);
        Object systemService = wVar.getContext().getSystemService("accessibility");
        p3.g.c(systemService, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        AccessibilityManager accessibilityManager = (AccessibilityManager) systemService;
        this.f688g = accessibilityManager;
        this.f689h = 100L;
        this.f690i = new AccessibilityManager.AccessibilityStateChangeListener() { // from class: c1.x
            @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
            public final void onAccessibilityStateChanged(boolean z4) {
                d0 d0Var = this.f950a;
                d0Var.f692k = z4 ? d0Var.f688g.getEnabledAccessibilityServiceList(-1) : e3.u.f1130d;
            }
        };
        this.f691j = new AccessibilityManager.TouchExplorationStateChangeListener() { // from class: c1.y
            @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
            public final void onTouchExplorationStateChanged(boolean z4) {
                d0 d0Var = this.f956a;
                d0Var.f692k = d0Var.f688g.getEnabledAccessibilityServiceList(-1);
            }
        };
        this.f692k = accessibilityManager.getEnabledAccessibilityServiceList(-1);
        this.f693l = new Handler(Looper.getMainLooper());
        this.f694m = new b1.d1(this);
        this.f695n = Integer.MIN_VALUE;
        this.f696o = Integer.MIN_VALUE;
        this.f697p = new i.v();
        this.f698q = new i.v();
        this.f699r = new i.p0();
        this.f700s = new i.p0();
        this.f701t = -1;
        this.f703v = new i.g();
        this.f704w = y3.j.a(1, null, 6);
        this.f705x = true;
        i.v vVar = i.m.f1551a;
        p3.g.c(vVar, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        this.f707z = vVar;
        this.A = new i.w();
        this.B = new i.t();
        this.C = new i.t();
        this.D = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALBEFORE_VAL";
        this.E = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALAFTER_VAL";
        this.F = new b1.m(8);
        this.G = new i.v();
        i1.m mVarA = wVar.getSemanticsOwner().a();
        p3.g.c(vVar, "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>");
        this.H = new c2(mVarA, vVar);
        int i5 = i.j.f1540a;
        this.J = new i.t();
        wVar.addOnAttachStateChangeListener(new z(i4, this));
        this.K = new androidx.lifecycle.z(5, this);
        this.L = new ArrayList();
        this.M = new c0(this, 1);
    }

    public static Region A(n0.t tVar) {
        if (!(tVar instanceof n0.q)) {
            return null;
        }
        n0.q qVar = (n0.q) tVar;
        m0.c cVarA = qVar.a();
        Region region = new Region(new Rect((int) cVarA.f2137a, (int) cVarA.f2138b, (int) cVarA.f2139c, (int) cVarA.f2140d));
        Region region2 = new Region();
        n0.g gVar = qVar.f2275a;
        if (!(gVar instanceof n0.g)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        region2.setPath(gVar.f2262a, region);
        return region2;
    }

    public static CharSequence B(CharSequence charSequence) {
        if (charSequence.length() != 0) {
            int i4 = 100000;
            if (charSequence.length() > 100000) {
                if (Character.isHighSurrogate(charSequence.charAt(99999)) && Character.isLowSurrogate(charSequence.charAt(100000))) {
                    i4 = 99999;
                }
                CharSequence charSequenceSubSequence = charSequence.subSequence(0, i4);
                p3.g.c(charSequenceSubSequence, "null cannot be cast to non-null type T of androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.trimToSize");
                return charSequenceSubSequence;
            }
        }
        return charSequence;
    }

    public static String l(i1.m mVar) {
        l1.e eVar;
        if (mVar != null) {
            i1.i iVar = mVar.f1674d;
            i.f0 f0Var = iVar.f1665d;
            i1.u uVar = i1.r.f1703a;
            if (f0Var.c(uVar)) {
                return y1.a.a((List) iVar.b(uVar), ",", null, 62);
            }
            i1.u uVar2 = i1.r.C;
            if (f0Var.c(uVar2)) {
                Object objG = f0Var.g(uVar2);
                if (objG == null) {
                    objG = null;
                }
                l1.e eVar2 = (l1.e) objG;
                if (eVar2 != null) {
                    return eVar2.f1957e;
                }
            } else {
                Object objG2 = f0Var.g(i1.r.f1727y);
                if (objG2 == null) {
                    objG2 = null;
                }
                List list = (List) objG2;
                if (list != null && (eVar = (l1.e) e3.m.a0(list)) != null) {
                    return eVar.f1957e;
                }
            }
        }
        return null;
    }

    public static /* synthetic */ void s(d0 d0Var, int i4, int i5, Integer num, int i6) {
        if ((i6 & 4) != 0) {
            num = null;
        }
        d0Var.r(i4, i5, num, null);
    }

    public static Rect y(n0.t tVar) {
        if (!(tVar instanceof n0.r) && !(tVar instanceof n0.s)) {
            return null;
        }
        m0.c cVarA = tVar.a();
        return new Rect((int) cVarA.f2137a, (int) cVarA.f2138b, (int) cVarA.f2139c, (int) cVarA.f2140d);
    }

    public static float[] z(n0.t tVar) {
        if (!(tVar instanceof n0.s)) {
            return null;
        }
        m0.d dVar = ((n0.s) tVar).f2277a;
        long j4 = dVar.f2148h;
        long j5 = dVar.f2147g;
        long j6 = dVar.f2146f;
        long j7 = dVar.f2145e;
        return new float[]{Float.intBitsToFloat((int) (j7 >> 32)), Float.intBitsToFloat((int) (j7 & 4294967295L)), Float.intBitsToFloat((int) (j6 >> 32)), Float.intBitsToFloat((int) (j6 & 4294967295L)), Float.intBitsToFloat((int) (j5 >> 32)), Float.intBitsToFloat((int) (j5 & 4294967295L)), Float.intBitsToFloat((int) (j4 >> 32)), Float.intBitsToFloat((int) (j4 & 4294967295L))};
    }

    /* JADX WARN: Code restructure failed: missing block: B:52:0x013f, code lost:
    
        r28 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0149, code lost:
    
        if (((r7 & ((~r7) << 6)) & r20) == 0) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x014b, code lost:
    
        r25 = -1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void C() {
        /*
            Method dump skipped, instructions count: 530
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c1.d0.C():void");
    }

    @Override // h2.b
    public final b1.d1 a(View view) {
        return this.f694m;
    }

    public final void b(int i4, i2.g gVar, String str, Bundle bundle) {
        i1.m mVar;
        Region regionA;
        float[] fArrZ;
        Rect rectY;
        int i5;
        float fH;
        float fH2;
        float fG;
        float fG2;
        AccessibilityNodeInfo accessibilityNodeInfo;
        int i6;
        RectF rectF;
        AccessibilityNodeInfo accessibilityNodeInfo2 = gVar.f1749a;
        i1.n nVar = (i1.n) k().b(i4);
        if (nVar == null || (mVar = nVar.f1678a) == null) {
            return;
        }
        i1.i iVar = mVar.f1674d;
        i.f0 f0Var = iVar.f1665d;
        String strL = l(mVar);
        if (p3.g.a(str, this.D)) {
            int iD = this.B.d(i4);
            if (iD != -1) {
                accessibilityNodeInfo2.getExtras().putInt(str, iD);
                return;
            }
            return;
        }
        if (p3.g.a(str, this.E)) {
            int iD2 = this.C.d(i4);
            if (iD2 != -1) {
                accessibilityNodeInfo2.getExtras().putInt(str, iD2);
                return;
            }
            return;
        }
        boolean z4 = false;
        if (!f0Var.c(i1.h.f1639a) || bundle == null || !p3.g.a(str, "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY")) {
            i1.u uVar = i1.r.f1725w;
            if (f0Var.c(uVar) && bundle != null && p3.g.a(str, "androidx.compose.ui.semantics.testTag")) {
                Object objG = f0Var.g(uVar);
                String str2 = (String) (objG == null ? null : objG);
                if (str2 != null) {
                    accessibilityNodeInfo2.getExtras().putCharSequence(str, str2);
                    return;
                }
                return;
            }
            if (p3.g.a(str, "androidx.compose.ui.semantics.id")) {
                accessibilityNodeInfo2.getExtras().putInt(str, mVar.f1677g);
                return;
            }
            if (p3.g.a(str, "androidx.compose.ui.semantics.shapeType")) {
                Object objG2 = f0Var.g(i1.r.K);
                n0.y yVar = (n0.y) (objG2 == null ? null : objG2);
                if (yVar != null) {
                    n0.t tVarG = g(yVar, mVar);
                    if (tVarG instanceof n0.r) {
                        accessibilityNodeInfo2.getExtras().putInt("androidx.compose.ui.semantics.shapeType", 0);
                        accessibilityNodeInfo2.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRect", y(tVarG));
                        return;
                    } else if (tVarG instanceof n0.s) {
                        accessibilityNodeInfo2.getExtras().putInt("androidx.compose.ui.semantics.shapeType", 1);
                        accessibilityNodeInfo2.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRect", y(tVarG));
                        accessibilityNodeInfo2.getExtras().putFloatArray("androidx.compose.ui.semantics.shapeCorners", z(tVarG));
                        return;
                    } else {
                        if (!(tVarG instanceof n0.q)) {
                            throw new d3.d();
                        }
                        accessibilityNodeInfo2.getExtras().putInt("androidx.compose.ui.semantics.shapeType", 2);
                        accessibilityNodeInfo2.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRegion", A(tVarG));
                        return;
                    }
                }
                return;
            }
            if (p3.g.a(str, "androidx.compose.ui.semantics.shapeRect")) {
                Object objG3 = f0Var.g(i1.r.K);
                n0.y yVar2 = (n0.y) (objG3 == null ? null : objG3);
                if (yVar2 == null || (rectY = y(g(yVar2, mVar))) == null) {
                    return;
                }
                accessibilityNodeInfo2.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRect", rectY);
                return;
            }
            if (p3.g.a(str, "androidx.compose.ui.semantics.shapeCorners")) {
                Object objG4 = f0Var.g(i1.r.K);
                n0.y yVar3 = (n0.y) (objG4 == null ? null : objG4);
                if (yVar3 == null || (fArrZ = z(g(yVar3, mVar))) == null) {
                    return;
                }
                accessibilityNodeInfo2.getExtras().putFloatArray("androidx.compose.ui.semantics.shapeCorners", fArrZ);
                return;
            }
            if (p3.g.a(str, "androidx.compose.ui.semantics.shapeRegion")) {
                Object objG5 = f0Var.g(i1.r.K);
                n0.y yVar4 = (n0.y) (objG5 == null ? null : objG5);
                if (yVar4 == null || (regionA = A(g(yVar4, mVar))) == null) {
                    return;
                }
                accessibilityNodeInfo2.getExtras().putParcelable("androidx.compose.ui.semantics.shapeRegion", regionA);
                return;
            }
            return;
        }
        int i7 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX", -1);
        int i8 = bundle.getInt("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH", -1);
        if (i8 > 0 && i7 >= 0) {
            if (i7 < (strL != null ? strL.length() : Integer.MAX_VALUE)) {
                l1.d0 d0VarM = k0.m(iVar);
                if (d0VarM == null) {
                    return;
                }
                ArrayList arrayList = new ArrayList();
                int i9 = 0;
                while (i9 < i8) {
                    int i10 = i7 + i9;
                    if (i10 >= d0VarM.f1950a.f1939a.f1957e.length()) {
                        arrayList.add(z4);
                        i5 = i7;
                        accessibilityNodeInfo = accessibilityNodeInfo2;
                        i6 = i8;
                    } else {
                        f0.k kVar = d0VarM.f1951b;
                        l1.e eVar = (l1.e) ((l1.m) kVar.f1188c).f1989b;
                        if (i10 < 0 || i10 >= eVar.f1957e.length()) {
                            q1.a.a("offset(" + i10 + ") is out of bounds [0, " + eVar.f1957e.length() + ')');
                        }
                        ArrayList arrayList2 = (ArrayList) kVar.f1190e;
                        l1.n nVar2 = (l1.n) arrayList2.get(l1.y.c(i10, arrayList2));
                        l1.a aVar = nVar2.f1993a;
                        int iA = nVar2.a(i10);
                        CharSequence charSequence = aVar.f1928e;
                        if (iA < 0 || iA >= charSequence.length()) {
                            q1.a.a("offset(" + iA + ") is out of bounds [0," + charSequence.length() + ')');
                        }
                        m1.k kVar2 = aVar.f1927d;
                        Layout layout = kVar2.f2172e;
                        int lineForOffset = layout.getLineForOffset(iA);
                        float f4 = kVar2.f(lineForOffset);
                        float fD = kVar2.d(lineForOffset);
                        i5 = i7;
                        boolean z5 = layout.getParagraphDirection(lineForOffset) == 1;
                        boolean zIsRtlCharAt = layout.isRtlCharAt(iA);
                        if (!z5 || zIsRtlCharAt) {
                            if (z5 && zIsRtlCharAt) {
                                fG = kVar2.h(iA, false);
                                fG2 = kVar2.h(iA + 1, true);
                            } else if (zIsRtlCharAt) {
                                fG = kVar2.g(iA, false);
                                fG2 = kVar2.g(iA + 1, true);
                            } else {
                                fH = kVar2.h(iA, false);
                                fH2 = kVar2.h(iA + 1, true);
                            }
                            float f5 = fG;
                            fH = fG2;
                            fH2 = f5;
                        } else {
                            fH = kVar2.g(iA, false);
                            fH2 = kVar2.g(iA + 1, true);
                        }
                        RectF rectF2 = new RectF(fH, f4, fH2, fD);
                        accessibilityNodeInfo = accessibilityNodeInfo2;
                        i6 = i8;
                        long jFloatToRawIntBits = (Float.floatToRawIntBits(nVar2.f1998f) & 4294967295L) | (Float.floatToRawIntBits(0.0f) << 32);
                        int i11 = (int) (jFloatToRawIntBits >> 32);
                        int i12 = (int) (jFloatToRawIntBits & 4294967295L);
                        m0.c cVar = new m0.c(Float.intBitsToFloat(i11) + rectF2.left, Float.intBitsToFloat(i12) + rectF2.top, Float.intBitsToFloat(i11) + rectF2.right, Float.intBitsToFloat(i12) + rectF2.bottom);
                        b1.k1 k1VarD = mVar.d();
                        long jC0 = 0;
                        if (k1VarD != null) {
                            if (!k1VarD.s0().f1367q) {
                                k1VarD = null;
                            }
                            if (k1VarD != null) {
                                jC0 = k1VarD.C0(0L);
                            }
                        }
                        m0.c cVarC = cVar.c(jC0);
                        float f6 = cVarC.f2140d;
                        float f7 = cVarC.f2138b;
                        float f8 = cVarC.f2139c;
                        m0.c cVarG = mVar.g();
                        float f9 = cVarG.f2138b;
                        float f10 = cVarG.f2140d;
                        float f11 = cVarG.f2139c;
                        float f12 = cVarC.f2137a;
                        boolean z6 = f12 < f11;
                        float f13 = cVarG.f2137a;
                        m0.c cVar2 = ((z6 & ((f13 > f8 ? 1 : (f13 == f8 ? 0 : -1)) < 0)) & ((f7 > f10 ? 1 : (f7 == f10 ? 0 : -1)) < 0)) & ((f9 > f6 ? 1 : (f9 == f6 ? 0 : -1)) < 0) ? new m0.c(Math.max(f12, f13), Math.max(f7, f9), Math.min(f8, f11), Math.min(f6, f10)) : null;
                        if (cVar2 != null) {
                            float f14 = cVar2.f2137a;
                            float f15 = cVar2.f2138b;
                            long jFloatToRawIntBits2 = Float.floatToRawIntBits(f14);
                            w wVar = this.f685d;
                            long jR = wVar.r((Float.floatToRawIntBits(f15) & 4294967295L) | (jFloatToRawIntBits2 << 32));
                            long jR2 = wVar.r((Float.floatToRawIntBits(cVar2.f2140d) & 4294967295L) | (Float.floatToRawIntBits(cVar2.f2139c) << 32));
                            int i13 = (int) (jR >> 32);
                            int i14 = (int) (jR2 >> 32);
                            int i15 = (int) (jR & 4294967295L);
                            int i16 = (int) (jR2 & 4294967295L);
                            rectF = new RectF(Math.min(Float.intBitsToFloat(i13), Float.intBitsToFloat(i14)), Math.min(Float.intBitsToFloat(i15), Float.intBitsToFloat(i16)), Math.max(Float.intBitsToFloat(i13), Float.intBitsToFloat(i14)), Math.max(Float.intBitsToFloat(i15), Float.intBitsToFloat(i16)));
                        } else {
                            rectF = null;
                        }
                        arrayList.add(rectF);
                    }
                    i9++;
                    i8 = i6;
                    accessibilityNodeInfo2 = accessibilityNodeInfo;
                    i7 = i5;
                    z4 = false;
                }
                accessibilityNodeInfo2.getExtras().putParcelableArray(str, (Parcelable[]) arrayList.toArray(new RectF[0]));
                return;
            }
        }
        Log.e("AccessibilityDelegate", "Invalid arguments for accessibility character locations");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007e A[Catch: all -> 0x003a, TRY_LEAVE, TryCatch #1 {all -> 0x003a, blocks: (B:13:0x0030, B:24:0x0061, B:28:0x0076, B:30:0x007e, B:33:0x008b, B:35:0x0091, B:45:0x00c0, B:38:0x00a1, B:41:0x00b2, B:43:0x00ba, B:46:0x00c3, B:47:0x00c8, B:48:0x00c9, B:49:0x00ce, B:50:0x00cf, B:52:0x00d7, B:20:0x004b, B:23:0x0052), top: B:73:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:64:0x0133 -> B:66:0x0136). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(j3.c r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c1.d0.c(j3.c):java.lang.Object");
    }

    public final void d(long j4, boolean z4) {
        i1.u uVar;
        int i4;
        if (!p3.g.a(Looper.getMainLooper().getThread(), Thread.currentThread())) {
            return;
        }
        i.l lVarK = k();
        if (m0.b.a(j4, 9205357640488583168L) || (((9223372034707292159L & j4) + 36028792732385279L) & (-9223372034707292160L)) != 0) {
            return;
        }
        if (z4) {
            uVar = i1.r.f1723u;
        } else {
            if (z4) {
                throw new d3.d();
            }
            uVar = i1.r.f1722t;
        }
        Object[] objArr = lVarK.f1547c;
        long[] jArr = lVarK.f1545a;
        int length = jArr.length - 2;
        if (length < 0) {
            return;
        }
        int i5 = 0;
        while (true) {
            long j5 = jArr[i5];
            if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                int i6 = 8;
                int i7 = 8 - ((~(i5 - length)) >>> 31);
                int i8 = 0;
                while (i8 < i7) {
                    if ((255 & j5) < 128) {
                        i1.n nVar = (i1.n) objArr[(i5 << 3) + i8];
                        w1.h hVar = nVar.f1679b;
                        float f4 = hVar.f3635a;
                        float f5 = hVar.f3636b;
                        i4 = i6;
                        float f6 = hVar.f3637c;
                        float f7 = hVar.f3638d;
                        float fIntBitsToFloat = Float.intBitsToFloat((int) (j4 >> 32));
                        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (j4 & 4294967295L));
                        if ((fIntBitsToFloat2 < f7) && ((((fIntBitsToFloat > f4 ? 1 : (fIntBitsToFloat == f4 ? 0 : -1)) >= 0) & ((fIntBitsToFloat > f6 ? 1 : (fIntBitsToFloat == f6 ? 0 : -1)) < 0)) & ((fIntBitsToFloat2 > f5 ? 1 : (fIntBitsToFloat2 == f5 ? 0 : -1)) >= 0))) {
                            Object objG = nVar.f1678a.f1674d.f1665d.g(uVar);
                            if (objG == null) {
                                objG = null;
                            }
                            if (objG != null) {
                                throw new ClassCastException();
                            }
                        } else {
                            continue;
                        }
                    } else {
                        i4 = i6;
                    }
                    j5 >>= i4;
                    i8++;
                    i6 = i4;
                }
                if (i7 != i6) {
                    return;
                }
            }
            if (i5 == length) {
                return;
            } else {
                i5++;
            }
        }
    }

    public final void e() {
        Trace.beginSection("sendAccessibilitySemanticsStructureChangeEvents");
        try {
            if (m()) {
                p(this.f685d.getSemanticsOwner().a(), this.H);
            }
            Trace.endSection();
            Trace.beginSection("sendSemanticsPropertyChangeEvents");
            try {
                v(k());
                Trace.endSection();
                Trace.beginSection("updateSemanticsNodesCopyAndPanes");
                try {
                    C();
                } finally {
                }
            } finally {
            }
        } finally {
        }
    }

    public final AccessibilityEvent f(int i4, int i5) {
        i1.n nVar;
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i5);
        accessibilityEventObtain.setEnabled(true);
        accessibilityEventObtain.setClassName("android.view.View");
        w wVar = this.f685d;
        accessibilityEventObtain.setPackageName(wVar.getContext().getPackageName());
        accessibilityEventObtain.setSource(wVar, i4);
        if (m() && (nVar = (i1.n) k().b(i4)) != null) {
            i1.m mVar = nVar.f1678a;
            accessibilityEventObtain.setPassword(mVar.f1674d.f1665d.c(i1.r.G));
            Object objG = mVar.f1674d.f1665d.g(i1.r.f1716n);
            if (objG == null) {
                objG = null;
            }
            boolean zA = p3.g.a(objG, Boolean.TRUE);
            if (Build.VERSION.SDK_INT >= 34) {
                i2.b.f(accessibilityEventObtain, zA);
            }
        }
        return accessibilityEventObtain;
    }

    public final n0.t g(n0.y yVar, i1.m mVar) {
        b1.k1 k1VarD = mVar.d();
        return yVar.a(o1.b.z(k1VarD != null ? k1VarD.f3855f : 0L), mVar.f1673c.f427z, this.f685d.getDensity());
    }

    public final AccessibilityEvent h(int i4, Integer num, Integer num2, Integer num3, CharSequence charSequence) {
        AccessibilityEvent accessibilityEventF = f(i4, 8192);
        if (num != null) {
            accessibilityEventF.setFromIndex(num.intValue());
        }
        if (num2 != null) {
            accessibilityEventF.setToIndex(num2.intValue());
        }
        if (num3 != null) {
            accessibilityEventF.setItemCount(num3.intValue());
        }
        if (charSequence != null) {
            accessibilityEventF.getText().add(charSequence);
        }
        return accessibilityEventF;
    }

    public final int i(i1.m mVar) {
        i1.i iVar = mVar.f1674d;
        i1.i iVar2 = mVar.f1674d;
        i1.u uVar = i1.r.f1703a;
        if (!iVar.f1665d.c(i1.r.f1703a)) {
            i1.u uVar2 = i1.r.D;
            if (iVar2.f1665d.c(uVar2)) {
                return (int) (((l1.f0) iVar2.b(uVar2)).f1967a & 4294967295L);
            }
        }
        return this.f701t;
    }

    public final int j(i1.m mVar) {
        i1.i iVar = mVar.f1674d;
        i1.i iVar2 = mVar.f1674d;
        i1.u uVar = i1.r.f1703a;
        if (!iVar.f1665d.c(i1.r.f1703a)) {
            i1.u uVar2 = i1.r.D;
            if (iVar2.f1665d.c(uVar2)) {
                return (int) (((l1.f0) iVar2.b(uVar2)).f1967a >> 32);
            }
        }
        return this.f701t;
    }

    public final i.l k() {
        if (this.f705x) {
            this.f705x = false;
            w wVar = this.f685d;
            this.f707z = i1.p.b(wVar.getSemanticsOwner());
            if (m()) {
                i.v vVar = this.f707z;
                Resources resources = wVar.getContext().getResources();
                i.t tVar = this.B;
                tVar.a();
                i.t tVar2 = this.C;
                tVar2.a();
                i1.n nVar = (i1.n) vVar.b(-1);
                i1.m mVar = nVar != null ? nVar.f1678a : null;
                p3.g.b(mVar);
                ArrayList arrayListB = i1.w.b(mVar, new b1.a(3, vVar), new b1.a(4, resources), r3.a.E(mVar));
                int iS = e3.n.S(arrayListB);
                int i4 = 1;
                if (1 <= iS) {
                    while (true) {
                        int i5 = ((i1.m) arrayListB.get(i4 - 1)).f1677g;
                        int i6 = ((i1.m) arrayListB.get(i4)).f1677g;
                        tVar.f(i5, i6);
                        tVar2.f(i6, i5);
                        if (i4 == iS) {
                            break;
                        }
                        i4++;
                    }
                }
            }
        }
        return this.f707z;
    }

    public final boolean m() {
        return this.f688g.isEnabled() && !this.f692k.isEmpty();
    }

    public final void n(b1.k0 k0Var) {
        if (this.f703v.add(k0Var)) {
            this.f704w.l(d3.n.f1059a);
        }
    }

    public final int o(int i4) {
        if (i4 == this.f685d.getSemanticsOwner().a().f1677g) {
            return -1;
        }
        return i4;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0086  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void p(i1.m r20, c1.c2 r21) {
        /*
            r19 = this;
            r0 = r19
            r1 = r20
            r2 = r21
            int[] r3 = i.n.f1553a
            i.w r3 = new i.w
            r3.<init>()
            r4 = 4
            java.util.List r5 = i1.m.j(r4, r1)
            b1.k0 r6 = r1.f1673c
            int r7 = r5.size()
            r8 = 0
            r9 = r8
        L1a:
            if (r9 >= r7) goto L40
            java.lang.Object r10 = r5.get(r9)
            i1.m r10 = (i1.m) r10
            i.l r11 = r0.k()
            int r10 = r10.f1677g
            boolean r11 = r11.a(r10)
            if (r11 == 0) goto L3d
            i.w r11 = r2.f677b
            boolean r11 = r11.b(r10)
            if (r11 != 0) goto L3a
            r0.n(r6)
            return
        L3a:
            r3.a(r10)
        L3d:
            int r9 = r9 + 1
            goto L1a
        L40:
            i.w r2 = r2.f677b
            int[] r5 = r2.f1591b
            long[] r2 = r2.f1590a
            int r7 = r2.length
            int r7 = r7 + (-2)
            if (r7 < 0) goto L8b
            r9 = r8
        L4c:
            r10 = r2[r9]
            long r12 = ~r10
            r14 = 7
            long r12 = r12 << r14
            long r12 = r12 & r10
            r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r12 = r12 & r14
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 == 0) goto L86
            int r12 = r9 - r7
            int r12 = ~r12
            int r12 = r12 >>> 31
            r13 = 8
            int r12 = 8 - r12
            r14 = r8
        L66:
            if (r14 >= r12) goto L84
            r15 = 255(0xff, double:1.26E-321)
            long r15 = r15 & r10
            r17 = 128(0x80, double:6.3E-322)
            int r15 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
            if (r15 >= 0) goto L80
            int r15 = r9 << 3
            int r15 = r15 + r14
            r15 = r5[r15]
            boolean r15 = r3.b(r15)
            if (r15 != 0) goto L80
            r0.n(r6)
            return
        L80:
            long r10 = r10 >> r13
            int r14 = r14 + 1
            goto L66
        L84:
            if (r12 != r13) goto L8b
        L86:
            if (r9 == r7) goto L8b
            int r9 = r9 + 1
            goto L4c
        L8b:
            java.util.List r1 = i1.m.j(r4, r1)
            int r2 = r1.size()
        L93:
            if (r8 >= r2) goto Lb9
            java.lang.Object r3 = r1.get(r8)
            i1.m r3 = (i1.m) r3
            i.v r4 = r0.G
            int r5 = r3.f1677g
            java.lang.Object r4 = r4.b(r5)
            c1.c2 r4 = (c1.c2) r4
            if (r4 == 0) goto Lb6
            i.l r5 = r0.k()
            int r6 = r3.f1677g
            boolean r5 = r5.a(r6)
            if (r5 == 0) goto Lb6
            r0.p(r3, r4)
        Lb6:
            int r8 = r8 + 1
            goto L93
        Lb9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: c1.d0.p(i1.m, c1.c2):void");
    }

    public final boolean q(AccessibilityEvent accessibilityEvent) {
        if (!m()) {
            return false;
        }
        if (accessibilityEvent.getEventType() != 2048) {
            accessibilityEvent.getEventType();
        }
        return ((Boolean) this.f687f.h(accessibilityEvent)).booleanValue();
    }

    public final boolean r(int i4, int i5, Integer num, List list) {
        if (i4 == Integer.MIN_VALUE || !m()) {
            return false;
        }
        AccessibilityEvent accessibilityEventF = f(i4, i5);
        if (num != null) {
            accessibilityEventF.setContentChangeTypes(num.intValue());
        }
        if (list != null) {
            accessibilityEventF.setContentDescription(y1.a.a(list, ",", null, 62));
        }
        return q(accessibilityEventF);
    }

    public final void t(int i4, int i5, String str) {
        AccessibilityEvent accessibilityEventF = f(o(i4), 32);
        accessibilityEventF.setContentChangeTypes(i5);
        if (str != null) {
            accessibilityEventF.getText().add(str);
        }
        q(accessibilityEventF);
    }

    public final void u(int i4) {
        a0 a0Var = this.f706y;
        if (a0Var != null) {
            i1.m mVar = a0Var.f646a;
            if (i4 != mVar.f1677g) {
                return;
            }
            if (SystemClock.uptimeMillis() - a0Var.f651f <= 1000) {
                AccessibilityEvent accessibilityEventF = f(o(mVar.f1677g), 131072);
                accessibilityEventF.setFromIndex(a0Var.f649d);
                accessibilityEventF.setToIndex(a0Var.f650e);
                accessibilityEventF.setAction(a0Var.f647b);
                accessibilityEventF.setMovementGranularity(a0Var.f648c);
                accessibilityEventF.getText().add(l(mVar));
                q(accessibilityEventF);
            }
        }
        this.f706y = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:191:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0470  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0475  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x05a1  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0135  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void v(i.l r58) {
        /*
            Method dump skipped, instructions count: 1514
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c1.d0.v(i.l):void");
    }

    public final void w(b1.k0 k0Var, i.w wVar) {
        i1.i iVarT;
        if (k0Var.F() && !this.f685d.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().containsKey(k0Var)) {
            b1.k0 k0Var2 = null;
            if (!k0Var.F.d(8)) {
                k0Var = k0Var.r();
                while (true) {
                    if (k0Var == null) {
                        k0Var = null;
                        break;
                    } else if (k0Var.F.d(8)) {
                        break;
                    } else {
                        k0Var = k0Var.r();
                    }
                }
            }
            if (k0Var == null || (iVarT = k0Var.t()) == null) {
                return;
            }
            if (!iVarT.f1667f) {
                b1.k0 k0VarR = k0Var.r();
                while (true) {
                    if (k0VarR != null) {
                        i1.i iVarT2 = k0VarR.t();
                        if (iVarT2 != null && iVarT2.f1667f) {
                            k0Var2 = k0VarR;
                            break;
                        }
                        k0VarR = k0VarR.r();
                    } else {
                        break;
                    }
                }
                if (k0Var2 != null) {
                    k0Var = k0Var2;
                }
            }
            int i4 = k0Var.f406e;
            if (wVar.a(i4)) {
                s(this, o(i4), 2048, 1, 8);
            }
        }
    }

    public final boolean x(i1.m mVar, int i4, int i5, boolean z4) {
        String strL;
        i1.i iVar = mVar.f1674d;
        int i6 = mVar.f1677g;
        i1.u uVar = i1.h.f1646h;
        if (iVar.f1665d.c(uVar) && k0.a(mVar)) {
            o3.f fVar = (o3.f) ((i1.a) mVar.f1674d.b(uVar)).f1631b;
            if (fVar != null) {
                return ((Boolean) fVar.f(Integer.valueOf(i4), Integer.valueOf(i5), Boolean.valueOf(z4))).booleanValue();
            }
        } else if ((i4 != i5 || i5 != this.f701t) && (strL = l(mVar)) != null) {
            if (i4 < 0 || i4 != i5 || i5 > strL.length()) {
                i4 = -1;
            }
            this.f701t = i4;
            boolean z5 = strL.length() > 0;
            q(h(o(i6), z5 ? Integer.valueOf(this.f701t) : null, z5 ? Integer.valueOf(this.f701t) : null, z5 ? Integer.valueOf(strL.length()) : null, strL));
            u(i6);
            return true;
        }
        return false;
    }
}
