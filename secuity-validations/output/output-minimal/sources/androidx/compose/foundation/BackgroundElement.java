package androidx.compose.foundation;

import d1.u0;
import p0.o0;
import p0.v1;
import p0.x0;
import u3.l;
import v3.h;
import v3.n;

/* compiled from: r8-map-id-06835595e8493797b19f5e7fc1cdad62c901b381340f7035be79fc40c3b78224 */
/* loaded from: classes.dex */
final class BackgroundElement extends u0 {

    /* renamed from: b, reason: collision with root package name */
    private final long f72b;

    /* renamed from: c, reason: collision with root package name */
    private final o0 f73c;

    /* renamed from: d, reason: collision with root package name */
    private final float f74d;

    /* renamed from: e, reason: collision with root package name */
    private final v1 f75e;

    /* renamed from: f, reason: collision with root package name */
    private final l f76f;

    public /* synthetic */ BackgroundElement(long j5, o0 o0Var, float f5, v1 v1Var, l lVar, h hVar) {
        this(j5, o0Var, f5, v1Var, lVar);
    }

    public boolean equals(Object obj) {
        BackgroundElement backgroundElement = obj instanceof BackgroundElement ? (BackgroundElement) obj : null;
        return backgroundElement != null && x0.l(this.f72b, backgroundElement.f72b) && n.a(this.f73c, backgroundElement.f73c) && this.f74d == backgroundElement.f74d && n.a(this.f75e, backgroundElement.f75e);
    }

    @Override // d1.u0
    /* renamed from: h, reason: merged with bridge method [inline-methods] */
    public b f() {
        return new b(this.f72b, this.f73c, this.f74d, this.f75e, null);
    }

    public int hashCode() {
        int iR = x0.r(this.f72b) * 31;
        o0 o0Var = this.f73c;
        return ((((iR + (o0Var != null ? o0Var.hashCode() : 0)) * 31) + Float.hashCode(this.f74d)) * 31) + this.f75e.hashCode();
    }

    @Override // d1.u0
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public void g(b bVar) {
        bVar.B1(this.f72b);
        bVar.A1(this.f73c);
        bVar.a(this.f74d);
        bVar.P(this.f75e);
    }

    public /* synthetic */ BackgroundElement(long j5, o0 o0Var, float f5, v1 v1Var, l lVar, int i5, h hVar) {
        this((i5 & 1) != 0 ? x0.f4075b.e() : j5, (i5 & 2) != 0 ? null : o0Var, f5, v1Var, lVar, null);
    }

    private BackgroundElement(long j5, o0 o0Var, float f5, v1 v1Var, l lVar) {
        this.f72b = j5;
        this.f73c = o0Var;
        this.f74d = f5;
        this.f75e = v1Var;
        this.f76f = lVar;
    }
}
