package o1;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Trace;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class h1 {

    /* renamed from: a, reason: collision with root package name */
    private final TextPaint f3895a;

    /* renamed from: b, reason: collision with root package name */
    private final TextUtils.TruncateAt f3896b;

    /* renamed from: c, reason: collision with root package name */
    private final boolean f3897c;

    /* renamed from: d, reason: collision with root package name */
    private final boolean f3898d;

    /* renamed from: e, reason: collision with root package name */
    private final i0 f3899e;

    /* renamed from: f, reason: collision with root package name */
    private final boolean f3900f;

    /* renamed from: g, reason: collision with root package name */
    private final Layout f3901g;

    /* renamed from: h, reason: collision with root package name */
    private final int f3902h;

    /* renamed from: i, reason: collision with root package name */
    private final int f3903i;

    /* renamed from: j, reason: collision with root package name */
    private final int f3904j;

    /* renamed from: k, reason: collision with root package name */
    private final float f3905k;

    /* renamed from: l, reason: collision with root package name */
    private final float f3906l;

    /* renamed from: m, reason: collision with root package name */
    private final boolean f3907m;

    /* renamed from: n, reason: collision with root package name */
    private final Paint.FontMetricsInt f3908n;

    /* renamed from: o, reason: collision with root package name */
    private final int f3909o;

    /* renamed from: p, reason: collision with root package name */
    private final p1.h[] f3910p;

    /* renamed from: q, reason: collision with root package name */
    private final Rect f3911q;

    /* renamed from: r, reason: collision with root package name */
    private g0 f3912r;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v3, types: [int] */
    /* JADX WARN: Type inference failed for: r14v5 */
    public h1(CharSequence charSequence, float f5, TextPaint textPaint, int i5, TextUtils.TruncateAt truncateAt, int i6, float f6, float f7, boolean z4, boolean z5, int i7, int i8, int i9, int i10, int i11, int i12, int[] iArr, int[] iArr2, i0 i0Var) {
        boolean z6;
        int i13;
        boolean z7;
        TextDirectionHeuristic textDirectionHeuristic;
        TextPaint textPaint2;
        Layout layoutA;
        this.f3895a = textPaint;
        this.f3896b = truncateAt;
        this.f3897c = z4;
        this.f3898d = z5;
        this.f3899e = i0Var;
        this.f3911q = new Rect();
        int length = charSequence.length();
        TextDirectionHeuristic textDirectionHeuristicK = i1.k(i6);
        Layout.Alignment alignmentA = f1.f3881a.a(i5);
        boolean z8 = (charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(-1, length, p1.a.class) < length;
        Trace.beginSection("TextLayout:initLayout");
        try {
            BoringLayout.Metrics metricsE = i0Var.e();
            double d5 = f5;
            int iCeil = (int) Math.ceil(d5);
            if (metricsE == null || i0Var.i() > f5 || z8) {
                z6 = true;
                this.f3907m = false;
                i13 = i7;
                z7 = false;
                textDirectionHeuristic = textDirectionHeuristicK;
                textPaint2 = textPaint;
                layoutA = c1.f3847a.a(charSequence, textPaint2, iCeil, 0, charSequence.length(), textDirectionHeuristic, alignmentA, i13, truncateAt, (int) Math.ceil(d5), f6, f7, i12, z4, z5, i8, i9, i10, i11, iArr, iArr2);
            } else {
                z6 = true;
                this.f3907m = true;
                layoutA = e.f3854a.a(charSequence, textPaint, iCeil, metricsE, alignmentA, z4, z5, truncateAt, iCeil);
                textPaint2 = textPaint;
                i13 = i7;
                textDirectionHeuristic = textDirectionHeuristicK;
                z7 = false;
            }
            this.f3901g = layoutA;
            Trace.endSection();
            int iMin = Math.min(layoutA.getLineCount(), i13);
            this.f3902h = iMin;
            int i14 = iMin - 1;
            this.f3900f = (iMin >= i13 && (layoutA.getEllipsisCount(i14) > 0 || layoutA.getLineEnd(i14) != charSequence.length())) ? z6 : z7;
            long jL = i1.l(this);
            p1.h[] hVarArrJ = i1.j(this);
            this.f3910p = hVarArrJ;
            long jI = hVarArrJ != null ? i1.i(hVarArrJ) : i1.f3922b;
            this.f3903i = Math.max(j1.c(jL), j1.c(jI));
            this.f3904j = Math.max(j1.b(jL), j1.b(jI));
            Paint.FontMetricsInt fontMetricsIntH = i1.h(this, textPaint2, textDirectionHeuristic, hVarArrJ);
            this.f3909o = fontMetricsIntH != null ? fontMetricsIntH.bottom - ((int) r(i14)) : z7;
            this.f3908n = fontMetricsIntH;
            this.f3905k = p1.d.b(layoutA, i14, null, 2, null);
            this.f3906l = p1.d.d(layoutA, i14, null, 2, null);
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public static /* synthetic */ float B(h1 h1Var, int i5, boolean z4, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            z4 = false;
        }
        return h1Var.A(i5, z4);
    }

    private final float f(int i5) {
        if (i5 == this.f3902h - 1) {
            return this.f3905k + this.f3906l;
        }
        return 0.0f;
    }

    private final g0 i() {
        g0 g0Var = this.f3912r;
        if (g0Var != null) {
            v3.n.b(g0Var);
            return g0Var;
        }
        g0 g0Var2 = new g0(this.f3901g);
        this.f3912r = g0Var2;
        return g0Var2;
    }

    public static /* synthetic */ float z(h1 h1Var, int i5, boolean z4, int i6, Object obj) {
        if ((i6 & 2) != 0) {
            z4 = false;
        }
        return h1Var.y(i5, z4);
    }

    public final float A(int i5, boolean z4) {
        return i().c(i5, false, z4) + f(p(i5));
    }

    public final CharSequence C() {
        return this.f3901g.getText();
    }

    public final boolean D() {
        if (this.f3907m) {
            e eVar = e.f3854a;
            Layout layout = this.f3901g;
            v3.n.c(layout, "null cannot be cast to non-null type android.text.BoringLayout");
            return eVar.b((BoringLayout) layout);
        }
        c1 c1Var = c1.f3847a;
        Layout layout2 = this.f3901g;
        v3.n.c(layout2, "null cannot be cast to non-null type android.text.StaticLayout");
        return c1Var.c((StaticLayout) layout2, this.f3898d);
    }

    public final boolean E(int i5) {
        return this.f3901g.isRtlCharAt(i5);
    }

    public final void F(Canvas canvas) {
        if (canvas.getClipBounds(this.f3911q)) {
            int i5 = this.f3903i;
            if (i5 != 0) {
                canvas.translate(0.0f, i5);
            }
            g1 g1Var = i1.f3921a;
            g1Var.a(canvas);
            this.f3901g.draw(g1Var);
            int i6 = this.f3903i;
            if (i6 != 0) {
                canvas.translate(0.0f, (-1) * i6);
            }
        }
    }

    public final void a(int i5, int i6, float[] fArr, int i7) {
        float fD;
        float fE;
        int length = C().length();
        if (!(i5 >= 0)) {
            s1.a.a("startOffset must be > 0");
        }
        if (!(i5 < length)) {
            s1.a.a("startOffset must be less than text length");
        }
        if (!(i6 > i5)) {
            s1.a.a("endOffset must be greater than startOffset");
        }
        if (!(i6 <= length)) {
            s1.a.a("endOffset must be smaller or equal to text length");
        }
        if (!(fArr.length - i7 >= (i6 - i5) * 4)) {
            s1.a.a("array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 4");
        }
        int iP = p(i5);
        int iP2 = p(i6 - 1);
        d0 d0Var = new d0(this);
        if (iP > iP2) {
            return;
        }
        int i8 = iP;
        int i9 = i7;
        while (true) {
            int iU = u(i8);
            int iO = o(i8);
            int iMin = Math.min(i6, iO);
            float fV = v(i8);
            float fK = k(i8);
            boolean z4 = x(i8) == 1;
            for (int iMax = Math.max(i5, iU); iMax < iMin; iMax++) {
                boolean zE = E(iMax);
                if (z4 && !zE) {
                    fD = d0Var.b(iMax);
                    fE = d0Var.c(iMax + 1);
                } else if (z4 && zE) {
                    fE = d0Var.d(iMax);
                    fD = d0Var.e(iMax + 1);
                } else if (z4 || !zE) {
                    fD = d0Var.d(iMax);
                    fE = d0Var.e(iMax + 1);
                } else {
                    fE = d0Var.b(iMax);
                    fD = d0Var.c(iMax + 1);
                }
                fArr[i9] = fD;
                fArr[i9 + 1] = fV;
                fArr[i9 + 2] = fE;
                fArr[i9 + 3] = fK;
                i9 += 4;
            }
            if (i8 == iP2) {
                return;
            } else {
                i8++;
            }
        }
    }

    public final RectF b(int i5) {
        float fA;
        float fA2;
        float fY;
        float fY2;
        int iP = p(i5);
        float fV = v(iP);
        float fK = k(iP);
        boolean z4 = x(iP) == 1;
        boolean zIsRtlCharAt = this.f3901g.isRtlCharAt(i5);
        if (!z4 || zIsRtlCharAt) {
            if (z4 && zIsRtlCharAt) {
                fY = A(i5, false);
                fY2 = A(i5 + 1, true);
            } else if (zIsRtlCharAt) {
                fY = y(i5, false);
                fY2 = y(i5 + 1, true);
            } else {
                fA = A(i5, false);
                fA2 = A(i5 + 1, true);
            }
            float f5 = fY;
            fA = fY2;
            fA2 = f5;
        } else {
            fA = y(i5, false);
            fA2 = y(i5 + 1, true);
        }
        return new RectF(fA, fV, fA2, fK);
    }

    public final boolean c() {
        return this.f3900f;
    }

    public final boolean d() {
        return this.f3898d;
    }

    public final int e() {
        return (this.f3900f ? this.f3901g.getLineBottom(this.f3902h - 1) : this.f3901g.getHeight()) + this.f3903i + this.f3904j + this.f3909o;
    }

    public final boolean g() {
        return this.f3897c;
    }

    public final Layout h() {
        return this.f3901g;
    }

    public final float j(int i5) {
        return this.f3903i + ((i5 != this.f3902h + (-1) || this.f3908n == null) ? this.f3901g.getLineBaseline(i5) : v(i5) - this.f3908n.ascent);
    }

    public final float k(int i5) {
        if (i5 != this.f3902h - 1 || this.f3908n == null) {
            return this.f3903i + this.f3901g.getLineBottom(i5) + (i5 == this.f3902h + (-1) ? this.f3904j : 0);
        }
        return this.f3901g.getLineBottom(i5 - 1) + this.f3908n.bottom;
    }

    public final int l() {
        return this.f3902h;
    }

    public final int m(int i5) {
        return this.f3901g.getEllipsisCount(i5);
    }

    public final int n(int i5) {
        return this.f3901g.getEllipsisStart(i5);
    }

    public final int o(int i5) {
        return (i1.m(this.f3901g, i5) && this.f3896b == TextUtils.TruncateAt.END) ? this.f3901g.getText().length() : this.f3901g.getLineEnd(i5);
    }

    public final int p(int i5) {
        return this.f3901g.getLineForOffset(i5);
    }

    public final int q(int i5) {
        return this.f3901g.getLineForVertical(i5 - this.f3903i);
    }

    public final float r(int i5) {
        return k(i5) - v(i5);
    }

    public final float s(int i5) {
        return this.f3901g.getLineLeft(i5) + (i5 == this.f3902h + (-1) ? this.f3905k : 0.0f);
    }

    public final float t(int i5) {
        return this.f3901g.getLineRight(i5) + (i5 == this.f3902h + (-1) ? this.f3906l : 0.0f);
    }

    public final int u(int i5) {
        return this.f3901g.getLineStart(i5);
    }

    public final float v(int i5) {
        return this.f3901g.getLineTop(i5) + (i5 == 0 ? 0 : this.f3903i);
    }

    public final int w(int i5) {
        return (i1.m(this.f3901g, i5) && this.f3896b == TextUtils.TruncateAt.END) ? this.f3901g.getLineStart(i5) + this.f3901g.getEllipsisStart(i5) : i().d(i5);
    }

    public final int x(int i5) {
        return this.f3901g.getParagraphDirection(i5);
    }

    public final float y(int i5, boolean z4) {
        return i().c(i5, true, z4) + f(p(i5));
    }

    public /* synthetic */ h1(CharSequence charSequence, float f5, TextPaint textPaint, int i5, TextUtils.TruncateAt truncateAt, int i6, float f6, float f7, boolean z4, boolean z5, int i7, int i8, int i9, int i10, int i11, int i12, int[] iArr, int[] iArr2, i0 i0Var, int i13, v3.h hVar) {
        CharSequence charSequence2;
        TextPaint textPaint2;
        i0 i0Var2;
        int i14 = (i13 & 8) != 0 ? 0 : i5;
        TextUtils.TruncateAt truncateAt2 = (i13 & 16) != 0 ? null : truncateAt;
        int i15 = (i13 & 32) != 0 ? 2 : i6;
        float f8 = (i13 & 64) != 0 ? 1.0f : f6;
        float f9 = (i13 & 128) != 0 ? 0.0f : f7;
        boolean z6 = (i13 & 256) != 0 ? false : z4;
        boolean z7 = (i13 & 512) != 0 ? true : z5;
        int i16 = (i13 & 1024) != 0 ? Integer.MAX_VALUE : i7;
        int i17 = (i13 & 2048) != 0 ? 0 : i8;
        int i18 = (i13 & 4096) != 0 ? 0 : i9;
        int i19 = (i13 & 8192) != 0 ? 0 : i10;
        int i20 = (i13 & 16384) != 0 ? 0 : i11;
        int i21 = (32768 & i13) != 0 ? 0 : i12;
        int[] iArr3 = (65536 & i13) != 0 ? null : iArr;
        int[] iArr4 = (131072 & i13) != 0 ? null : iArr2;
        if ((i13 & 262144) != 0) {
            charSequence2 = charSequence;
            textPaint2 = textPaint;
            i0Var2 = new i0(charSequence2, textPaint2, i15);
        } else {
            charSequence2 = charSequence;
            textPaint2 = textPaint;
            i0Var2 = i0Var;
        }
        this(charSequence2, f5, textPaint2, i14, truncateAt2, i15, f8, f9, z6, z7, i16, i17, i18, i19, i20, i21, iArr3, iArr4, i0Var2);
    }
}
