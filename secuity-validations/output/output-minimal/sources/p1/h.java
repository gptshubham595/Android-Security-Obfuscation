package p1;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
public final class h implements LineHeightSpan {

    /* renamed from: m, reason: collision with root package name */
    private final float f4102m;

    /* renamed from: n, reason: collision with root package name */
    private final int f4103n;

    /* renamed from: o, reason: collision with root package name */
    private final int f4104o;

    /* renamed from: p, reason: collision with root package name */
    private final boolean f4105p;

    /* renamed from: q, reason: collision with root package name */
    private final boolean f4106q;

    /* renamed from: r, reason: collision with root package name */
    private final float f4107r;

    /* renamed from: s, reason: collision with root package name */
    private final boolean f4108s;

    /* renamed from: t, reason: collision with root package name */
    private int f4109t = Integer.MIN_VALUE;

    /* renamed from: u, reason: collision with root package name */
    private int f4110u = Integer.MIN_VALUE;

    /* renamed from: v, reason: collision with root package name */
    private int f4111v = Integer.MIN_VALUE;

    /* renamed from: w, reason: collision with root package name */
    private int f4112w = Integer.MIN_VALUE;

    /* renamed from: x, reason: collision with root package name */
    private int f4113x;

    /* renamed from: y, reason: collision with root package name */
    private int f4114y;

    public h(float f5, int i5, int i6, boolean z4, boolean z5, float f6, boolean z6) {
        this.f4102m = f5;
        this.f4103n = i5;
        this.f4104o = i6;
        this.f4105p = z4;
        this.f4106q = z5;
        this.f4107r = f6;
        this.f4108s = z6;
        if ((0.0f <= f6 && f6 <= 1.0f) || f6 == -1.0f) {
            return;
        }
        s1.a.c("topRatio should be in [0..1] range or -1");
    }

    private final void a(Paint.FontMetricsInt fontMetricsInt) {
        int iCeil = (int) Math.ceil(this.f4102m);
        int iA = iCeil - i.a(fontMetricsInt);
        if (this.f4108s && iA <= 0) {
            int i5 = fontMetricsInt.ascent;
            this.f4110u = i5;
            int i6 = fontMetricsInt.descent;
            this.f4111v = i6;
            this.f4109t = i5;
            this.f4112w = i6;
            this.f4113x = 0;
            this.f4114y = 0;
            return;
        }
        float fAbs = this.f4107r;
        if (fAbs == -1.0f) {
            fAbs = Math.abs(fontMetricsInt.ascent) / i.a(fontMetricsInt);
        }
        int iCeil2 = (int) (iA <= 0 ? Math.ceil(iA * fAbs) : Math.ceil(iA * (1.0f - fAbs)));
        int i7 = fontMetricsInt.descent;
        int i8 = iCeil2 + i7;
        this.f4111v = i8;
        int i9 = i8 - iCeil;
        this.f4110u = i9;
        if (this.f4105p) {
            i9 = fontMetricsInt.ascent;
        }
        this.f4109t = i9;
        if (this.f4106q) {
            i8 = i7;
        }
        this.f4112w = i8;
        this.f4113x = fontMetricsInt.ascent - i9;
        this.f4114y = i8 - i7;
    }

    public final h b(int i5, int i6, boolean z4) {
        return new h(this.f4102m, i5, i6, z4, this.f4106q, this.f4107r, this.f4108s);
    }

    public final int c() {
        return this.f4113x;
    }

    @Override // android.text.style.LineHeightSpan
    public void chooseHeight(CharSequence charSequence, int i5, int i6, int i7, int i8, Paint.FontMetricsInt fontMetricsInt) {
        if (i.a(fontMetricsInt) <= 0) {
            return;
        }
        boolean z4 = i5 == this.f4103n;
        boolean z5 = i6 == this.f4104o;
        if (z4 && z5 && this.f4105p && this.f4106q) {
            return;
        }
        if (this.f4109t == Integer.MIN_VALUE) {
            a(fontMetricsInt);
        }
        fontMetricsInt.ascent = z4 ? this.f4109t : this.f4110u;
        fontMetricsInt.descent = z5 ? this.f4112w : this.f4111v;
    }

    public final int d() {
        return this.f4114y;
    }

    public final boolean e() {
        return this.f4106q;
    }
}
