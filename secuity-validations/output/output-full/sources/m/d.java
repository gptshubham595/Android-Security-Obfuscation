package m;

import b1.r0;
import java.util.HashMap;
import z0.c0;
import z0.d0;
import z0.y;

/* compiled from: r8-map-id-8c6739b9f0d915c39f5665c9941e38b5cc704708599ad762dc3cd08b3eca9433 */
/* loaded from: classes.dex */
public final class d extends p3.h implements o3.c {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d0 f2068e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y f2069f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ r0 f2070g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f2071h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f2072i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ f f2073j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(d0 d0Var, y yVar, r0 r0Var, int i4, int i5, f fVar) {
        super(1);
        this.f2068e = d0Var;
        this.f2069f = yVar;
        this.f2070g = r0Var;
        this.f2071h = i4;
        this.f2072i = i5;
        this.f2073j = fVar;
    }

    @Override // o3.c
    public final Object h(Object obj) {
        w1.i layoutDirection = this.f2070g.getLayoutDirection();
        h0.e eVar = this.f2073j.f2080a;
        HashMap map = b.f2066a;
        this.f2069f.n();
        d0 d0Var = this.f2068e;
        c0.j((c0) obj, d0Var, eVar.a(o1.b.b(d0Var.f3853d, d0Var.f3854e), o1.b.b(this.f2071h, this.f2072i), layoutDirection));
        return d3.n.f1059a;
    }
}
