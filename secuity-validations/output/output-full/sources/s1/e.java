package s1;

import android.graphics.Paint;
import android.text.TextPaint;
import f0.a0;
import n0.v;
import n0.x;
import v.e0;
import v1.l;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class e extends TextPaint {

    /* renamed from: a, reason: collision with root package name */
    public a0 f2852a;

    /* renamed from: b, reason: collision with root package name */
    public l f2853b;

    /* renamed from: c, reason: collision with root package name */
    public int f2854c;

    /* renamed from: d, reason: collision with root package name */
    public x f2855d;

    /* renamed from: e, reason: collision with root package name */
    public n0.l f2856e;

    /* renamed from: f, reason: collision with root package name */
    public e0 f2857f;

    /* renamed from: g, reason: collision with root package name */
    public m0.e f2858g;

    /* renamed from: h, reason: collision with root package name */
    public p0.c f2859h;

    public final a0 a() {
        a0 a0Var = this.f2852a;
        if (a0Var != null) {
            return a0Var;
        }
        a0 a0Var2 = new a0(this);
        this.f2852a = a0Var2;
        return a0Var2;
    }

    public final void b(int i4) {
        if (i4 == this.f2854c) {
            return;
        }
        a().b(i4);
        this.f2854c = i4;
    }

    public final void c(n0.i iVar, long j4, float f4) {
        this.f2857f = null;
        this.f2858g = null;
        setShader(null);
    }

    public final void d(long j4) {
        n0.l lVar = this.f2856e;
        if (lVar == null ? false : n0.l.c(lVar.f2272a, j4)) {
            return;
        }
        if (j4 != 16) {
            this.f2856e = new n0.l(j4);
            setColor(v.n(j4));
            this.f2857f = null;
            this.f2858g = null;
            setShader(null);
        }
    }

    public final void e(p0.c cVar) {
        if (cVar == null || p3.g.a(this.f2859h, cVar)) {
            return;
        }
        this.f2859h = cVar;
        if (cVar.equals(p0.f.f2502b)) {
            setStyle(Paint.Style.FILL);
            return;
        }
        if (!(cVar instanceof p0.g)) {
            throw new d3.d();
        }
        a().d(1);
        ((Paint) a().f1141b).setStrokeWidth(0.0f);
        ((Paint) a().f1141b).setStrokeMiter(4.0f);
        ((Paint) a().f1141b).setStrokeJoin(Paint.Join.MITER);
        ((Paint) a().f1141b).setStrokeCap(Paint.Cap.BUTT);
        ((Paint) a().f1141b).setPathEffect(null);
    }

    public final void f(x xVar) {
        if (xVar == null || p3.g.a(this.f2855d, xVar)) {
            return;
        }
        this.f2855d = xVar;
        if (xVar.equals(x.f2299d)) {
            clearShadowLayer();
            return;
        }
        x xVar2 = this.f2855d;
        float f4 = xVar2.f2302c;
        if (f4 == 0.0f) {
            f4 = Float.MIN_VALUE;
        }
        setShadowLayer(f4, Float.intBitsToFloat((int) (xVar2.f2301b >> 32)), Float.intBitsToFloat((int) (this.f2855d.f2301b & 4294967295L)), v.n(this.f2855d.f2300a));
    }

    public final void g(l lVar) {
        if (lVar == null || p3.g.a(this.f2853b, lVar)) {
            return;
        }
        this.f2853b = lVar;
        int i4 = lVar.f3544a;
        setUnderlineText((i4 | 1) == i4);
        int i5 = this.f2853b.f3544a;
        setStrikeThruText((i5 | 2) == i5);
    }
}
