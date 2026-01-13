package l0;

import c1.r;
import c1.w;
import i.b0;
import i.g0;
import i.n0;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final h f1884a;

    /* renamed from: b, reason: collision with root package name */
    public final w f1885b;

    /* renamed from: c, reason: collision with root package name */
    public final g0 f1886c;

    /* renamed from: d, reason: collision with root package name */
    public final g0 f1887d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f1888e;

    public e(h hVar, w wVar) {
        this.f1884a = hVar;
        this.f1885b = wVar;
        int i4 = n0.f1554a;
        this.f1886c = new g0();
        this.f1887d = new g0();
    }

    public final void a() {
        if (this.f1888e) {
            return;
        }
        r rVar = new r(0, this, e.class, "invalidateNodes", "invalidateNodes()V", 0, 0, 1);
        b0 b0Var = this.f1885b.w0;
        if (b0Var.f(rVar) < 0) {
            b0Var.a(rVar);
        }
        this.f1888e = true;
    }
}
