package o1;

import android.text.Layout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class e1 {

    /* renamed from: a, reason: collision with root package name */
    private final CharSequence f3859a;

    /* renamed from: b, reason: collision with root package name */
    private final int f3860b;

    /* renamed from: c, reason: collision with root package name */
    private final int f3861c;

    /* renamed from: d, reason: collision with root package name */
    private final TextPaint f3862d;

    /* renamed from: e, reason: collision with root package name */
    private final int f3863e;

    /* renamed from: f, reason: collision with root package name */
    private final TextDirectionHeuristic f3864f;

    /* renamed from: g, reason: collision with root package name */
    private final Layout.Alignment f3865g;

    /* renamed from: h, reason: collision with root package name */
    private final int f3866h;

    /* renamed from: i, reason: collision with root package name */
    private final TextUtils.TruncateAt f3867i;

    /* renamed from: j, reason: collision with root package name */
    private final int f3868j;

    /* renamed from: k, reason: collision with root package name */
    private final float f3869k;

    /* renamed from: l, reason: collision with root package name */
    private final float f3870l;

    /* renamed from: m, reason: collision with root package name */
    private final int f3871m;

    /* renamed from: n, reason: collision with root package name */
    private final boolean f3872n;

    /* renamed from: o, reason: collision with root package name */
    private final boolean f3873o;

    /* renamed from: p, reason: collision with root package name */
    private final int f3874p;

    /* renamed from: q, reason: collision with root package name */
    private final int f3875q;

    /* renamed from: r, reason: collision with root package name */
    private final int f3876r;

    /* renamed from: s, reason: collision with root package name */
    private final int f3877s;

    /* renamed from: t, reason: collision with root package name */
    private final int[] f3878t;

    /* renamed from: u, reason: collision with root package name */
    private final int[] f3879u;

    public e1(CharSequence charSequence, int i5, int i6, TextPaint textPaint, int i7, TextDirectionHeuristic textDirectionHeuristic, Layout.Alignment alignment, int i8, TextUtils.TruncateAt truncateAt, int i9, float f5, float f6, int i10, boolean z4, boolean z5, int i11, int i12, int i13, int i14, int[] iArr, int[] iArr2) {
        this.f3859a = charSequence;
        this.f3860b = i5;
        this.f3861c = i6;
        this.f3862d = textPaint;
        this.f3863e = i7;
        this.f3864f = textDirectionHeuristic;
        this.f3865g = alignment;
        this.f3866h = i8;
        this.f3867i = truncateAt;
        this.f3868j = i9;
        this.f3869k = f5;
        this.f3870l = f6;
        this.f3871m = i10;
        this.f3872n = z4;
        this.f3873o = z5;
        this.f3874p = i11;
        this.f3875q = i12;
        this.f3876r = i13;
        this.f3877s = i14;
        this.f3878t = iArr;
        this.f3879u = iArr2;
        if (!(i5 >= 0 && i5 <= i6)) {
            s1.a.a("invalid start value");
        }
        if (!(i6 >= 0 && i6 <= charSequence.length())) {
            s1.a.a("invalid end value");
        }
        if (!(i8 >= 0)) {
            s1.a.a("invalid maxLines value");
        }
        if (!(i7 >= 0)) {
            s1.a.a("invalid width value");
        }
        if (!(i9 >= 0)) {
            s1.a.a("invalid ellipsizedWidth value");
        }
        if (f5 >= 0.0f) {
            return;
        }
        s1.a.a("invalid lineSpacingMultiplier value");
    }

    public final Layout.Alignment a() {
        return this.f3865g;
    }

    public final int b() {
        return this.f3874p;
    }

    public final TextUtils.TruncateAt c() {
        return this.f3867i;
    }

    public final int d() {
        return this.f3868j;
    }

    public final int e() {
        return this.f3861c;
    }

    public final int f() {
        return this.f3877s;
    }

    public final boolean g() {
        return this.f3872n;
    }

    public final int h() {
        return this.f3871m;
    }

    public final int[] i() {
        return this.f3878t;
    }

    public final int j() {
        return this.f3875q;
    }

    public final int k() {
        return this.f3876r;
    }

    public final float l() {
        return this.f3870l;
    }

    public final float m() {
        return this.f3869k;
    }

    public final int n() {
        return this.f3866h;
    }

    public final TextPaint o() {
        return this.f3862d;
    }

    public final int[] p() {
        return this.f3879u;
    }

    public final int q() {
        return this.f3860b;
    }

    public final CharSequence r() {
        return this.f3859a;
    }

    public final TextDirectionHeuristic s() {
        return this.f3864f;
    }

    public final boolean t() {
        return this.f3873o;
    }

    public final int u() {
        return this.f3863e;
    }
}
