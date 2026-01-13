package androidx.compose.ui.graphics;

import d1.u0;
import p0.s1;
import p0.v1;
import p0.x0;
import p0.y0;
import v3.n;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class GraphicsLayerElement extends u0 {

    /* renamed from: b, reason: collision with root package name */
    private final float f232b;

    /* renamed from: c, reason: collision with root package name */
    private final float f233c;

    /* renamed from: d, reason: collision with root package name */
    private final float f234d;

    /* renamed from: e, reason: collision with root package name */
    private final float f235e;

    /* renamed from: f, reason: collision with root package name */
    private final float f236f;

    /* renamed from: g, reason: collision with root package name */
    private final float f237g;

    /* renamed from: h, reason: collision with root package name */
    private final float f238h;

    /* renamed from: i, reason: collision with root package name */
    private final float f239i;

    /* renamed from: j, reason: collision with root package name */
    private final float f240j;

    /* renamed from: k, reason: collision with root package name */
    private final float f241k;

    /* renamed from: l, reason: collision with root package name */
    private final long f242l;

    /* renamed from: m, reason: collision with root package name */
    private final v1 f243m;

    /* renamed from: n, reason: collision with root package name */
    private final boolean f244n;

    /* renamed from: o, reason: collision with root package name */
    private final long f245o;

    /* renamed from: p, reason: collision with root package name */
    private final long f246p;

    /* renamed from: q, reason: collision with root package name */
    private final int f247q;

    /* renamed from: r, reason: collision with root package name */
    private final int f248r;

    /* renamed from: s, reason: collision with root package name */
    private final y0 f249s;

    public /* synthetic */ GraphicsLayerElement(float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, long j5, v1 v1Var, boolean z4, s1 s1Var, long j6, long j7, int i5, int i6, y0 y0Var, v3.h hVar) {
        this(f5, f6, f7, f8, f9, f10, f11, f12, f13, f14, j5, v1Var, z4, s1Var, j6, j7, i5, i6, y0Var);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GraphicsLayerElement)) {
            return false;
        }
        GraphicsLayerElement graphicsLayerElement = (GraphicsLayerElement) obj;
        return Float.compare(this.f232b, graphicsLayerElement.f232b) == 0 && Float.compare(this.f233c, graphicsLayerElement.f233c) == 0 && Float.compare(this.f234d, graphicsLayerElement.f234d) == 0 && Float.compare(this.f235e, graphicsLayerElement.f235e) == 0 && Float.compare(this.f236f, graphicsLayerElement.f236f) == 0 && Float.compare(this.f237g, graphicsLayerElement.f237g) == 0 && Float.compare(this.f238h, graphicsLayerElement.f238h) == 0 && Float.compare(this.f239i, graphicsLayerElement.f239i) == 0 && Float.compare(this.f240j, graphicsLayerElement.f240j) == 0 && Float.compare(this.f241k, graphicsLayerElement.f241k) == 0 && i.c(this.f242l, graphicsLayerElement.f242l) && n.a(this.f243m, graphicsLayerElement.f243m) && this.f244n == graphicsLayerElement.f244n && n.a(null, null) && x0.l(this.f245o, graphicsLayerElement.f245o) && x0.l(this.f246p, graphicsLayerElement.f246p) && d.e(this.f247q, graphicsLayerElement.f247q) && c.E(this.f248r, graphicsLayerElement.f248r) && n.a(this.f249s, graphicsLayerElement.f249s);
    }

    @Override // d1.u0
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public h f() {
        return new h(this.f232b, this.f233c, this.f234d, this.f235e, this.f236f, this.f237g, this.f238h, this.f239i, this.f240j, this.f241k, this.f242l, this.f243m, this.f244n, null, this.f245o, this.f246p, this.f247q, this.f248r, this.f249s, null);
    }

    public int hashCode() {
        return (((((((((((((((((((((((((((((((((Float.hashCode(this.f232b) * 31) + Float.hashCode(this.f233c)) * 31) + Float.hashCode(this.f234d)) * 31) + Float.hashCode(this.f235e)) * 31) + Float.hashCode(this.f236f)) * 31) + Float.hashCode(this.f237g)) * 31) + Float.hashCode(this.f238h)) * 31) + Float.hashCode(this.f239i)) * 31) + Float.hashCode(this.f240j)) * 31) + Float.hashCode(this.f241k)) * 31) + i.f(this.f242l)) * 31) + this.f243m.hashCode()) * 31) + Boolean.hashCode(this.f244n)) * 961) + x0.r(this.f245o)) * 31) + x0.r(this.f246p)) * 31) + d.f(this.f247q)) * 31) + c.F(this.f248r)) * 31) + 0;
    }

    @Override // d1.u0
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public void g(h hVar) {
        hVar.l(this.f232b);
        hVar.u(this.f233c);
        hVar.a(this.f234d);
        hVar.r(this.f235e);
        hVar.j(this.f236f);
        hVar.g(this.f237g);
        hVar.B(this.f238h);
        hVar.e(this.f239i);
        hVar.i(this.f240j);
        hVar.y(this.f241k);
        hVar.p0(this.f242l);
        hVar.P(this.f243m);
        hVar.p(this.f244n);
        hVar.C(null);
        hVar.k(this.f245o);
        hVar.t(this.f246p);
        hVar.v0(this.f247q);
        hVar.b(this.f248r);
        hVar.c(this.f249s);
        hVar.H1();
    }

    public String toString() {
        return "GraphicsLayerElement(scaleX=" + this.f232b + ", scaleY=" + this.f233c + ", alpha=" + this.f234d + ", translationX=" + this.f235e + ", translationY=" + this.f236f + ", shadowElevation=" + this.f237g + ", rotationX=" + this.f238h + ", rotationY=" + this.f239i + ", rotationZ=" + this.f240j + ", cameraDistance=" + this.f241k + ", transformOrigin=" + ((Object) i.g(this.f242l)) + ", shape=" + this.f243m + ", clip=" + this.f244n + ", renderEffect=" + ((Object) null) + ", ambientShadowColor=" + ((Object) x0.s(this.f245o)) + ", spotShadowColor=" + ((Object) x0.s(this.f246p)) + ", compositingStrategy=" + ((Object) d.g(this.f247q)) + ", blendMode=" + ((Object) c.G(this.f248r)) + ", colorFilter=" + this.f249s + ')';
    }

    private GraphicsLayerElement(float f5, float f6, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, long j5, v1 v1Var, boolean z4, s1 s1Var, long j6, long j7, int i5, int i6, y0 y0Var) {
        this.f232b = f5;
        this.f233c = f6;
        this.f234d = f7;
        this.f235e = f8;
        this.f236f = f9;
        this.f237g = f10;
        this.f238h = f11;
        this.f239i = f12;
        this.f240j = f13;
        this.f241k = f14;
        this.f242l = j5;
        this.f243m = v1Var;
        this.f244n = z4;
        this.f245o = j6;
        this.f246p = j7;
        this.f247q = i5;
        this.f248r = i6;
        this.f249s = y0Var;
    }
}
