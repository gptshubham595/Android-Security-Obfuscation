package q0;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import android.view.ViewParent;
import n0.v;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class i implements d {

    /* renamed from: w, reason: collision with root package name */
    public static final h f2610w = new h();

    /* renamed from: b, reason: collision with root package name */
    public final r0.a f2611b;

    /* renamed from: c, reason: collision with root package name */
    public final n0.k f2612c;

    /* renamed from: d, reason: collision with root package name */
    public final l f2613d;

    /* renamed from: e, reason: collision with root package name */
    public final Resources f2614e;

    /* renamed from: f, reason: collision with root package name */
    public final Rect f2615f;

    /* renamed from: g, reason: collision with root package name */
    public Paint f2616g;

    /* renamed from: h, reason: collision with root package name */
    public int f2617h;

    /* renamed from: i, reason: collision with root package name */
    public int f2618i;

    /* renamed from: j, reason: collision with root package name */
    public long f2619j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f2620k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f2621l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f2622m;

    /* renamed from: n, reason: collision with root package name */
    public int f2623n;

    /* renamed from: o, reason: collision with root package name */
    public int f2624o;

    /* renamed from: p, reason: collision with root package name */
    public float f2625p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f2626q;

    /* renamed from: r, reason: collision with root package name */
    public float f2627r;

    /* renamed from: s, reason: collision with root package name */
    public float f2628s;

    /* renamed from: t, reason: collision with root package name */
    public float f2629t;

    /* renamed from: u, reason: collision with root package name */
    public long f2630u;

    /* renamed from: v, reason: collision with root package name */
    public long f2631v;

    public i(r0.a aVar) {
        n0.k kVar = new n0.k();
        p0.b bVar = new p0.b();
        this.f2611b = aVar;
        this.f2612c = kVar;
        l lVar = new l(aVar, kVar, bVar);
        this.f2613d = lVar;
        this.f2614e = aVar.getResources();
        this.f2615f = new Rect();
        aVar.addView(lVar);
        lVar.setClipBounds(null);
        this.f2619j = 0L;
        View.generateViewId();
        this.f2623n = 3;
        this.f2624o = 0;
        this.f2625p = 1.0f;
        this.f2627r = 1.0f;
        this.f2628s = 1.0f;
        long j4 = n0.l.f2266b;
        this.f2630u = j4;
        this.f2631v = j4;
    }

    @Override // q0.d
    public final void A(float f4) {
        this.f2627r = f4;
        this.f2613d.setScaleX(f4);
    }

    @Override // q0.d
    public final void B(int i4) {
        this.f2623n = i4;
        Paint paint = this.f2616g;
        if (paint == null) {
            paint = new Paint();
            this.f2616g = paint;
        }
        paint.setXfermode(new PorterDuffXfermode(v.p(i4)));
        O();
    }

    @Override // q0.d
    public final float C() {
        return this.f2613d.getCameraDistance() / this.f2614e.getDisplayMetrics().densityDpi;
    }

    @Override // q0.d
    public final float D() {
        return 0.0f;
    }

    @Override // q0.d
    public final int E() {
        return this.f2623n;
    }

    @Override // q0.d
    public final void F(long j4) {
        long j5 = 9223372034707292159L & j4;
        l lVar = this.f2613d;
        if (j5 != 9205357640488583168L) {
            this.f2626q = false;
            lVar.setPivotX(Float.intBitsToFloat((int) (j4 >> 32)));
            lVar.setPivotY(Float.intBitsToFloat((int) (j4 & 4294967295L)));
        } else {
            if (Build.VERSION.SDK_INT >= 28) {
                lVar.resetPivot();
                return;
            }
            this.f2626q = true;
            lVar.setPivotX(((int) (this.f2619j >> 32)) / 2.0f);
            lVar.setPivotY(((int) (this.f2619j & 4294967295L)) / 2.0f);
        }
    }

    @Override // q0.d
    public final long G() {
        return this.f2630u;
    }

    @Override // q0.d
    public final void H() {
        this.f2611b.removeViewInLayout(this.f2613d);
    }

    @Override // q0.d
    public final float I() {
        return 0.0f;
    }

    @Override // q0.d
    public final void J() {
        this.f2613d.setTranslationX(0.0f);
    }

    @Override // q0.d
    public final void K(boolean z4) {
        boolean z5 = false;
        this.f2622m = z4 && !this.f2621l;
        this.f2620k = true;
        if (z4 && this.f2621l) {
            z5 = true;
        }
        this.f2613d.setClipToOutline(z5);
    }

    @Override // q0.d
    public final int L() {
        return this.f2624o;
    }

    @Override // q0.d
    public final float M() {
        return 0.0f;
    }

    public final void N(int i4) {
        l lVar = this.f2613d;
        boolean z4 = true;
        if (i4 == 1) {
            lVar.setLayerType(2, this.f2616g);
        } else if (i4 == 2) {
            lVar.setLayerType(0, this.f2616g);
            z4 = false;
        } else {
            lVar.setLayerType(0, this.f2616g);
        }
        lVar.setCanUseCompositingLayer$ui_graphics_release(z4);
    }

    public final void O() {
        int i4 = this.f2624o;
        if (i4 != 1 && this.f2623n == 3) {
            N(i4);
        } else {
            N(1);
        }
    }

    @Override // q0.d
    public final float a() {
        return this.f2625p;
    }

    @Override // q0.d
    public final void b() {
        this.f2613d.setRotationX(0.0f);
    }

    @Override // q0.d
    public final v c() {
        return null;
    }

    @Override // q0.d
    public final void d(int i4) {
        this.f2624o = i4;
        O();
    }

    @Override // q0.d
    public final void e() {
        this.f2613d.setRotation(0.0f);
    }

    @Override // q0.d
    public final void f(long j4) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f2631v = j4;
            this.f2613d.setOutlineSpotShadowColor(v.n(j4));
        }
    }

    @Override // q0.d
    public final void g(float f4) {
        this.f2625p = f4;
        this.f2613d.setAlpha(f4);
    }

    @Override // q0.d
    public final float h() {
        return this.f2627r;
    }

    @Override // q0.d
    public final void i(float f4) {
        this.f2628s = f4;
        this.f2613d.setScaleY(f4);
    }

    @Override // q0.d
    public final void j(w1.c cVar, w1.i iVar, b bVar, b1.a aVar) {
        l lVar = this.f2613d;
        ViewParent parent = lVar.getParent();
        r0.a aVar2 = this.f2611b;
        if (parent == null) {
            aVar2.addView(lVar);
        }
        lVar.f2639j = cVar;
        lVar.f2640k = iVar;
        lVar.f2641l = aVar;
        lVar.f2642m = bVar;
        if (lVar.isAttachedToWindow()) {
            lVar.setVisibility(4);
            lVar.setVisibility(0);
            try {
                n0.k kVar = this.f2612c;
                h hVar = f2610w;
                n0.a aVar3 = kVar.f2265a;
                Canvas canvas = aVar3.f2249a;
                aVar3.f2249a = hVar;
                aVar2.a(aVar3, lVar, lVar.getDrawingTime());
                kVar.f2265a.f2249a = canvas;
            } catch (ClassCastException unused) {
            }
        }
    }

    @Override // q0.d
    public final Matrix k() {
        return this.f2613d.getMatrix();
    }

    @Override // q0.d
    public final void l(n0.j jVar) {
        Rect rect;
        boolean z4 = this.f2620k;
        l lVar = this.f2613d;
        if (z4) {
            if ((this.f2622m || lVar.getClipToOutline()) && !this.f2621l) {
                rect = this.f2615f;
                rect.left = 0;
                rect.top = 0;
                rect.right = lVar.getWidth();
                rect.bottom = lVar.getHeight();
            } else {
                rect = null;
            }
            lVar.setClipBounds(rect);
        }
        if (n0.b.a(jVar).isHardwareAccelerated()) {
            this.f2611b.a(jVar, lVar, lVar.getDrawingTime());
        }
    }

    @Override // q0.d
    public final void m(float f4) {
        this.f2629t = f4;
        this.f2613d.setElevation(f4);
    }

    @Override // q0.d
    public final float n() {
        return 0.0f;
    }

    @Override // q0.d
    public final void o() {
        this.f2613d.setTranslationY(0.0f);
    }

    @Override // q0.d
    public final void p(int i4, int i5, long j4) {
        boolean zM = o.d.m(this.f2619j, j4);
        l lVar = this.f2613d;
        if (zM) {
            int i6 = this.f2617h;
            if (i6 != i4) {
                lVar.offsetLeftAndRight(i4 - i6);
            }
            int i7 = this.f2618i;
            if (i7 != i5) {
                lVar.offsetTopAndBottom(i5 - i7);
            }
        } else {
            if (this.f2622m || lVar.getClipToOutline()) {
                this.f2620k = true;
            }
            int i8 = (int) (j4 >> 32);
            int i9 = (int) (4294967295L & j4);
            lVar.layout(i4, i5, i4 + i8, i5 + i9);
            this.f2619j = j4;
            if (this.f2626q) {
                lVar.setPivotX(i8 / 2.0f);
                lVar.setPivotY(i9 / 2.0f);
            }
        }
        this.f2617h = i4;
        this.f2618i = i5;
    }

    @Override // q0.d
    public final float q() {
        return 0.0f;
    }

    @Override // q0.d
    public final void r() {
        this.f2613d.setRotationY(0.0f);
    }

    @Override // q0.d
    public final long s() {
        return this.f2631v;
    }

    @Override // q0.d
    public final void t(long j4) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f2630u = j4;
            this.f2613d.setOutlineAmbientShadowColor(v.n(j4));
        }
    }

    @Override // q0.d
    public final void u(float f4) {
        this.f2613d.setCameraDistance(f4 * this.f2614e.getDisplayMetrics().densityDpi);
    }

    @Override // q0.d
    public final float v() {
        return this.f2629t;
    }

    @Override // q0.d
    public final void x(Outline outline, long j4) {
        l lVar = this.f2613d;
        lVar.f2637h = outline;
        lVar.invalidateOutline();
        if ((this.f2622m || lVar.getClipToOutline()) && outline != null) {
            lVar.setClipToOutline(true);
            if (this.f2622m) {
                this.f2622m = false;
                this.f2620k = true;
            }
        }
        this.f2621l = outline != null;
    }

    @Override // q0.d
    public final float y() {
        return this.f2628s;
    }

    @Override // q0.d
    public final void z() {
        Paint paint = this.f2616g;
        if (paint == null) {
            paint = new Paint();
            this.f2616g = paint;
        }
        paint.setColorFilter(null);
        O();
    }
}
